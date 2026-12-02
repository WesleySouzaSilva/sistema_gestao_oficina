package br.com.sistema.conexao;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Lê os dados de acesso ao banco do arquivo config.properties,
 * que fica ao lado do .jar e nunca é enviado ao repositório.
 * Modelo: config.properties.example
 */
public final class ConfigBanco {

	private static final Properties PROPS = new Properties();

	static {
		try (InputStream in = new FileInputStream("config.properties")) {
			PROPS.load(in);
		} catch (IOException e) {
			System.err.println("[AVISO] config.properties não encontrado; usando valores padrão.");
		}
	}

	private ConfigBanco() {
	}

	public static String banco() {
		return PROPS.getProperty("db.nome", "sistema_os");
	}

	public static String usuario() {
		return PROPS.getProperty("db.usuario", "root");
	}

	public static String senha() {
		return PROPS.getProperty("db.senha", "");
	}

	public static Conexao novaConexao() {
		return new Conexao(banco(), usuario(), senha());
	}
}
