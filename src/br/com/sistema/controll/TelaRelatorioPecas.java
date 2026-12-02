package br.com.sistema.controll;

import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Optional;

import br.com.sistema.conexao.ConexaoLocal;
import br.com.sistema.model.Relatorio;
import br.com.sistema.model.RelatorioPecas;
import br.com.sistema.model.dao.DespesaDAO;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.DatePicker;
import net.sf.jasperreports.engine.JRException;

public class TelaRelatorioPecas {

	@FXML
	private Button btnCancelar;

	@FXML
	private Button btnConfirmar;

	@FXML
	private DatePicker txtDataFinal;

	@FXML
	private DatePicker txtDataInicial;

	private ConexaoLocal conexaoLocal = Principal.getConexaoLocal();
	private DecimalFormat decimal = new DecimalFormat("###,###,###,##0.00");
	private DespesaDAO despesaDAO = null;

	public void initialize() {

		txtDataInicial.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				if (event.getCode() == KeyCode.ENTER) {
					txtDataFinal.requestFocus();
					return;
				}

			}
		});

		txtDataFinal.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				if (event.getCode() == KeyCode.ENTER) {
					confirmar();
					return;
				}

			}
		});

		btnConfirmar.setOnAction(e -> {
			confirmar();
		});

		btnCancelar.setOnAction(e -> {
			cancelar();
		});

	}

	private void confirmar() {
		ArrayList<RelatorioPecas> lista = new ArrayList<>();
		SimpleDateFormat formatarData = new SimpleDateFormat("dd/MM/yyyy");
		Date dataInicial = null, dataFinal = null;
		String descricao, qtde, valorUnitario, valorTotal, ordemServico, valorTotalPecas;
		String dataInicialFormatada, dataFinalFormatada;

		if (txtDataInicial.getValue() == null) {
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Selecione a Data Inicial !");
			dlg.showAndWait();
			txtDataInicial.requestFocus();
			return;
		} else {
			dataInicial = java.sql.Date.valueOf(txtDataInicial.getValue());
		}

		if (txtDataFinal.getValue() == null) {
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Selecione a Data Final !");
			dlg.showAndWait();
			txtDataFinal.requestFocus();
			return;
		} else {
			dataFinal = java.sql.Date.valueOf(txtDataFinal.getValue());
		}

		if (txtDataFinal.getValue() != null && txtDataInicial.getValue() != null) {
			dataFinalFormatada = formatarData.format(dataFinal);
			dataInicialFormatada = formatarData.format(dataInicial);
			this.despesaDAO = new DespesaDAO(conexaoLocal);
			valorTotalPecas = decimal.format(despesaDAO.getTotalPecas(dataInicial, dataFinal));
			for (RelatorioPecas r : despesaDAO.listaTodos(dataInicial, dataFinal)) {
				descricao = r.getDescricao();
				qtde = r.getQtde();
				valorUnitario = r.getValorUnitario();
				valorTotal = r.getValorTotal();
				ordemServico = r.getOrdemServico();

				RelatorioPecas relatorio = new RelatorioPecas(descricao, qtde, valorUnitario, valorTotal, ordemServico,
						valorTotalPecas, dataInicialFormatada, dataFinalFormatada);
				lista.add(relatorio);
			}
			
			if(lista.isEmpty()) {
				RelatorioPecas relatorio = new RelatorioPecas("-----", "-----", "-----", "-----", "-----",
						valorTotalPecas, dataInicialFormatada, dataFinalFormatada);
				lista.add(relatorio);
			}


			Relatorio relatorioImprimir = new Relatorio();
			try {
				relatorioImprimir.gerarRelatorio(lista, "RelatorioPecas");
			} catch (JRException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

			
		}
	}

	private void cancelar() {
		Alert alerta = new Alert(AlertType.CONFIRMATION);
		alerta.setTitle("Confirmação de Cancelamento!");
		alerta.setHeaderText("Voc� quer mesmo Cancelar ? ");
		alerta.setContentText("Todos os dados preenchidos serão perdidos \nVoc� tem certeza?");
		Optional<ButtonType> escolha = alerta.showAndWait();
		if (escolha.get() == ButtonType.OK) {
			Stage stage = (Stage) btnCancelar.getScene().getWindow();
			stage.close();
		} else {

		}
	}

}
