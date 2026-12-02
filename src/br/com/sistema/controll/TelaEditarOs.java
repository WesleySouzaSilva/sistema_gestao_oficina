package br.com.sistema.controll;

import java.time.LocalDate;
import java.util.Date;
import java.util.Optional;

import br.com.sistema.conexao.ConexaoLocal;
import br.com.sistema.filtros.FiltroInteiro;
import br.com.sistema.model.OrdemServico;
import br.com.sistema.model.dao.OrdemServicoDAO;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;

public class TelaEditarOs {

	@FXML
	private TextField txtCliente;

	@FXML
	private DatePicker txtDataEntrada;

	@FXML
	private DatePicker txtDataPrometida;

	@FXML
	private TextField txtKm;

	@FXML
	private TextField txtNumero;

	@FXML
	private TextField txtObservacao;

	@FXML
	private TextField txtVeiculo;

	@FXML
	private Button btnCancelar;

	@FXML
	private Button btnConfirmar;

	private ConexaoLocal conexaoLocal = Principal.getConexaoLocal();
	private OrdemServicoDAO ordemServicoDAO = null;
	private TelaHome home = new TelaHome();

	public void initialize() {

		txtKm.addEventFilter(KeyEvent.KEY_TYPED, new FiltroInteiro());

		listaDados();

		btnConfirmar.setOnAction(e -> {
			confirmar();
		});

		btnCancelar.setOnAction(e -> {
			cancelar();
		});

		txtKm.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					txtObservacao.requestFocus();
				}

			}
		});

		txtObservacao.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					txtDataEntrada.requestFocus();
				}

			}
		});

		txtDataEntrada.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					txtDataPrometida.requestFocus();
				}

			}
		});

		txtDataPrometida.setOnKeyPressed(new EventHandler<KeyEvent>() {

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
		this.ordemServicoDAO = new OrdemServicoDAO(conexaoLocal);
		LocalDate dataEntrada = null, dataPrometida = null;
		for (OrdemServico o : ordemServicoDAO.listarDadosPorId(home.tabelaId())) {
			txtNumero.setText(String.valueOf(home.tabelaId()));
			txtCliente.setText(o.getPessoa_id().getNome());
			txtVeiculo.setText(o.getVeiculo_id().getModelo());
			txtKm.setText(o.getKm());
			txtObservacao.setText(o.getObservacao());
			dataEntrada = ordemServicoDAO.getDataOsPorId("data_entrada", home.tabelaId()).toLocalDate().plusDays(1);
			dataPrometida = ordemServicoDAO.getDataOsPorId("data_prometida", home.tabelaId()).toLocalDate().plusDays(1);
			txtDataEntrada.setValue(dataEntrada);
			txtDataPrometida.setValue(dataPrometida);
		}

		
	}

	private void confirmar() {
		String km = null, observacao = null;
		Date data_entrada = null;
		Date data_saida = null;

		this.ordemServicoDAO = new OrdemServicoDAO(conexaoLocal);
		Integer km_anterior = Integer.parseInt(ordemServicoDAO.getKmVeiculo(home.tabelaId(), "id"));
		

		Integer km_atual = null;

		if (txtKm.getText() == null || txtKm.getText().isEmpty()) {
			ValidationFields.checkEmptyFields(txtKm);
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Preencha o campo Km Veiculo!!!");
			dlg.showAndWait();
			txtKm.requestFocus();
			return;

		} else {

			km_atual = Integer.parseInt(txtKm.getText());
			if (km_atual >= km_anterior) {
				km = txtKm.getText();
			} else {
				ValidationFields.checkEmptyFields(txtKm);
				Alert dlg = new Alert(AlertType.WARNING);
				dlg.setContentText("KM invalida!\nUltima KM registrada : " + km_anterior + "\nA KM deve ser superior a "
						+ km_anterior + "");
				dlg.showAndWait();
				txtKm.requestFocus();
				return;
			}
		}

		if (txtObservacao.getText() == null || txtObservacao.getText().isEmpty()) {
			observacao = new String("");
		} else {

			observacao = txtObservacao.getText();
		}

		if (txtDataEntrada.getValue() == null) {
			ValidationFields.checkEmptyFields(txtDataEntrada);
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Preencha com a data de entrada!");
			dlg.showAndWait();
			txtDataEntrada.requestFocus();
			return;
		} else {
			data_entrada = java.sql.Date.valueOf(txtDataEntrada.getValue());
		}

		if (txtDataPrometida.getValue() == null) {
			ValidationFields.checkEmptyFields(txtDataPrometida);
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Preencha com a data prometida!");
			dlg.showAndWait();
			txtDataPrometida.requestFocus();
			return;
		} else {
			data_saida = java.sql.Date.valueOf(txtDataPrometida.getValue());
		}

		if (data_entrada.after(data_saida)) {
			ValidationFields.checkEmptyFields(txtDataPrometida);
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Data prometida esta menor que a data de entrada, corrija para continuar!");
			dlg.showAndWait();
			txtDataPrometida.requestFocus();
			return;
		}

		OrdemServico os = new OrdemServico(home.tabelaId(), null, null, null, data_entrada, data_saida, null, null,
				null, km, observacao);

		ButtonType sim = new ButtonType("SIM", ButtonBar.ButtonData.YES);
		ButtonType nao = new ButtonType("NÃO", ButtonBar.ButtonData.NO);
		Alert alert = new Alert(AlertType.CONFIRMATION, "Deseja realmente atualizar os dados da ORDEM DE SERVIÇO ?",
				sim, nao);
		Optional<ButtonType> result = alert.showAndWait();
		if (result.get().equals(sim)) {
			this.ordemServicoDAO = new OrdemServicoDAO(conexaoLocal);
			boolean sucesso = ordemServicoDAO.atualizar(os);
			
			if (sucesso) {
				Alert dlg = new Alert(AlertType.INFORMATION);
				dlg.setContentText("Dados atualizados com sucesso!");
				dlg.showAndWait();
				voltarTela();
			}
		}
	}

	private void cancelar() {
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

	private void voltarTela() {
		Stage stage = (Stage) btnCancelar.getScene().getWindow();
		stage.close();
	}

}
