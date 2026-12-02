package br.com.sistema.controll;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import br.com.sistema.conexao.ConexaoLocal;
import br.com.sistema.filtros.FiltroFlutuante;
import br.com.sistema.listeners.ListenerParaMaiusculas;
import br.com.sistema.listeners.ListenerValorMinMax;
import br.com.sistema.model.Despesa;
import br.com.sistema.model.dao.DespesaDAO;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;
import javafx.util.Callback;

public class TelaDespesasParceladas {

	@FXML
	private TextField txtDescricao;

	@FXML
	private ComboBox<String> cmbTipo;

	@FXML
	private TextField txtValorParcela;

	@FXML
	private TextField txtQtdParcelas;

	@FXML
	private DatePicker txtDataPrimeiraParcela;

	@FXML
	private Button btnGerarParcelas;

	@FXML
	private TextField txtEditarData;

	@FXML
	private TextField txtEditarValor;

	@FXML
	private Button btnAtualizarParcela;

	@FXML
	private TableView<ParcelaRow> tblParcelas;

	@FXML
	private TableColumn<ParcelaRow, String> colNumero;

	@FXML
	private TableColumn<ParcelaRow, String> colData;

	@FXML
	private TableColumn<ParcelaRow, String> colValor;

	@FXML
	private TableColumn<ParcelaRow, String> colDescricao;

	@FXML
	private Button btnCancelar;

	@FXML
	private Button btnConfirmar;

	private ConexaoLocal conexaoLocal = Principal.getConexaoLocal();
	private DespesaDAO despesaDAO = null;
	private ObservableList<ParcelaRow> listaParcelas = FXCollections.observableArrayList();

