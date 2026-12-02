package br.com.sistema.controll;

import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

import br.com.sistema.conexao.ConexaoLocal;
import br.com.sistema.filtros.FiltroFlutuante;
import br.com.sistema.filtros.FiltroInteiro;
import br.com.sistema.listeners.ListenerFormatarMonetario;
import br.com.sistema.model.DetalhesPagamento;
import br.com.sistema.model.Pagamento;
import br.com.sistema.model.dao.DetalhesPagamentoDAO;
import br.com.sistema.model.dao.PagamentoDAO;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;

public class TelaPagamentoParcelado {

	@FXML
	private TextField txtValor;

	@FXML
	private ComboBox<String> cmbTipo;

	@FXML
	private DatePicker txtData;

	@FXML
	private Button btnConfirmar;

	private ConexaoLocal conexaoLocal = Principal.getConexaoLocal();

	private TelaRelatorioPagamento telaRelatorioPagamento;


	public void initialize() {
		telaRelatorioPagamento = new TelaRelatorioPagamento();

		txtValor.clear();
		txtValor.addEventFilter(KeyEvent.KEY_TYPED, new FiltroFlutuante(9));
		txtValor.focusedProperty().addListener(new ListenerFormatarMonetario(txtValor, 2));
		carregaComboBoxTipo();

		btnConfirmar.setOnAction(e -> {
			try {
				confirmar();
			} catch (SQLException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		});

		cmbTipo.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					txtValor.clear();
					txtValor.requestFocus();
				}

			}
		});

		txtValor.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					txtData.requestFocus();
				}

			}
		});

		txtData.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					try {
						confirmar();
					} catch (SQLException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}

			}
		});
	}

	public void confirmar() throws SQLException {
	    telaRelatorioPagamento = new TelaRelatorioPagamento();

	    String tipo;
	    BigDecimal valor;
	    java.sql.Date data;

	    // Validação do tipo
	    if (cmbTipo.getValue() == null) {
	        Alert dlg = new Alert(AlertType.INFORMATION);
	        dlg.setContentText("Selecione o Tipo!");
	        dlg.showAndWait();
	        cmbTipo.requestFocus();
	        return;
	    } else {
	        tipo = cmbTipo.getValue().toString();
	    }

	    // Validação do valor
	    if (txtValor.getText() == null || txtValor.getText().isEmpty()) {
	        Alert dlg = new Alert(AlertType.INFORMATION);
	        dlg.setContentText("Preencha com o valor de recebimento!");
	        dlg.showAndWait();
	        txtValor.requestFocus();
	        return;
	    } else {
	        valor = new BigDecimal(txtValor.getText().replaceAll(",", "."));

	        Integer idPagamento = telaRelatorioPagamento.idTabela();
	        PagamentoDAO pagamentoDAO = new PagamentoDAO(conexaoLocal);

	        BigDecimal pendente = pagamentoDAO.buscarValor("valor_pendente", idPagamento);

	        if (valor.compareTo(pendente) > 0) {
	            Alert dlg = new Alert(AlertType.WARNING);
	            dlg.setContentText("Valor " + txtValor.getText() +
	                    " maior do que o saldo devedor!\nSaldo devedor = " + pendente);
	            dlg.showAndWait();
	            txtValor.requestFocus();
	            return;
	        }
	    }

	    // Validação da data
	    if (txtData.getValue() == null) {
	        Alert dlg = new Alert(AlertType.INFORMATION);
	        dlg.setContentText("Selecione o campo Data Recebimento!");
	        dlg.showAndWait();
	        txtData.requestFocus();
	        return;
	    } else {
	        data = java.sql.Date.valueOf(txtData.getValue());
	    }

	    // Confirmação
	    Alert alerta = new Alert(AlertType.CONFIRMATION);
	    alerta.setTitle("Confirmação de Pagamento");
	    alerta.setHeaderText("Você quer mesmo confirmar o recebimento PARCELADO?");
	    Optional<ButtonType> escolha = alerta.showAndWait();

	    if (escolha.isPresent() && escolha.get() == ButtonType.OK) {
	        Integer idPagamento = telaRelatorioPagamento.idTabela();
	        Pagamento pagamento = new Pagamento();
	        pagamento.setId(idPagamento);

	        DetalhesPagamento detalhe = new DetalhesPagamento(null, tipo, valor, data, null, pagamento);
	        

	        DetalhesPagamentoDAO detalhesDAO = new DetalhesPagamentoDAO(conexaoLocal);
	        boolean sucesso = detalhesDAO.inserir(detalhe);

	        if (sucesso) {
	            PagamentoDAO pagamentoDAO = new PagamentoDAO(conexaoLocal);
	            boolean atualizado = pagamentoDAO.atualizarPagamentoParcelado(idPagamento, valor);

	            if (atualizado) {
	                Alert dlg = new Alert(AlertType.INFORMATION);
	                dlg.setContentText("Recebimento salvo com sucesso!");
	                dlg.showAndWait();
	                
	            }
	        } 

	        
	        Stage stage = (Stage) btnConfirmar.getScene().getWindow();
	        stage.close();
	    }
	}

	public void carregaComboBoxTipo() {
		cmbTipo.getItems().clear();
		cmbTipo.getItems().addAll("DINHEIRO", "BOLETO", "CARTAO DE CREDITO", "CARTAO DE DEBITO", "CHEQUE",
				"TRANSFERENCIA BANCARIA", "PIX", "CARTEIRA");
	}

	public Float filtroValor(Integer id) {
		Float valor = null;

		String sql = "SELECT * FROM pagamento WHERE id = '" + id + "' ";
		try {

			PreparedStatement cmd = conexaoLocal.getConexao().prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			if (rs.next()) {
				valor = rs.getFloat("valor_restante");
			}

			

		} catch (Exception e) {
			// TODO: handle exception
		}
		System.out.println("valor recebido do banco de dados : " + valor);
		return valor;
	}

}
