package br.com.sistema.conexao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {

    private Connection conexao = null;
    private final String nomeBanco;
    private final String usuario;
    private final String senha;

    private static final int MAX_TENTATIVAS = 3;
    private static final int ESPERA_ENTRE_TENTATIVAS_MS = 5000;

    public Conexao(String nomeBanco, String usuario, String senha) {
        this.nomeBanco = nomeBanco;
        this.usuario = usuario;
        this.senha = senha;
        abrirConexao();
    }

    public synchronized Connection getConexao() {
        try {
            if (conexao == null || conexao.isClosed() || !conexao.isValid(2)) {
                System.out.println("[INFO] Conexao inválida ou fechada, reabrindo...");
                abrirConexao();
            }
        } catch (SQLException e) {
            System.err.println("[ERRO] Falha ao validar conexao: " + e.getMessage());
            if (e.getMessage() != null && e.getMessage().toLowerCase().contains("connection closed")) {
                System.out.println("[INFO] Conexao fechada detectada, reabrindo...");
            }
            abrirConexao();
        }
        return conexao;
    }

    private void abrirConexao() {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("[ERRO] Driver JDBC do MySQL não encontrado: " + e.getMessage());
            e.printStackTrace();
            return;
        }

        String url = "jdbc:mysql://localhost:3306/" + nomeBanco
                + "?autoReconnect=true&useTimezone=true&serverTimezone=UTC"
                + "&socketTimeout=30000&connectTimeout=10000"
                + "&useSSL=false";

        SQLException ultimoErro = null;

        for (int tentativa = 1; tentativa <= MAX_TENTATIVAS; tentativa++) {
            try {
                System.out.println("[INFO] Tentativa " + tentativa + " de " + MAX_TENTATIVAS + " para conectar ao banco...");
                conexao = DriverManager.getConnection(url, usuario, senha);
                System.out.println("[INFO] Conexao aberta com sucesso na tentativa " + tentativa + ".");
                return;

            } catch (SQLException e) {
                ultimoErro = e;
                System.err.println("[ERRO] Tentativa " + tentativa + " falhou: " + e.getMessage());

                if (tentativa < MAX_TENTATIVAS) {
                    System.out.println("[INFO] Aguardando " + (ESPERA_ENTRE_TENTATIVAS_MS / 1000) + "s antes da próxima tentativa...");
                    try {
                        Thread.sleep(ESPERA_ENTRE_TENTATIVAS_MS);
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                        System.err.println("[AVISO] Espera entre tentativas foi interrompida.");
                        break;
                    }
                }
            }
        }

        System.err.println("[ERRO] Falha ao conectar após " + MAX_TENTATIVAS + " tentativas. "
                + (ultimoErro != null ? ultimoErro.getMessage() : "Erro desconhecido"));
    }

    public synchronized void fecharConexao() {
        if (conexao != null) {
            try {
                conexao.close();
                conexao = null;
                System.out.println("[INFO] Conexao fechada com sucesso.");
            } catch (SQLException e) {
                System.err.println("[ERRO] Falha ao fechar conexao: " + e.getMessage());
            }
        }
    }
}