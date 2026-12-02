package br.com.sistema.controll;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Optional;

import br.com.sistema.conexao.ConexaoLocal;
import br.com.sistema.model.Relatorio;
import br.com.sistema.model.RelatorioDre;
import br.com.sistema.model.dao.DespesaDAO;
import br.com.sistema.model.dao.PagamentoDAO;
import br.com.sistema.model.dao.RelatorioServicoDAO;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.DatePicker;
import javafx.stage.Stage;
import net.sf.jasperreports.engine.JRException;

public class TelaRelatorioDre {

	@FXML
	private DatePicker txtDataInicial;

	@FXML
	private DatePicker txtDataFinal;

	@FXML
	private Button btnCancelar;

	@FXML
	private Button btnConfirmar;

	private ConexaoLocal conexaoLocal = Principal.getConexaoLocal();
	private DecimalFormat decimal = new DecimalFormat("###,###,###,##0.00");
	private RelatorioServicoDAO relatorioServicoDAO;
	private DespesaDAO despesaDAO;
	private PagamentoDAO pagamentoDAO;

	public void initialize() {

		btnCancelar.setOnAction(e -> {
			cancelar();
		});

		btnConfirmar.setOnAction(e -> {
			try {
				confirmar();
			} catch (JRException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		});

	}

	public void confirmar() throws JRException {
		String dataInicialFormatada = null, dataFinalFormatada = null, faturamento = null, receitaTotal = null,
				despesaFuncionario = null, despesaTotal = null, compraPecas = null, contasReceberPago = null, contasReceberPendente = null, mediaDespesa = null,
				mediaCompraPecas = null, receitaVendaPecas = null, receitaMaoDeObra = null, despesaOficina = null, despesaDiversas = null;

		BigDecimal valorVendasLiquidasTotal = null, valorDespesasTotal = null;

		Date dataInicial = null;
		Date dataFinal = null;
		SimpleDateFormat formata = new SimpleDateFormat("dd/MM/yyyy");
		ArrayList<RelatorioDre> lista = new ArrayList<RelatorioDre>();

		if (txtDataInicial.getValue() == null) {
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Selecione a Data Inicial !");
			dlg.showAndWait();
			txtDataInicial.requestFocus();
			return;
		} else {
			dataInicial = java.sql.Date.valueOf(txtDataInicial.getValue());
			dataInicialFormatada = formata.format(dataInicial);
		}

		if (txtDataFinal.getValue() == null) {
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Selecione a Data Final !");
			dlg.showAndWait();
			txtDataFinal.requestFocus();
			return;
		} else {
			dataFinal = java.sql.Date.valueOf(txtDataFinal.getValue());
			dataFinalFormatada = formata.format(dataFinal);
		}

//		this.pagamentoDAO = Principal.getPagamentoDAO();
//		receitaTotal = decimal.format(pagamentoDAO.getValorTotal(dataInicial, dataFinal));
//		contasReceberPago = decimal.format(pagamentoDAO.getValorTotalSituacao(dataInicial, dataFinal, "PAGO"));
//		valorVendasLiquidasTotal = pagamentoDAO.getValorTotalSituacao(dataInicial, dataFinal, "PAGO");
//		contasReceberPendente = decimal.format(pagamentoDAO.getValorTotalSituacao(dataInicial, dataFinal, "PENDENTE"));
//		

		this.despesaDAO = new DespesaDAO(conexaoLocal);
		valorDespesasTotal = despesaDAO.getTotalDespesa(dataInicial, dataFinal);
		BigDecimal despesaComissoes = despesaDAO.getTotalDespesaComissoes(dataInicial, dataFinal);
		despesaFuncionario = decimal.format(despesaDAO.getTotalDespesaTipo(dataInicial, dataFinal, "DESPESA FUNCIONARIO"));
		despesaTotal = decimal.format(valorDespesasTotal.add(despesaComissoes));
		BigDecimal bigMediaDespesa = despesaDAO.getCountMediaDespesas(dataInicial, dataFinal);
		mediaDespesa = decimal.format(valorDespesasTotal.divide(bigMediaDespesa, 2, RoundingMode.HALF_UP));
		compraPecas = decimal.format(despesaDAO.getTotalDespesaTipo(dataInicial, dataFinal, "DESPESA COMPRA PECAS"));
		despesaOficina = decimal.format(despesaDAO.getTotalDespesaTipo(dataInicial, dataFinal, "DESPESA OFICINA"));
		despesaDiversas = decimal.format(despesaDAO.getTotalDespesaTipo(dataInicial, dataFinal, "DESPESA DIVERSAS"));
		

		this.relatorioServicoDAO = new RelatorioServicoDAO(conexaoLocal);
		receitaMaoDeObra = decimal.format(relatorioServicoDAO.getValorTotalServico(dataInicial, dataFinal));
		receitaVendaPecas = decimal.format(relatorioServicoDAO.getValorTotalVendaPecas(dataInicial, dataFinal));
		

		faturamento = decimal.format(valorVendasLiquidasTotal.subtract(valorDespesasTotal));

		RelatorioDre re = new RelatorioDre(dataInicialFormatada, dataFinalFormatada, faturamento, receitaTotal,
				receitaVendaPecas, receitaMaoDeObra, despesaFuncionario, despesaTotal, compraPecas, null,
				null, contasReceberPago, contasReceberPendente, mediaDespesa, mediaCompraPecas, despesaOficina, despesaDiversas);

		lista.add(re);

		Relatorio relatorioImprimir = new Relatorio();
		relatorioImprimir.gerarRelatorio(lista,"RelatorioDRE");

	}

	public void cancelar() {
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

	public void voltarTela() {
		Stage stage = (Stage) btnCancelar.getScene().getWindow();
		stage.close();
	}

}
