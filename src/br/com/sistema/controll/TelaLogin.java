package br.com.sistema.controll;

import java.io.IOException;
import java.net.URL;
import java.util.Date;

import br.com.sistema.conexao.ConexaoLocal;
import br.com.sistema.listeners.ListenerParaMaiusculas;
import br.com.sistema.model.dao.UsuarioDAO;
import javafx.application.Platform;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;

public class TelaLogin {

	@FXML
	private Button btnConfirmar;

	@FXML
	private PasswordField txtSenha;

	@FXML
	private TextField txtUsuario;

	@FXML
	private Button btnSair;

	private String permissao = null;
	private static String permissaoStatic = null;
	private static boolean isLogado = false;
	private UsuarioDAO usuarioDAO = null;
	private Date dataSistema = null;

	public void initialize() {

		dataSistema = new Date();
		System.out.println("data sistema : " + dataSistema);
		permissao = new String();

		txtUsuario.textProperty().addListener(new ListenerParaMaiusculas(txtUsuario));
		txtSenha.textProperty().addListener(new ListenerParaMaiusculas(txtSenha));

		textFieldInicial(txtUsuario);

		btnConfirmar.setOnAction(e -> {
			try {
				acaoOK();
			} catch (IOException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		});

		btnSair.setOnAction(e -> {
			acaoSair();
		});
		txtUsuario.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					txtSenha.requestFocus();
					return;
				}

			}
		});
		txtSenha.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					try {
						acaoOK();
					} catch (IOException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}

			}
		});
	}

	public void acaoOK() throws IOException {
		String nome = txtUsuario.getText();
		String senha = txtSenha.getText();
		ConexaoLocal conexao = Principal.getConexaoLocal();
		this.usuarioDAO = new UsuarioDAO(conexao);
		isLogado = usuarioDAO.logar(Principal.getConexaoLocal(), nome, senha);

		if (isLogado) {

			permissaoStatic = txtUsuario.getText();
			((Stage) txtUsuario.getScene().getWindow()).close();
			Stage stage1 = new Stage();

			Image image = new Image("/br/com/sistema/icones/W3.png");

			stage1.setTitle("Sistema Gerenciamento de Orçamentos e Ordem de Serviços");
			stage1.getIcons().add(image);

			URL telaHomeFXML =

					this.getClass().getResource("/br/com/sistema/view/TelaHome.fxml");

			Parent painel = (Parent) FXMLLoader.load(telaHomeFXML);

			stage1.setScene(new Scene(painel));
			stage1.setMaximized(true);
			stage1.show();

		} else {

			Alert dlg = new Alert(AlertType.WARNING);
			dlg.setContentText("Usuario ou Senha incorretos!");
			dlg.showAndWait();
		}

		//conexao.fecharConexao();
	}

	public void acaoSair() {

		Stage stage = (Stage) btnSair.getScene().getWindow();
		stage.close();
	}

	public String permissaoUsuario() {
		return permissao = permissaoStatic;
	}

	public static boolean isLogado() {
		return isLogado;
	}

	public String usuarioNome() {
		return permissao;
	}

	public void textFieldInicial(TextField tf) {
		Platform.runLater(new Runnable() {
			@Override
			public void run() {
				tf.requestFocus();
			}
		});
	}

}
