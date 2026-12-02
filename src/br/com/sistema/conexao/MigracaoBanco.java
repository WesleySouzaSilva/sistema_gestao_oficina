package br.com.sistema.conexao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Executa pequenas migracoes de schema necessarias ao funcionamento do sistema.
 * Verifica se determinada coluna existe na tabela e, caso nao exista, cria.
 * A operacao e idempotente: rodar varias vezes nao causa erro.
 */
public class MigracaoBanco {

	private static final String[][] COLUNAS = {
			{ "orcamento", "observacao" },
			{ "ordem_servico", "observacao" } };

	public static void executar(ConexaoLocal conexaoLocal) {
		try {
			Connection conexao = conexaoLocal.getConexao();
			if (conexao == null) {
				System.err.println("[MIGRACAO] Conexao indisponivel, migracao nao executada.");
				return;
			}
			for (String[] coluna : COLUNAS) {
				String tabela = coluna[0];
				String nomeColuna = coluna[1];
				if (!colunaExiste(conexao, tabela, nomeColuna)) {
					criarColuna(conexao, tabela, nomeColuna);
				} else {
					System.out.println("[MIGRACAO] Coluna " + tabela + "." + nomeColuna + " ja existe.");
				}
			}
		} catch (SQLException e) {
			System.err.println("[MIGRACAO] Falha ao executar migracao: " + e.getMessage());
			e.printStackTrace();
		}
	}

	private static boolean colunaExiste(Connection conexao, String tabela, String nomeColuna) throws SQLException {
		String sql = "SELECT COUNT(*) FROM INFORMATION_SCHEMA.COLUMNS "
				+ "WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = ? AND COLUMN_NAME = ?";
		PreparedStatement cmd = conexao.prepareStatement(sql);
		cmd.setString(1, tabela);
		cmd.setString(2, nomeColuna);
		ResultSet rs = cmd.executeQuery();
		boolean existe = false;
		if (rs.next()) {
			existe = rs.getInt(1) > 0;
		}
		rs.close();
		cmd.close();
		return existe;
	}

	private static void criarColuna(Connection conexao, String tabela, String nomeColuna) throws SQLException {
		String sql = "ALTER TABLE " + tabela + " ADD COLUMN " + nomeColuna + " VARCHAR(2000) NULL";
		PreparedStatement cmd = conexao.prepareStatement(sql);
		cmd.executeUpdate();
		cmd.close();
		System.out.println("[MIGRACAO] Coluna " + tabela + "." + nomeColuna + " criada com sucesso.");
	}
}
