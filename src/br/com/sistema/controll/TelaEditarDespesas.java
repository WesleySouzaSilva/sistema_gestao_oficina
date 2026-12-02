package br.com.sistema.controll;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.Optional;

import br.com.sistema.conexao.ConexaoLocal;
import br.com.sistema.filtros.FiltroFlutuante;
import br.com.sistema.listeners.ListenerParaMaiusculas;
import br.com.sistema.listeners.ListenerValorMinMax;
import br.com.sistema.model.Despesa;
import br.com.sistema.model.dao.DespesaDAO;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;

public class TelaEditarDespesas {

	@FXML
	private ComboBox<String> cmbTipo;

	@FXML
	private TextField txtFornecedor;

	@FXML
	private TextField txtValorTotalNota;

	@FXML
	private DatePicker txtDataCompra;

	@FXML
	private Button btnCancelar;

	@FXML
	private Button btnConfirmar;

	private ConexaoLocal conexaoLocal = Principal.getConexaoLocal();

	private DespesaDAO despesaDAO = null;
	private TelaRelatorioDespesas telaRelatorioDespesas = new TelaRelatorioDespesas();

	public void initialize() {

		listaDados();
		comboBox();

		txtFornecedor.textProperty().addListener(new ListenerParaMaiusculas(txtFornecedor));

		txtValorTotalNota.addEventFilter(KeyEvent.KEY_TYPED, new FiltroFlutuante(11, false));
		txtValorTotalNota.focusedProperty().addListener(new ListenerValorMinMax(txtValorTotalNota, 0, 1000000));

		btnCancelar.setOnAction(e -> {
			cancelar();
		});

		btnConfirmar.setOnAction(e -> {
			confirmar();
		});

		cmbTipo.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					txtFornecedor.requestFocus();

				}

			}
		});

		txtFornecedor.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					txtValorTotalNota.requestFocus();

				}

			}
		});

		txtValorTotalNota.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					txtDataCompra.requestFocus();

				}

			}
		});

		txtDataCompra.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					confirmar();

				}

			}
		});

	}

	private void listaDados() {
		this.despesaDAO = new DespesaDAO(conexaoLocal);
		LocalDate data = despesaDAO.getDataContasPagarPorId(telaRelatorioDespesas.idTabela()).toLocalDate().plusDays(1);
		for (Despesa d : despesaDAO.listaTodosId(telaRelatorioDespesas.idTabela())) {
			cmbTipo.setValue(d.getTipoDespesa());
			txtValorTotalNota.setText(String.valueOf(d.getValor()));
			txtFornecedor.setText(d.getDescricao());
			txtDataCompra.setValue(data);
		}
		

	}

	public void confirmar() {
		String fornecedor = null, tipo = null;
		BigDecimal valor = null;
		Date data = null;

		if (cmbTipo.getValue() == null) {
			ValidationFields.checkEmptyFields(cmbTipo);
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Selecione o tipo de despesa !");
			dlg.showAndWait();
			cmbTipo.requestFocus();
			return;

		} else {
			tipo = cmbTipo.getValue();
		}

		if (txtFornecedor.getText() == null || txtFornecedor.getText().isEmpty()) {
			ValidationFields.checkEmptyFields(txtFornecedor);
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Preencha a descrição da despesa !");
			dlg.showAndWait();
			txtFornecedor.requestFocus();
			return;

		} else {
			fornecedor = txtFornecedor.getText();
		}

		if (txtValorTotalNota.getText() == null || txtValorTotalNota.getText().isEmpty()) {
			ValidationFields.checkEmptyFields(txtValorTotalNota);
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Preencha o campo Valor da Despesa!");
			dlg.showAndWait();
			txtValorTotalNota.requestFocus();
			return;

		} else {

			valor = new BigDecimal(txtValorTotalNota.getText().replace(".", "").replaceAll(",", "."));
		}

		if (txtDataCompra.getValue() == null) {
			ValidationFields.checkEmptyFields(txtDataCompra);
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Preencha o campo data de emissão Nota!");
			dlg.showAndWait();
			txtDataCompra.requestFocus();
			return;

		} else {
			data = java.sql.Date.valueOf(txtDataCompra.getValue());
		}

		Despesa despesa = new Despesa(telaRelatorioDespesas.idTabela(), fornecedor, valor, data, tipo);
		ButtonType sim = new ButtonType("SIM", ButtonBar.ButtonData.YES);
		ButtonType nao = new ButtonType("NÃO", ButtonBar.ButtonData.NO);
		Alert alert = new Alert(AlertType.CONFIRMATION, "Deseja realmente atualizaros dados da DESPESA ?", sim, nao);
		Optional<ButtonType> result = alert.showAndWait();
		if (result.get().equals(sim)) {
			this.despesaDAO = new DespesaDAO(conexaoLocal);
			boolean sucesso = despesaDAO.atualizar(despesa);
			
			if (sucesso) {
				Alert dlg = new Alert(AlertType.INFORMATION);
				dlg.setContentText("Dados atualizados com sucesso!");
				dlg.showAndWait();
				voltarTela();
			}

		}

	}

	private void comboBox() {
		String despesa = new String("DESPESA OFICINA");
		String despesa1 = new String("DESPESA DIVERSAS");
		String despesa2 = new String("DESPESA FUNCIONARIO");
		String despesa3 = new String("DESPESA COMPRA PECAS");

		ArrayList<String> lista = new ArrayList<>();
		lista.add(despesa);
		lista.add(despesa1);
		lista.add(despesa2);
		lista.add(despesa3);

		cmbTipo.getItems().addAll(lista);
	}

	public void cancelar() {
		Alert alerta = new Alert(AlertType.CONFIRMATION);
		alerta.setTitle("Confirmação de Cancelamento");
		alerta.setHeaderText("Voc� quer mesmo cancelar ? ");
		alerta.setContentText("Todos os dados preenchidos serão perdidos \nVoc� tem certeza?");
		Optional<ButtonType> escolha = alerta.showAndWait();

		if (escolha.get() == ButtonType.OK) {
			Stage stage = (Stage) btnCancelar.getScene().getWindow();
			stage.close();
		} else {

		}
	}

	public void voltarTela() {
		Stage stage = (Stage) btnConfirmar.getScene().getWindow();
		stage.close();
	}

}
