package br.com.sistema.controll;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Optional;

import br.com.sistema.conexao.ConexaoLocal;
import br.com.sistema.filtros.FiltroFlutuante;
import br.com.sistema.filtros.FiltroInteiro;
import br.com.sistema.listeners.ListenerParaMaiusculas;
import br.com.sistema.listeners.ListenerValorMinMax;
import br.com.sistema.model.Funcionario;
import br.com.sistema.model.dao.FuncionarioDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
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

public class TelaEditarFuncionario {

	@FXML
	private TextField txtNome;

	@FXML
	private ComboBox<String> cmbProfissao;

	@FXML
	private TextField txtSalarioBase;

	@FXML
	private TextField txtComissao;

	@FXML
	private Button btnConfirmar;

	@FXML
	private Button btnCancelar;

	private ConexaoLocal conexaoLocal = Principal.getConexaoLocal();
	private ObservableList<String> observa;
	private ArrayList<String> lista = new ArrayList<>();
	private Integer id;
	private FuncionarioDAO funcionarioDAO = null;

	public void initialize() {
		TelaPrincipalFuncionario usu = new TelaPrincipalFuncionario();
		id = usu.idFuncionario();
		System.out.println("id recebido :" + id);

		txtNome.textProperty().addListener(new ListenerParaMaiusculas(txtNome));
		txtSalarioBase.addEventFilter(KeyEvent.KEY_TYPED, new FiltroFlutuante(7, false));
		txtSalarioBase.focusedProperty().addListener(new ListenerValorMinMax(txtSalarioBase, 0, 100000));
		txtComissao.addEventFilter(KeyEvent.KEY_TYPED, new FiltroInteiro(2));
		tipoUsuario();
		acaoFuncionario();

		btnCancelar.setOnAction(e -> {
			cancelar();
		});

		btnConfirmar.setOnAction(e -> {
			salvar();
		});

		txtNome.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					cmbProfissao.requestFocus();
					return;
				}

			}
		});

		cmbProfissao.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					salvar();
					return;
				}
			}
		});
	}

	public void salvar() {
		String nome = null, profissao = null, comissao = null;
		BigDecimal salario = null;
		if (txtNome.getText().isEmpty() || txtNome.getText() == null) {
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Preencha o campo NOME!!!");
			dlg.showAndWait();
			txtNome.requestFocus();
			return;
		} else {
			nome = txtNome.getText();
		}

		if (cmbProfissao.getValue() == null) {
			ValidationFields.checkEmptyFields(cmbProfissao);
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Selecine o campo PROFISSÃO");
			dlg.showAndWait();
			cmbProfissao.requestFocus();
			return;

		} else {

			profissao = cmbProfissao.getValue().toString();
		}

		if (txtSalarioBase.getText().isEmpty() || txtSalarioBase.getText() == null) {
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Preencha o campo Salario Base!!!");
			dlg.showAndWait();
			txtSalarioBase.requestFocus();
			return;
		} else {
			salario = new BigDecimal(txtSalarioBase.getText().replace(".", "").replaceAll(",", "."));
		}

		if (txtComissao.getText().isEmpty() || txtComissao.getText() == null) {
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Preencha o campo Comissão!!!");
			dlg.showAndWait();
			txtComissao.requestFocus();
			return;
		} else {
			comissao = txtComissao.getText();
		}

		Funcionario funcionario = new Funcionario(id, nome, profissao, salario, comissao, null);
		if (txtNome.getText() != null && cmbProfissao.getValue() != null) {

			boolean sucess = true;

			if (sucess) {
				Alert alerta = new Alert(AlertType.CONFIRMATION);
				alerta.setTitle("Confirmação de EDIÇÃO");
				alerta.setHeaderText("Voc� quer mesmo EDITAR o FUNCIONARIO ? ");
				alerta.setContentText("O Funcionario " + txtNome.getText() + " ser� Editado! \nVoc� tem certeza?");
				Optional<ButtonType> escolha = alerta.showAndWait();

				if (escolha.get() == ButtonType.OK) {
					this.funcionarioDAO = new FuncionarioDAO(conexaoLocal);
					boolean sucesso = funcionarioDAO.atualizar(funcionario);
					System.out.println("sucesso : " + sucesso);

					
					voltarTela();

				} else {
					Alert alert = new Alert(AlertType.ERROR);
					alert.setTitle("Confirmação de EDIÇÃO");
					alert.setHeaderText("Erro ao editar um novo Funcionario! ");
				}
			}
		}

	}

	public void voltarTela() {
		Stage stage = (Stage) btnCancelar.getScene().getWindow();
		stage.close();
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

	public void tipoUsuario() {
		String administrador = new String("MECANICO");
		String usuario = new String("CORDENADOR");

		lista.add(administrador);
		lista.add(usuario);

		observa = FXCollections.observableArrayList(lista);
		cmbProfissao.setItems(observa);

	}

	public void acaoFuncionario() {
		this.funcionarioDAO = new FuncionarioDAO(conexaoLocal);
		for (Funcionario funcionario : funcionarioDAO.buscarId(id)) {
			txtNome.setText(funcionario.getNome());
			txtSalarioBase.setText(String.valueOf(funcionario.getSalarioBase()));
			txtComissao.setText(funcionario.getComissao());
		}
		
	}
}
