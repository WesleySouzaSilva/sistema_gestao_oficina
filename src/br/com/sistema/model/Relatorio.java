package br.com.sistema.model;

import java.io.InputStream;
import java.util.HashMap;
import java.util.List;

import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.util.JRLoader;
import net.sf.jasperreports.view.JasperViewer;

public class Relatorio {

	public void gerarRelatorioOrcamento(List<RelatorioOrcamento> lista, List<RelatorioOrcamento> listaPecas,
			List<RelatorioOrcamento> listaServico) throws JRException {

		//
		HashMap<String, Object> parametro = new HashMap<String, Object>();
		parametro.put("listaPecas", listaPecas);
		parametro.put("listaServico", listaServico);

		InputStream jasperStream = this.getClass().getResourceAsStream("/br/com/sistema/relatorios/Orcamento.jrxml");

		JasperReport report = JasperCompileManager.compileReport(jasperStream);

		JasperPrint print = JasperFillManager.fillReport(report, parametro, new JRBeanCollectionDataSource(lista));

		JasperViewer.viewReport(print, false);

	}

	public void gerarRelatorioOs(List<RelatorioOs> lista, List<RelatorioOs> listaPecas, List<RelatorioOs> listaServico)
			throws JRException {

		//Thread.currentThread().setContextClassLoader(JRLoader.class.getClassLoader());
		//
		HashMap<String, Object> parametro = new HashMap<String, Object>();
		parametro.put("listaPecas", listaPecas);
		parametro.put("listaServico", listaServico);

		InputStream jasperStream = this.getClass().getResourceAsStream("/br/com/sistema/relatorios/OrdemServico.jrxml");

		JasperReport report = JasperCompileManager.compileReport(jasperStream);

		JasperPrint print = JasperFillManager.fillReport(report, parametro, new JRBeanCollectionDataSource(lista));

		JasperViewer.viewReport(print, false);

	}

	public void gerarRelatorioPagamento(List<RelatorioPagamento> lista) throws JRException {

		InputStream jasperStream = this.getClass()
				.getResourceAsStream("/br/com/sistema/relatorios/RelatorioPagamento.jrxml");

		JasperReport report = JasperCompileManager.compileReport(jasperStream);

		JasperPrint print = JasperFillManager.fillReport(report, null, new JRBeanCollectionDataSource(lista));

		JasperViewer.viewReport(print, false);

	}

	public void gerarRelatorioFechamentoServico(List<RelatorioServico> lista) throws JRException {

		InputStream jasperStream = this.getClass()
				.getResourceAsStream("/br/com/sistema/relatorios/RelatorioServico.jrxml");

		JasperReport report = JasperCompileManager.compileReport(jasperStream);

		JasperPrint print = JasperFillManager.fillReport(report, null, new JRBeanCollectionDataSource(lista));

		JasperViewer.viewReport(print, false);

	}

	public void gerarRelatorioComissoes(List<Comissoes> lista) throws JRException {

		InputStream jasperStream = this.getClass()
				.getResourceAsStream("/br/com/sistema/relatorios/RelatorioComissoes.jrxml");

		JasperReport report = JasperCompileManager.compileReport(jasperStream);

		JasperPrint print = JasperFillManager.fillReport(report, null, new JRBeanCollectionDataSource(lista));

		JasperViewer.viewReport(print, false);

	}

	public void gerarRelatorioPagamentoDespesa(List<Despesa> lista) throws JRException {

		InputStream jasperStream = this.getClass()
				.getResourceAsStream("/br/com/sistema/relatorios/RelatorioPagamentoDespesa.jrxml");

		JasperReport report = JasperCompileManager.compileReport(jasperStream);

		JasperPrint print = JasperFillManager.fillReport(report, null, new JRBeanCollectionDataSource(lista));

		JasperViewer.viewReport(print, false);

	}

	public void gerarRelatorio(List<?> lista, String relatorio) throws JRException {

		InputStream jasperStream = this.getClass()
				.getResourceAsStream("/br/com/sistema/relatorios/" + relatorio + ".jrxml");

		JasperReport report = JasperCompileManager.compileReport(jasperStream);

		JasperPrint print = JasperFillManager.fillReport(report, null, new JRBeanCollectionDataSource(lista));

		JasperViewer.viewReport(print, false);

	}
}
