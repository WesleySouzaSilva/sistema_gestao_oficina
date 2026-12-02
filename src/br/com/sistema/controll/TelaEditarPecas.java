package br.com.sistema.controll;

import java.math.BigDecimal;
import java.util.Optional;

import br.com.sistema.conexao.ConexaoLocal;
import br.com.sistema.filtros.FiltroFlutuante;
import br.com.sistema.filtros.FiltroInteiro;
import br.com.sistema.listeners.ListenerParaMaiusculas;
import br.com.sistema.listeners.ListenerValorMinMax;
import br.com.sistema.model.Pecas;
import br.com.sistema.model.dao.PecasOrcamentoDAO;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;

public class TelaEditarPecas {

	private Runnable callback;
	
	@FXML
	private Button btnConfirmar;

	@FXML
	private Button btnCancelar;

	@FXML
	private TextField txtNumero;

	@FXML
	private TextField txtQuantidade;

	@FXML
	private TextField txtValorUnitario;

	@FXML
	private TextField txtDescricao;

	private TelaHome telaHome = new TelaHome();
	private PecasOrcamentoDAO pecasOrcamentoDAO = null;

	private ConexaoLocal conexaoLocal = Principal.getConexaoLocal();

	public void initialize() {

		txtDescricao.textProperty().addListener(new ListenerParaMaiusculas(txtDescricao));

		txtValorUnitario.addEventFilter(KeyEvent.KEY_TYPED, new FiltroFlutuante(7, false));
		txtValorUnitario.focusedProperty().addListener(new ListenerValorMinMax(txtValorUnitario, 0, 100000));

		txtQuantidade.addEventFilter(KeyEvent.KEY_TYPED, new FiltroInteiro(5));

		listaDados();

		btnCancelar.setOnAction(e -> {
			cancelar();

		});

		btnConfirmar.setOnAction(e -> {
			confimar();
		});

	}

	private void listaDados() {
		txtNumero.setText(telaHome.tblPecasId().toString());
		this.pecasOrcamentoDAO = new PecasOrcamentoDAO(conexaoLocal);
		for (Pecas p : pecasOrcamentoDAO.getIdPecas(telaHome.tblPecasId())) {
			txtDescricao.setText(p.getProduto());
			txtQuantidade.setText(p.getQuantidade().toString());
			txtValorUnitario.setText(p.getValorUnitario().toString());
		}
		

	}

	private void confimar() {
		Integer quantidade = null;
		BigDecimal valorUnitario = null, valorTotal = null;
		String descricao = null;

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

		if (txtQuantidade.getText() == null || txtQuantidade.getText().isEmpty()) {
			ValidationFields.checkEmptyFields(txtQuantidade);
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Preencha com a quantidade !!!");
			dlg.showAndWait();
			txtQuantidade.requestFocus();
			return;
		} else {

			int quant = 0;
			quantidade = Integer.parseInt(txtQuantidade.getText());
			if (quantidade <= quant) {
				ValidationFields.checkEmptyFields(txtQuantidade);
				Alert dlg = new Alert(AlertType.ERROR);
				dlg.setContentText("Preencha com a quantidade valida !!!");
				dlg.setHeaderText("Quantidade tem que ser maior que 0 !");
				dlg.showAndWait();
				txtQuantidade.requestFocus();
				return;
			}
			quantidade = Integer.parseInt(txtQuantidade.getText());
		}

		if (txtValorUnitario.getText() == null || txtValorUnitario.getText().isEmpty()) {
			ValidationFields.checkEmptyFields(txtValorUnitario);
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Preencha com o valor unitario do produto!!!");
			dlg.showAndWait();
			txtValorUnitario.requestFocus();
			return;
		} else {
			valorUnitario = new BigDecimal(txtValorUnitario.getText().replace(",", "."));

		}

		if (txtValorUnitario.getText() != null && txtQuantidade.getText() != null) {
			BigDecimal qtde = new BigDecimal(txtQuantidade.getText());
			valorTotal = valorUnitario.multiply(qtde);
		}

		Pecas pecas = new Pecas(telaHome.tblPecasId(), descricao, quantidade, valorUnitario, valorTotal, null, null);

		ButtonType sim = new ButtonType("SIM", ButtonBar.ButtonData.YES);
		ButtonType nao = new ButtonType("NAO", ButtonBar.ButtonData.NO);
		Alert alert = new Alert(AlertType.INFORMATION, "Deseja Realmente Atualizar os Dados da Peça ?", sim, nao);

		Optional<ButtonType> result = alert.showAndWait();
		if (result.get().equals(sim)) {
			this.pecasOrcamentoDAO = new PecasOrcamentoDAO(conexaoLocal);
			boolean sucesso = pecasOrcamentoDAO.atualizar(pecas);
			
			if (sucesso) {
				Alert dlg = new Alert(AlertType.INFORMATION);
				dlg.setContentText("Peca atualizada com sucesso!");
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
