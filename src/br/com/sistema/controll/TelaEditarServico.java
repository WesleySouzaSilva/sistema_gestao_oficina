package br.com.sistema.controll;

import java.math.BigDecimal;
import java.util.Optional;

import br.com.sistema.conexao.ConexaoLocal;
import br.com.sistema.filtros.FiltroFlutuante;
import br.com.sistema.listeners.ListenerParaMaiusculas;
import br.com.sistema.listeners.ListenerValorMinMax;
import br.com.sistema.model.Servico;
import br.com.sistema.model.dao.ServicoOrcamentoDAO;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;

public class TelaEditarServico {

	private Runnable callback;

	@FXML
	private Button btnConfirmar;

	@FXML
	private Button btnCancelar;

	@FXML
	private TextField txtNumeroOrcOs;

	@FXML
	private ComboBox<String> cmbFuncionario;

	@FXML
	private TextField txtDescricao;

	@FXML
	private TextField txtValor;

	private TelaHome telaHome = new TelaHome();
	private ServicoOrcamentoDAO servicoOrcamentoDAO = null;

	private ConexaoLocal conexaoLocal = Principal.getConexaoLocal();

	public void initialize() {

		txtDescricao.textProperty().addListener(new ListenerParaMaiusculas(txtDescricao));

		txtValor.addEventFilter(KeyEvent.KEY_TYPED, new FiltroFlutuante(7, false));
		txtValor.focusedProperty().addListener(new ListenerValorMinMax(txtValor, 0, 100000));

		listaDados();

		btnCancelar.setOnAction(e -> {
			cancelar();

		});

		btnConfirmar.setOnAction(e -> {
			confimar();
		});

	}

	private void listaDados() {
		txtNumeroOrcOs.setText(telaHome.tblListaId().toString());
		this.servicoOrcamentoDAO = new ServicoOrcamentoDAO(conexaoLocal);
		for (Servico s : servicoOrcamentoDAO.buscarIdServicoDados(telaHome.tbServicoId())) {
			txtDescricao.setText(s.getDescricao());
			txtValor.setText(s.getValor().toString());
			cmbFuncionario.setValue(s.getFuncionario());
			
		}
		

	}

	private void confimar() {
		BigDecimal valorTotal = null;
		String descricao = null, funcionario = null;

		

		if (cmbFuncionario.getValue() == null) {
			ValidationFields.checkEmptyFields(cmbFuncionario);
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Selecione o menu tecnico !!!");
			dlg.showAndWait();
			cmbFuncionario.requestFocus();
			return;
		} else {
			funcionario = cmbFuncionario.getValue();
		}

		if (txtDescricao.getText().isEmpty()) {
			ValidationFields.checkEmptyFields(txtDescricao);
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Preencha a descricao do item !!!");
			dlg.showAndWait();
			txtDescricao.requestFocus();
			return;
		} else {
			descricao = txtDescricao.getText();
		}

		if (txtValor.getText() == null || txtValor.getText().isEmpty()) {
			ValidationFields.checkEmptyFields(txtValor);
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Preencha com o valor unitario do produto!!!");
			dlg.showAndWait();
			txtValor.requestFocus();
			return;
		} else {
			valorTotal = new BigDecimal(txtValor.getText().replace(",", "."));

		}

		Servico servi = new Servico(telaHome.tbServicoId(), null, descricao, funcionario, valorTotal, null,
				null);

		ButtonType sim = new ButtonType("SIM", ButtonBar.ButtonData.YES);
		ButtonType nao = new ButtonType("NAO", ButtonBar.ButtonData.NO);
		Alert alert = new Alert(AlertType.INFORMATION, "Deseja Realmente Atualizar os Dados do Serviço ?", sim, nao);

		Optional<ButtonType> result = alert.showAndWait();
		if (result.get().equals(sim)) {
			this.servicoOrcamentoDAO =new ServicoOrcamentoDAO(conexaoLocal);
			boolean sucesso = servicoOrcamentoDAO.atualizarDadosServico(servi);
			
			if (sucesso) {
				Alert dlg = new Alert(AlertType.INFORMATION);
				dlg.setContentText("Servico atualizado com sucesso!");
				dlg.showAndWait();
				if (callback != null) {
					callback.run();
				}
				voltarTela();
			}
		}

	}

	private void cancelar() {
		Alert alerta = new Alert(AlertType.CONFIRMATION);
		alerta.setTitle("Confirmacao de Cancelamento!");
		alerta.setHeaderText("Voce quer mesmo Cancelar ? ");
		alerta.setContentText("Todos os dados preenchidos serao perdidos \nVoce tem certeza?");
		Optional<ButtonType> escolha = alerta.showAndWait();
		if (escolha.get() == ButtonType.OK) {
			Stage stage = (Stage) btnCancelar.getScene().getWindow();
			stage.close();
		}

	}

	private void voltarTela() {
		Stage stage = (Stage) btnCancelar.getScene().getWindow();
		stage.close();
	}

	public void setCallback(Runnable callback) {
		this.callback = callback;
	}

}
