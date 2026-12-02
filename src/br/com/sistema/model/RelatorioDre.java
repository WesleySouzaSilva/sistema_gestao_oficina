package br.com.sistema.model;

public class RelatorioDre {

	private String dataInicial, dataFinal, faturamento, receitaTotal, receitaVendaPecas, receitaMaoDeObra,
			despesaFuncionario, despesaTotal, compraPecas, contasPagarPago, contasPagarPendente, contasReceberPago,
			contasReceberPendente, mediaDespesa, mediaCompraPecas, despesaOficina, despesaDiversas;

	public RelatorioDre() {

	}

	public RelatorioDre(String dataInicial, String dataFinal, String faturamento, String receitaTotal,
			String receitaVendaPecas, String receitaMaoDeObra, String despesaFuncionario, String despesaTotal,
			String compraPecas, String contasPagarPago, String contasPagarPendente, String contasReceberPago,
			String contasReceberPendente, String mediaDespesa, String mediaCompraPecas, String despesaOficina,
			String despesaDiversas) {
		super();
		this.dataInicial = dataInicial;
		this.dataFinal = dataFinal;
		this.faturamento = faturamento;
		this.receitaTotal = receitaTotal;
		this.receitaVendaPecas = receitaVendaPecas;
		this.receitaMaoDeObra = receitaMaoDeObra;
		this.despesaFuncionario = despesaFuncionario;
		this.despesaTotal = despesaTotal;
		this.compraPecas = compraPecas;
		this.contasPagarPago = contasPagarPago;
		this.contasPagarPendente = contasPagarPendente;
		this.contasReceberPago = contasReceberPago;
		this.contasReceberPendente = contasReceberPendente;
		this.mediaDespesa = mediaDespesa;
		this.mediaCompraPecas = mediaCompraPecas;
		this.despesaOficina = despesaOficina;
		this.despesaDiversas = despesaDiversas;
	}

	public String getDataInicial() {
		return dataInicial;
	}

	public void setDataInicial(String dataInicial) {
		this.dataInicial = dataInicial;
	}

	public String getDataFinal() {
		return dataFinal;
	}

	public void setDataFinal(String dataFinal) {
		this.dataFinal = dataFinal;
	}

	public String getFaturamento() {
		return faturamento;
	}

	public void setFaturamento(String faturamento) {
		this.faturamento = faturamento;
	}

	public String getReceitaTotal() {
		return receitaTotal;
	}

	public void setReceitaTotal(String receitaTotal) {
		this.receitaTotal = receitaTotal;
	}

	public String getReceitaVendaPecas() {
		return receitaVendaPecas;
	}

	public void setReceitaVendaPecas(String receitaVendaPecas) {
		this.receitaVendaPecas = receitaVendaPecas;
	}

	public String getReceitaMaoDeObra() {
		return receitaMaoDeObra;
	}

	public void setReceitaMaoDeObra(String receitaMaoDeObra) {
		this.receitaMaoDeObra = receitaMaoDeObra;
	}

	public String getDespesaFuncionario() {
		return despesaFuncionario;
	}

	public void setDespesaFuncionario(String despesaFuncionario) {
		this.despesaFuncionario = despesaFuncionario;
	}

	public String getDespesaTotal() {
		return despesaTotal;
	}

	public void setDespesaTotal(String despesaTotal) {
		this.despesaTotal = despesaTotal;
	}

	public String getCompraPecas() {
		return compraPecas;
	}

	public void setCompraPecas(String compraPecas) {
		this.compraPecas = compraPecas;
	}

	public String getContasPagarPago() {
		return contasPagarPago;
	}

	public void setContasPagarPago(String contasPagarPago) {
		this.contasPagarPago = contasPagarPago;
	}

	public String getContasPagarPendente() {
		return contasPagarPendente;
	}

	public void setContasPagarPendente(String contasPagarPendente) {
		this.contasPagarPendente = contasPagarPendente;
	}

	public String getContasReceberPago() {
		return contasReceberPago;
	}

	public void setContasReceberPago(String contasReceberPago) {
		this.contasReceberPago = contasReceberPago;
	}

	public String getContasReceberPendente() {
		return contasReceberPendente;
	}

	public void setContasReceberPendente(String contasReceberPendente) {
		this.contasReceberPendente = contasReceberPendente;
	}

	public String getMediaDespesa() {
		return mediaDespesa;
	}

	public void setMediaDespesa(String mediaDespesa) {
		this.mediaDespesa = mediaDespesa;
	}

	public String getMediaCompraPecas() {
		return mediaCompraPecas;
	}

	public void setMediaCompraPecas(String mediaCompraPecas) {
		this.mediaCompraPecas = mediaCompraPecas;
	}

	public String getDespesaDiversas() {
		return despesaDiversas;
	}

	public void setDespesaDiversas(String despesaDiversas) {
		this.despesaDiversas = despesaDiversas;
	}

	public String getDespesaOficina() {
		return despesaOficina;
	}

	public void setDespesaOficina(String despesaOficina) {
		this.despesaOficina = despesaOficina;
	}
}
