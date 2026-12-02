package br.com.sistema.conexao;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;

public class VerificaConexao {

    public static boolean verificarConexaoComInternet() {
        Socket socket = new Socket();
        InetSocketAddress endereco = new InetSocketAddress("www.google.com", 80);
        try {
            socket.connect(endereco, 3000);
            return true;
        } catch (IOException e) {
            return false;
        } finally {
            try {
                socket.close();
            } catch (IOException e) {
                // ignora
            }
        }
    }
}

