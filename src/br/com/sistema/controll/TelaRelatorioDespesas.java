package br.com.sistema.controll;

import java.io.IOException;
import java.net.URL;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Optional;

import br.com.sistema.conexao.ConexaoLocal;
import br.com.sistema.listeners.ListenerParaMaiusculas;
import br.com.sistema.model.Despesa;
import br.com.sistema.model.Relatorio;
import br.com.sistema.model.dao.DespesaDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.stage.Modality;
import javafx.stage.Stage;
import net.sf.jasperreports.engine.JRException;

public class TelaRelatorioDespesas {

	@FXML
	private Button btnPesquisa;

	@FXML
	private Button btnEditar;

	@FXML
	private Button btnExcluir;

	@FXML
	private Button btnImprimir;

	@FXML
	private Button btnNovo;
	
	@FXML
    private Button btnNovaDespesaParcelada;

	@FXML
	private TableView<Despesa> tbPagamentoDespesa;

	@FXML
	private TableColumn<Despesa, String> clnData;

	@FXML
	private TableColumn<Despesa, String> clnDescricao;

	@FXML
	private TableColumn<Despesa, String> clnTipo;

	@FXML
	private TableColumn<Despesa, String> clnValor;

	@FXML
	private ComboBox<String> cmbBuscar;

	@FXML
	private Label lblValorTotal;

	@FXML
	private DatePicker txtDataFinal;

	@FXML
	private DatePicker txtDataInicial;

	@FXML
	private TextField txtPesquisa;

	private ConexaoLocal conexaoLocal = Principal.getConexaoLocal();
	private static Date dataInicialDespesa = null, dataFinalDespesa = null;
	private DespesaDAO despesaDAO = null;
	private static Integer despesa_id;
	private DecimalFormat decimal = new DecimalFormat("###,###,###,##0.00");

