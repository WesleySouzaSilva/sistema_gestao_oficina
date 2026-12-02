package br.com.sistema.controll;

import java.math.BigDecimal;
import java.util.Optional;

import br.com.sistema.conexao.ConexaoLocal;
import br.com.sistema.filtros.FiltroFlutuante;
import br.com.sistema.filtros.FiltroInteiro;
import br.com.sistema.listeners.ListenerFormatarMonetario;
import br.com.sistema.listeners.ListenerParaMaiusculas;
import br.com.sistema.model.Orcamento;
import br.com.sistema.model.OrdemServico;
import br.com.sistema.model.Servico;
import br.com.sistema.model.TipoServico;
import br.com.sistema.model.dao.ServicoOrcamentoDAO;
import br.com.sistema.model.dao.ServicoOsDAO;
import br.com.sistema.model.dao.TipoServicoDAO;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;

public class TelaServico {

	@FXML
	private TextField txtNumeroOrcOs;

	@FXML
	private TextField txtDescricao;

	@FXML
	private TextField txtValor;

	@FXML
	private Button btnConfirmar;

	@FXML
	private Button btnCancelar;

	@FXML
	private ComboBox<TipoServico> cmbFuncionario;

	private Stage stage;
	private ConexaoLocal conexaoLocal = Principal.getConexaoLocal();
	private ServicoOrcamentoDAO servicoOrcamentoDAO = null;
	private ServicoOsDAO servicoOsDAO = null;
	private TelaHome tela;
	private TipoServicoDAO tipoServicoDAO = null;

	public void initialize() {
		tela = new TelaHome();
		btnCancelar.setOnAction(e -> {
			cancelar();
		});

		btnConfirmar.setOnAction(e -> {
			acaoSalvar();
		});

		txtNumeroOrcOs.setEditable(false);
		txtNumeroOrcOs.setText(String.valueOf(tela.tblListaId()));
		carregaComboBoxVendedor();
		txtDescricao.textProperty().addListener(new ListenerParaMaiusculas(txtDescricao));

		txtValor.addEventFilter(KeyEvent.KEY_TYPED, new FiltroInteiro(7));
		txtValor.addEventFilter(KeyEvent.KEY_TYPED, new FiltroFlutuante(7, true));
		txtValor.focusedProperty().addListener(new ListenerFormatarMonetario(txtValor, 2));

		cmbFuncionario.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					txtDescricao.requestFocus();
					return;
				}

			}
		});

		txtValor.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					acaoSalvar();
				}

			}
		});

		txtDescricao.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					txtValor.requestFocus();
					return;
				}

			}
		});
	}

	public void cancelar() {
		Alert alerta = new Alert(AlertType.CONFIRMATION);
		alerta.setTitle("Confirmação de Cancelamento");
		alerta.setHeaderText("Voc� quer mesmo cancelar ? ");
		alerta.setContentText("Todos os dados preenchidos serão perdidos \nVoc� tem certeza?");
		Optional<ButtonType> escolha = alerta.showAndWait();

		if (escolha.get() == ButtonType.OK) {
			stage = (Stage) btnCancelar.getScene().getWindow();
			stage.close();
		} else {

		}
	}

	public void acaoSalvar() {
		String descricao = null, valorTxt = null, funcionario = null;

		BigDecimal valor = null;

		if (cmbFuncionario.getValue() == null) {
			ValidationFields.checkEmptyFields(cmbFuncionario);
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Selecione o Técnico Responsavel !!!");
			cmbFuncionario.requestFocus();
			dlg.showAndWait();
			return;
		} else {
			funcionario = cmbFuncionario.getValue().toString();
		}

		if (txtDescricao.getText() == null || txtDescricao.getText().isEmpty()) {
			ValidationFields.checkEmptyFields(txtDescricao);
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Descreva o Serviço !!!");
			dlg.showAndWait();
			txtDescricao.requestFocus();
			return;
		} else {
			descricao = txtDescricao.getText();
		}

		if (txtValor.getText() == null || txtValor.getText().isEmpty()) {
			ValidationFields.checkEmptyFields(txtValor);
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Preencha com um valor!!!");
			dlg.showAndWait();
			txtValor.requestFocus();
			return;
		} else {
			valorTxt = txtValor.getText();
			valor = new BigDecimal(valorTxt.replace(".", "").replace(",", "."));

		}

		Orcamento orcamento = new Orcamento(tela.tblListaId(), null, null, null, null, null, null, null, null, null);
		OrdemServico os = new OrdemServico(tela.tblListaId(), null, null, null, null, null, null, null, null, null, null);
		txtNumeroOrcOs.setText(String.valueOf(tela.tblListaId()));
		Servico serOrcamento = new Servico(null, null, descricao, funcionario, valor, orcamento, null);
		Servico serOs = new Servico(null, null, descricao, funcionario, valor, null, os);

		if (txtDescricao.getText() != null && txtValor.getText() != null) {

			boolean sucesso = true;

			if (sucesso) {

				Alert alerta = new Alert(AlertType.CONFIRMATION);
				alerta.setTitle("Confirmação de INCLUSÃO");
				alerta.setHeaderText("Voc� quer mesmo cadastrar um novo Servico ? ");
				Optional<ButtonType> escolha = alerta.showAndWait();

				if (escolha.get() == ButtonType.OK) {
					this.servicoOrcamentoDAO = new ServicoOrcamentoDAO(conexaoLocal);
					String aberto = new String("Aberto");
					tela = new TelaHome();
					String telaHome = tela.ComboBox();
					System.out.println("telaHome : " + telaHome);
					if (telaHome.equalsIgnoreCase(aberto)) {
						boolean suces = servicoOrcamentoDAO.inserirComFuncionario(serOrcamento);
						System.out.println("inserir servico orçamento :" + suces);
						
						voltarTela();
					} else {
						this.servicoOsDAO = new ServicoOsDAO(conexaoLocal);
						boolean suces = servicoOsDAO.inserirComFuncionario(serOs);
						System.out.println("inserir servico os :" + suces);
						
						voltarTela();
					}
				}

			} else {
				Alert alert = new Alert(AlertType.ERROR);
				alert.setTitle("Confirmação de INCLUSÃO");
				alert.setHeaderText("Erro ao cadastrar um novo Servico! ");

			}
		}
	}

	public void voltarTela() {
		stage = (Stage) btnCancelar.getScene().getWindow();
		stage.close();
	}

	public void carregaComboBoxVendedor() {
		this.tipoServicoDAO = new TipoServicoDAO(conexaoLocal);
		cmbFuncionario.getItems().addAll(tipoServicoDAO.listarTodosFuncionarios());
		cmbFuncionario.toString();
		

	}
}
