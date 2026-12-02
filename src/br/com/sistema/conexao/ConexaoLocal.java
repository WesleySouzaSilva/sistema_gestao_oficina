package br.com.sistema.conexao;

import java.sql.Connection;

import java.sql.DriverManager;
import java.sql.SQLException;

import javax.swing.JOptionPane;

public class ConexaoLocal {

	private static Connection conexao = null;
	private static String nomeBanco;
	private static String usuario;
	private static String senha;

	//private static final int MAX_TENTATIVAS = 3;
	//private static final int ESPERA_ENTRE_TENTATIVAS_MS = 5000;
	private static int tamanhoDaPool = 5; // número de conexões à serem mantidas na pool

	public ConexaoLocal() {
		nomeBanco = ConfigBanco.banco();
		usuario = ConfigBanco.usuario();
		senha = ConfigBanco.senha();
	}

	public synchronized Connection getConexao() {
		try {
			if (conexao == null || !conexao.isValid(2)) {
				abrirConexao();
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return conexao;
	}

	private static void abrirConexao() {
	    try {
	        Class.forName("com.mysql.cj.jdbc.Driver");

	        String url = "jdbc:mysql://localhost:3306/" + nomeBanco
	                + "?autoReconnect=true&useSSL=false&serverTimezone=America/Sao_Paulo"
	                + "&socketTimeout=30000&connectTimeout=10000";

	        conexao = DriverManager.getConnection(url, usuario, senha);
	        System.out.println("[INFO] Nova conexao aberta com sucesso");

	    } catch (ClassNotFoundException e) {
	        System.err.println("[ERRO] Driver JDBC não encontrado: " + e.getMessage());
	        JOptionPane.showMessageDialog(null,
	                "Driver MySQL não encontrado no classpath.",
	                "Erro de Conexão", JOptionPane.ERROR_MESSAGE);
	    } catch (SQLException e) {
	        System.err.println("[ERRO] Falha ao conectar ao banco: " + e.getMessage());
	        JOptionPane.showMessageDialog(null,
	                "Falha ao conectar ao banco de dados.\nDetalhes: " + e.getMessage(),
	                "Erro de Conexão", JOptionPane.ERROR_MESSAGE);
	    }
	}

	public static void fecharConexao() {
		try {
			if (conexao != null) {
				conexao.close();
				System.out.println("[INFO] Conexao fechada com sucesso");
			}
		} catch (SQLException e) {
			System.err.println("[ERRO] Falha ao fechar a conexão: " + e.getMessage());
		}
	}

	public static void startPool() {
		for (int i = 0; i < tamanhoDaPool; i++) {
			abrirConexao();
		}
	}

	public static void stopPool() {
		fecharConexao();
	}

}