	public void initialize() {

		comboBoxBuscaDespesa();

		txtPesquisa.textProperty().addListener(new ListenerParaMaiusculas(txtPesquisa));

		tbPagamentoDespesa.getSelectionModel().selectedItemProperty()
				.addListener((observable, oldValue, newValue) -> selecionarPagamentoDespesa((Despesa) newValue));

		txtPesquisa.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				if (event.getCode() == KeyCode.ENTER) {
					preeencherTabelaPagamentoDespesa();
					return;
				}

			}
		});

		txtDataInicial.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				if (event.getCode() == KeyCode.ENTER) {
					txtDataFinal.requestFocus();
					return;
				}

			}
		});

		txtDataFinal.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				if (event.getCode() == KeyCode.ENTER) {
					cmbBuscar.requestFocus();
					return;
				}

			}
		});

		cmbBuscar.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				if (event.getCode() == KeyCode.ENTER) {
					txtPesquisa.requestFocus();
					return;
				}

			}
		});

		btnNovo.setOnAction(e -> {
			try {
				chamarTela("TelaDespesas");
			} catch (IOException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		});

		btnExcluir.setOnAction(e -> {
			if (tbPagamentoDespesa.getSelectionModel().getSelectedItem() == null) {
				Alert dlg = new Alert(AlertType.WARNING);
				ValidationFields.checkEmptyFields(tbPagamentoDespesa);
				dlg.setContentText("Selecione a despesa que deseja EXCLUIR!");
				dlg.showAndWait();
				btnExcluir.requestFocus();
				return;
			} else {
				excluirDespesa();
			}
		});

		btnEditar.setOnAction(e -> {
			editar();
		});

		btnPesquisa.setOnAction(e -> {
			preeencherTabelaPagamentoDespesa();
		});

		btnImprimir.setOnAction(e -> {

			try {
				imprimirRelatorioDespesa();
			} catch (JRException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}

		});

		btnNovaDespesaParcelada.setOnAction(e -> {
			try {
				chamarTela("TelaDespesasParceladas");
			} catch (IOException e1) {
				e1.printStackTrace();
			}
		});

	}

	public void selecionarPagamentoDespesa(Despesa pagamento) {
		if (pagamento != null) {
			despesa_id = pagamento.getId();
			System.out.println("id tabela despesa : " + despesa_id);
		}

	}

	public Integer idTabela() {
		return despesa_id;
	}

	public void comboBoxBuscaDespesa() {
		ArrayList<String> lista = new ArrayList<>();
		String tipo = new String("Tipo");
		String numero = new String("Descrição");
		String situacao = new String("Todos");

		lista.add(tipo);
		lista.add(numero);
		lista.add(situacao);

		cmbBuscar.getItems().addAll(lista);

	}

	public void preeencherTabelaPagamentoDespesa() {
		if (txtDataInicial.getValue() == null) {
			Alert dlg = new Alert(AlertType.INFORMATION);
			ValidationFields.checkEmptyFields(txtDataInicial);
			dlg.setContentText("selecione o campo Data Inicial!!!");
			dlg.showAndWait();
			txtDataInicial.requestFocus();
			return;
		} else {
			dataInicialDespesa = java.sql.Date.valueOf(txtDataInicial.getValue());

		}
		if (txtDataFinal.getValue() == null) {
			Alert dlg = new Alert(AlertType.INFORMATION);
			ValidationFields.checkEmptyFields(txtDataFinal);
			dlg.setContentText("selecione o campo Data Final!!!");
			dlg.showAndWait();
			txtDataFinal.requestFocus();

			return;

		} else {
			dataFinalDespesa = java.sql.Date.valueOf(txtDataFinal.getValue());
		}

		if (cmbBuscar.getValue() == null) {
			Alert dlg = new Alert(AlertType.INFORMATION);
			ValidationFields.checkEmptyFields(cmbBuscar);
			dlg.setContentText("selecione o campo Buscar!!!");
			dlg.showAndWait();
			cmbBuscar.requestFocus();
			return;

		} else {
			clnData.setCellValueFactory(new PropertyValueFactory<>("dataFormatada"));
			clnDescricao.setCellValueFactory(new PropertyValueFactory<>("descricao"));
			clnValor.setCellValueFactory(new PropertyValueFactory<>("valorFormatado"));
			clnTipo.setCellValueFactory(new PropertyValueFactory<>("tipoDespesa"));

			this.despesaDAO = new DespesaDAO(conexaoLocal);
			switch (cmbBuscar.getValue()) {

			case "Descrição":
				if (txtPesquisa.getText().isEmpty()) {
					ObservableList<Despesa> listaAberto = FXCollections.observableArrayList(
							despesaDAO.listaTodosPagamentosDespesa(dataInicialDespesa, dataFinalDespesa));
					tbPagamentoDespesa.setItems(listaAberto);
					lblValorTotal
							.setText(decimal.format(despesaDAO.getTotalDespesa(dataInicialDespesa, dataFinalDespesa)));
					

				} else {
					ObservableList<Despesa> listaAbert = FXCollections
							.observableArrayList(despesaDAO.listaTodosPagamentosDespesaDescricao(dataInicialDespesa,
									dataFinalDespesa, txtPesquisa.getText()));
					tbPagamentoDespesa.setItems(listaAbert);
					lblValorTotal.setText(decimal.format(despesaDAO.getTotalDespesa(dataInicialDespesa,
							dataFinalDespesa, "descricao", txtPesquisa.getText())));
					
				}

				break;

			case "Tipo":
				if (txtPesquisa.getText().isEmpty()) {
					ObservableList<Despesa> listaAberto = FXCollections.observableArrayList(
							despesaDAO.listaTodosPagamentosDespesaTipoDespesa(dataInicialDespesa, dataFinalDespesa));
					tbPagamentoDespesa.setItems(listaAberto);
					lblValorTotal
							.setText(decimal.format(despesaDAO.getTotalDespesa(dataInicialDespesa, dataFinalDespesa)));
					

				} else {
					ObservableList<Despesa> listaAbert = FXCollections
							.observableArrayList(despesaDAO.listaTodosPagamentosDespesaTipoDespesa(dataInicialDespesa,
									dataFinalDespesa, txtPesquisa.getText()));
					tbPagamentoDespesa.setItems(listaAbert);
					lblValorTotal.setText(decimal.format(despesaDAO.getTotalDespesa(dataInicialDespesa,
							dataFinalDespesa, "tipo_despesa", txtPesquisa.getText())));
					

				}
				break;

			case "Todos":
				ObservableList<Despesa> listaAbert = FXCollections
						.observableArrayList(despesaDAO.listaTodosPagamentosDespesaDescricao(dataInicialDespesa,
								dataFinalDespesa, txtPesquisa.getText()));
				tbPagamentoDespesa.setItems(listaAbert);
				lblValorTotal.setText(decimal.format(despesaDAO.getTotalDespesa(dataInicialDespesa, dataFinalDespesa)));

				
				break;

			default:
				break;

			}
		}

	}

	public void excluirDespesa() {
		Alert alerta = new Alert(AlertType.CONFIRMATION);
		alerta.setTitle("Confirmação de Exclusão");
		alerta.setHeaderText("Voc� quer mesmo exclui a despesa ? ");
		alerta.setContentText("A operação não poder� ser desfeita ! \nVoc� tem certeza?");
		Optional<ButtonType> escolha = alerta.showAndWait();

		if (escolha.get() == ButtonType.OK) {
			this.despesaDAO = new DespesaDAO(conexaoLocal);
			Despesa despesa = new Despesa(despesa_id, null, null, null, null);
			boolean sucesso = despesaDAO.apagar(despesa);
			if (sucesso) {
				Alert dlg = new Alert(AlertType.INFORMATION);
				dlg.setContentText("Exclusão concluida com sucesso !");
				dlg.showAndWait();
				preeencherTabelaPagamentoDespesa();
			}
		} else {

		}
	}

	private void editar() {
		if (tbPagamentoDespesa.getSelectionModel().getSelectedItem() != null) {
			try {
				chamarTela("TelaEditarDespesa");
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		} else {
			Alert dlg = new Alert(AlertType.WARNING);
			ValidationFields.checkEmptyFields(btnEditar);
			dlg.setContentText("Selecione o despesa que deseja EDITAR!");
			dlg.showAndWait();
			btnEditar.requestFocus();
			return;
		}
	}

	public void imprimirRelatorioDespesa() throws JRException {
		ArrayList<Despesa> lista = new ArrayList<>();
		String descricao = null, dataFormatada = null, situacao = null, valorFormatado = null, tipoDespesa = null;
		String valorTotal = null;
		if (txtDataInicial.getValue() == null) {
			Alert dlg = new Alert(AlertType.INFORMATION);
			ValidationFields.checkEmptyFields(txtDataInicial);
			dlg.setContentText("selecione o campo Data Inicial!!!");
			dlg.showAndWait();
			txtDataInicial.requestFocus();
			return;
		} else {
			dataInicialDespesa = java.sql.Date.valueOf(txtDataInicial.getValue());

		}
		if (txtDataFinal.getValue() == null) {
			Alert dlg = new Alert(AlertType.INFORMATION);
			ValidationFields.checkEmptyFields(txtDataFinal);
			dlg.setContentText("selecione o campo Data Final!!!");
			dlg.showAndWait();
			txtDataFinal.requestFocus();

			return;

		} else {
			dataFinalDespesa = java.sql.Date.valueOf(txtDataFinal.getValue());
		}

		if (cmbBuscar.getValue() == null) {
			Alert dlg = new Alert(AlertType.INFORMATION);
			ValidationFields.checkEmptyFields(cmbBuscar);
			dlg.setContentText("selecione o campo Buscar!!!");
			dlg.showAndWait();
			cmbBuscar.requestFocus();
			return;

		} else {
			this.despesaDAO = new DespesaDAO(conexaoLocal);
			switch (cmbBuscar.getValue()) {

			case "Descrição":
				if (txtPesquisa.getText().isEmpty()) {
					for (Despesa relato : despesaDAO.listaTodosPagamentosDespesa(dataInicialDespesa,
							dataFinalDespesa)) {
						descricao = relato.getDescricao();
						dataFormatada = relato.getDataFormatada();
						situacao = relato.getSituacao();
						valorFormatado = relato.getValorFormatado();

						Despesa de = new Despesa(null, descricao, dataFormatada, valorFormatado, situacao, null);
						lista.add(de);
					}
					valorTotal = decimal.format(despesaDAO.getTotalDespesa(dataInicialDespesa, dataFinalDespesa));

				} else {
					for (Despesa relato : despesaDAO.listaTodosPagamentosDespesaDescricao(dataInicialDespesa,
							dataFinalDespesa, txtPesquisa.getText())) {
						descricao = relato.getDescricao();
						dataFormatada = relato.getDataFormatada();
						situacao = relato.getSituacao();
						valorFormatado = relato.getValorFormatado();
						tipoDespesa = relato.getTipoDespesa();

						Despesa de = new Despesa(null, descricao, dataFormatada, valorFormatado, situacao, tipoDespesa);
						lista.add(de);

					}
					valorTotal = decimal.format(despesaDAO.getTotalDespesa(dataInicialDespesa, dataFinalDespesa,
							"descricao", txtPesquisa.getText()));
				}
				

				break;

			case "Tipo":

				if (txtPesquisa.getText().isEmpty()) {
					for (Despesa relato : despesaDAO.listaTodosPagamentosDespesaTipoDespesa(dataInicialDespesa,
							dataFinalDespesa)) {
						descricao = relato.getDescricao();
						dataFormatada = relato.getDataFormatada();
						situacao = relato.getSituacao();
						valorFormatado = relato.getValorFormatado();
						tipoDespesa = relato.getTipoDespesa();

						Despesa de = new Despesa(null, descricao, dataFormatada, valorFormatado, situacao, tipoDespesa);
						lista.add(de);

					}
					valorTotal = decimal.format(despesaDAO.getTotalDespesa(dataInicialDespesa, dataFinalDespesa));
				} else {
					for (Despesa relato : despesaDAO.listaTodosPagamentosDespesaTipoDespesa(dataInicialDespesa,
							dataFinalDespesa, txtPesquisa.getText())) {
						descricao = relato.getDescricao();
						dataFormatada = relato.getDataFormatada();
						situacao = relato.getSituacao();
						valorFormatado = relato.getValorFormatado();
						tipoDespesa = relato.getTipoDespesa();

						Despesa de = new Despesa(null, descricao, dataFormatada, valorFormatado, situacao, tipoDespesa);
						lista.add(de);

					}
					valorTotal = decimal.format(despesaDAO.getTotalDespesa(dataInicialDespesa, dataFinalDespesa,
							"tipo_despesa", txtPesquisa.getText()));
				}
				
				break;

			case "Todos":

				for (Despesa relato : despesaDAO.listaTodosPagamentosDespesa(dataInicialDespesa, dataFinalDespesa)) {
					descricao = relato.getDescricao();
					dataFormatada = relato.getDataFormatada();
					situacao = relato.getSituacao();
					valorFormatado = relato.getValorFormatado();
					tipoDespesa = relato.getTipoDespesa();

					Despesa de = new Despesa(null, descricao, dataFormatada, valorFormatado, situacao, tipoDespesa);
					lista.add(de);

				}
				valorTotal = decimal.format(despesaDAO.getTotalDespesa(dataInicialDespesa, dataFinalDespesa));
				
				break;

			default:
				break;

			}
		}

		

		if (valorTotal == null || valorTotal.isEmpty()) {
			valorTotal = new String("0,00");
		}

		Despesa re = new Despesa(null, null, valorTotal);
		lista.add(re);

		Relatorio rel = new Relatorio();
		rel.gerarRelatorioPagamentoDespesa(lista);
	}

	public void chamarTela(String tela) throws IOException {
		Stage stage = new Stage();
		Image image = new Image("/br/com/sistema/icones/W3.png");

		stage.getIcons().add(image);
		URL FXML = this.getClass().getResource("/br/com/sistema/view/" + tela + ".fxml");

		Parent painel = (Parent) FXMLLoader.load(FXML);
		stage.setScene(new Scene(painel));
		stage.initModality(Modality.APPLICATION_MODAL);
		stage.show();
		stage.setResizable(false);
	}

}