	public void initialize() {
		LocalDate local = LocalDate.now();
		txtDataPrimeiraParcela.setValue(local);

		comboBox();

		txtDescricao.textProperty().addListener(new ListenerParaMaiusculas(txtDescricao));

		txtValorParcela.addEventFilter(KeyEvent.KEY_TYPED, new FiltroFlutuante(11, false));
		txtValorParcela.focusedProperty().addListener(new ListenerValorMinMax(txtValorParcela, 0, 1000000));

		txtQtdParcelas.addEventFilter(KeyEvent.KEY_TYPED, new FiltroFlutuante(2, true));

		colNumero.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getNumero()));
		colData.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getDataFormatada()));
		colValor.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getValorFormatado()));
		colDescricao.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getDescricao()));

		tblParcelas.setItems(listaParcelas);

		btnGerarParcelas.setOnAction(e -> gerarParcelas());
		btnCancelar.setOnAction(e -> cancelar());
		btnConfirmar.setOnAction(e -> confirmar());
		btnAtualizarParcela.setOnAction(e -> atualizarParcela());

		txtEditarValor.addEventFilter(KeyEvent.KEY_TYPED, new FiltroFlutuante(11, false));

		tblParcelas.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
			if (newValue != null) {
				txtEditarData.setText(newValue.getDataFormatada());
				txtEditarValor.setText(String.format("%.2f", newValue.getValor()).replace(".", ","));
			}
		});

		txtQtdParcelas.setOnKeyPressed(new EventHandler<KeyEvent>() {
			@Override
			public void handle(KeyEvent event) {
				if (event.getCode() == KeyCode.ENTER) {
					txtDataPrimeiraParcela.requestFocus();
				}
			}
		});

		txtDataPrimeiraParcela.setOnKeyPressed(new EventHandler<KeyEvent>() {
			@Override
			public void handle(KeyEvent event) {
				if (event.getCode() == KeyCode.ENTER) {
					gerarParcelas();
				}
			}
		});
	}

	private void comboBox() {
		ArrayList<String> lista = new ArrayList<>();
		lista.add("DESPESA OFICINA");
		lista.add("DESPESA DIVERSAS");
		lista.add("DESPESA FUNCIONARIO");
		lista.add("DESPESA COMPRA PECAS");
		cmbTipo.getItems().addAll(lista);
	}

	@FXML
	private void atualizarParcela() {
		ParcelaRow selecionada = tblParcelas.getSelectionModel().getSelectedItem();
		if (selecionada == null) {
			Alert dlg = new Alert(AlertType.WARNING);
			dlg.setContentText("Selecione uma parcela na tabela para atualizar!");
			dlg.showAndWait();
			return;
		}

		String dataStr = txtEditarData.getText();
		String valorStr = txtEditarValor.getText();

		if (dataStr == null || dataStr.isEmpty()) {
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Informe a nova data!");
			dlg.showAndWait();
			txtEditarData.requestFocus();
			return;
		}

		if (valorStr == null || valorStr.isEmpty()) {
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Informe o novo valor!");
			dlg.showAndWait();
			txtEditarValor.requestFocus();
			return;
		}

		try {
			LocalDate novaData = parseData(dataStr);
			BigDecimal novoValor = new BigDecimal(valorStr.replace(".", "").replaceAll(",", "."));

			selecionada.setData(novaData);
			selecionada.setValor(novoValor);

			tblParcelas.refresh();
			txtEditarData.clear();
			txtEditarValor.clear();
		} catch (Exception e) {
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Data inválida! Use o formato dd/MM/yyyy");
			dlg.showAndWait();
			txtEditarData.requestFocus();
		}
	}

	private LocalDate parseData(String dataStr) {
		String[] parts = dataStr.split("/");
		if (parts.length != 3) {
			throw new IllegalArgumentException("Data inválida");
			}
		int dia = Integer.parseInt(parts[0]);
		int mes = Integer.parseInt(parts[1]);
		int ano = Integer.parseInt(parts[2]);
		return LocalDate.of(ano, mes, dia);
	}

	@FXML
	private void gerarParcelas() {
		String descricao = txtDescricao.getText();
		String tipo = cmbTipo.getValue();
		String valorParcelaStr = txtValorParcela.getText();
		String qtdParcelasStr = txtQtdParcelas.getText();
		LocalDate dataPrimeira = txtDataPrimeiraParcela.getValue();

		if (descricao == null || descricao.isEmpty()) {
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Preencha a descrição da despesa!");
			dlg.showAndWait();
			txtDescricao.requestFocus();
			return;
		}

		if (tipo == null) {
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Selecione o tipo de despesa!");
			dlg.showAndWait();
			cmbTipo.requestFocus();
			return;
		}

		if (valorParcelaStr == null || valorParcelaStr.isEmpty()) {
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Preencha o valor da parcela!");
			dlg.showAndWait();
			txtValorParcela.requestFocus();
			return;
		}

		if (qtdParcelasStr == null || qtdParcelasStr.isEmpty()) {
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Informe a quantidade de parcelas!");
			dlg.showAndWait();
			txtQtdParcelas.requestFocus();
			return;
		}

		if (dataPrimeira == null) {
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Informe a data da primeira parcela!");
			dlg.showAndWait();
			txtDataPrimeiraParcela.requestFocus();
			return;
		}

		int qtdParcelas = Integer.parseInt(qtdParcelasStr);
		if (qtdParcelas <= 0) {
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Quantidade de parcelas deve ser maior que zero!");
			dlg.showAndWait();
			txtQtdParcelas.requestFocus();
			return;
		}

		BigDecimal valorParcela = new BigDecimal(valorParcelaStr.replace(".", "").replaceAll(",", "."));

		listaParcelas.clear();

		for (int i = 1; i <= qtdParcelas; i++) {
			LocalDate dataParcela = dataPrimeira.plusMonths(i - 1);
			String descricaoParcela = descricao + " " + i + "/" + qtdParcelas;
			listaParcelas.add(new ParcelaRow(String.valueOf(i), descricaoParcela, dataParcela, valorParcela));
		}

		tblParcelas.refresh();
	}

	public void confirmar() {
		if (listaParcelas.isEmpty()) {
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Gere as parcelas primeiro!");
			dlg.showAndWait();
			return;
		}

		String tipo = cmbTipo.getValue();

		ButtonType sim = new ButtonType("SIM", ButtonBar.ButtonData.YES);
		ButtonType nao = new ButtonType("NÃO", ButtonBar.ButtonData.NO);
		Alert alert = new Alert(AlertType.CONFIRMATION,
				"Deseja realmente cadastrar " + listaParcelas.size() + " parcelas?", sim, nao);
		Optional<ButtonType> result = alert.showAndWait();

		if (result.get().equals(sim)) {
			this.despesaDAO = new DespesaDAO(conexaoLocal);
			boolean todosSucesso = true;

			for (ParcelaRow parcela : listaParcelas) {
				Date dataSql = java.sql.Date.valueOf(parcela.getData());
				Despesa despesa = new Despesa(null, parcela.getDescricao(), parcela.getValor(), dataSql, tipo);
				boolean sucesso = despesaDAO.inserir(despesa);
				if (!sucesso) {
					todosSucesso = false;
				}
			}

			if (todosSucesso) {
				Alert dlg = new Alert(AlertType.INFORMATION);
				dlg.setContentText("Todas as " + listaParcelas.size() + " parcelas foram salvas com sucesso!");
				dlg.showAndWait();
				voltarTela();
			} else {
				Alert dlg = new Alert(AlertType.WARNING);
				dlg.setContentText("Algumas parcelas não foram salvas. Verifique os dados!");
				dlg.showAndWait();
			}
		}
	}

	public void cancelar() {
		Alert alerta = new Alert(AlertType.CONFIRMATION);
		alerta.setTitle("Confirmação de Cancelamento");
		alerta.setHeaderText("Você quer mesmo cancelar?");
		alerta.setContentText("Todos os dados preenchidos serão perdidos!\nVocê tem certeza?");
		Optional<ButtonType> escolha = alerta.showAndWait();

		if (escolha.get() == ButtonType.OK) {
			voltarTela();
		}
	}

	private void voltarTela() {
		Stage stage = (Stage) btnCancelar.getScene().getWindow();
		stage.close();
	}

	public class ParcelaRow {
		private String numero;
		private String descricao;
		private LocalDate data;
		private BigDecimal valor;

		public ParcelaRow(String numero, String descricao, LocalDate data, BigDecimal valor) {
			this.numero = numero;
			this.descricao = descricao;
			this.data = data;
			this.valor = valor;
		}

		public String getNumero() {
			return numero;
		}

		public void setNumero(String numero) {
			this.numero = numero;
		}

		public String getDescricao() {
			return descricao;
		}

		public void setDescricao(String descricao) {
			this.descricao = descricao;
		}

		public LocalDate getData() {
			return data;
		}

		public void setData(LocalDate data) {
			this.data = data;
		}

		public BigDecimal getValor() {
			return valor;
		}

		public void setValor(BigDecimal valor) {
			this.valor = valor;
		}

		public String getDataFormatada() {
			if (data != null) {
				return String.format("%02d/%02d/%04d", data.getDayOfMonth(), data.getMonthValue(), data.getYear());
			}
			return "";
		}

		public String getValorFormatado() {
			if (valor != null) {
				return "R$ " + String.format("%.2f", valor).replace(".", ",");
			}
			return "";
		}
	}
}
