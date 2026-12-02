package br.com.sistema.controll;

import java.net.URL;

import br.com.sistema.conexao.ConexaoLocal;
import br.com.sistema.conexao.MigracaoBanco;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

public class Principal extends Application {

	protected Stage stage;
	private static ConexaoLocal conexaoLocal = null;

	public static void main(String[] args) {
		conexaoLocal = new ConexaoLocal();
		MigracaoBanco.executar(conexaoLocal);

		try {
			launch(args);
		} catch (Exception e) {

		} finally {
			ConexaoLocal.fecharConexao();
			System.exit(0);

		}
	}

	@Override
	public void start(Stage arg0) throws Exception {
		stage = new Stage();
		Image image = new Image("/br/com/sistema/icones/W3.png");

		stage.setTitle("Sistema Ordem de Serviço");
		stage.getIcons().add(image);
		URL FXML = this.getClass().getResource("/br/com/sistema/view/TelaLogin.fxml");

		Parent painel = (Parent) FXMLLoader.load(FXML);
		stage.setScene(new Scene(painel));
		stage.initStyle(StageStyle.UNDECORATED);
		stage.show();
		stage.setResizable(false);
	}

	public static ConexaoLocal getConexaoLocal() {
		return conexaoLocal;
	}
}
