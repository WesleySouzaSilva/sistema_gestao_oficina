package br.com.sistema.controll;

import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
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
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;

public class TelaNovoFuncionario {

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
	private FuncionarioDAO funcionarioDAO = null;

	public void initialize() {
		txtNome.textProperty().addListener(new ListenerParaMaiusculas(txtNome));
		txtSalarioBase.addEventFilter(KeyEvent.KEY_TYPED, new FiltroFlutuante(7, false));
		txtSalarioBase.focusedProperty().addListener(new ListenerValorMinMax(txtSalarioBase, 0, 100000));
		txtComissao.addEventFilter(KeyEvent.KEY_TYPED, new FiltroInteiro(2));
		tipoUsuario();

		btnCancelar.setOnAction(e -> {
			cancelar();
		});

		btnConfirmar.setOnAction(e -> {
			try {
				salvar();
			} catch (SQLException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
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
					try {
						salvar();
					} catch (SQLException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					return;
				}

			}
		});
	}

	public void salvar() throws SQLException {
		String nome = null, profissao = null, comissao = null;
		BigDecimal salario = null;
		if (txtNome.getText().isEmpty() || txtNome.getText() == null) {
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Preencha o campo NOME!!!");
			dlg.showAndWait();
			txtNome.requestFocus();
			return;
		} else {
			boolean verifica = true;
			String teste = txtNome.getText();
			if (verifica == isRegistro(teste)) {
				ValidationFields.checkEmptyFields(txtNome);
				Alert dlg = new Alert(AlertType.INFORMATION);
				dlg.setContentText("Funcionario " + txtNome.getText() + " J� cadastrado");
				dlg.showAndWait();
				txtNome.requestFocus();
				return;
			} else {
				nome = txtNome.getText();

			}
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

		String ativo = new String("SIM");
		Funcionario funcionario = new Funcionario(null, nome, profissao, salario, comissao, ativo);

		if (txtNome.getText() != null && cmbProfissao.getValue() != null) {

			boolean sucess = true;

			if (sucess) {
				Alert alerta = new Alert(AlertType.CONFIRMATION);
				alerta.setTitle("Confirmação de INCLUSÃO");
				alerta.setHeaderText("Voc� quer mesmo cadastrar um novo FUNCIONARIO ? ");
				alerta.setContentText("O Funcionario " + txtNome.getText() + " ser� cadastrado! \nVoc� tem certeza?");
				Optional<ButtonType> escolha = alerta.showAndWait();

				if (escolha.get() == ButtonType.OK) {
					this.funcionarioDAO = new FuncionarioDAO(conexaoLocal);
					boolean sucesso = funcionarioDAO.inserir(funcionario);
					System.out.println("sucesso : " + sucesso);

					
					voltarTela();

				} else {
					Alert alert = new Alert(AlertType.ERROR);
					alert.setTitle("Confirmação de INCLUSÃO");
					alert.setHeaderText("Erro ao cadastrar um novo Funcionario! ");
				}
			}
		}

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
		String usuario = new String("MECANICO");
		lista.add(usuario);

		observa = FXCollections.observableArrayList(lista);
		cmbProfissao.setItems(observa);

	}

	public void voltarTela() {
		Stage stage = (Stage) btnCancelar.getScene().getWindow();
		stage.close();
	}

	public boolean isRegistro(String campo) throws SQLException {
		boolean result = false;

		String sql = "SELECT * FROM funcionario WHERE nome = ? ";

		PreparedStatement cmd = conexaoLocal.getConexao().prepareStatement(sql);
		cmd.setString(1, campo);
		ResultSet rs = cmd.executeQuery();
		if (rs.next()) {
			result = true;

		}

		
		return result;

	}
}
