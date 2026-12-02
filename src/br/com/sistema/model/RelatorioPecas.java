package br.com.sistema.model;

public class RelatorioPecas {

	private String descricao, qtde, valorUnitario, valorTotal, ordemServico, valorTotalPecas;
	private String dataInicial, dataFinal;

	public RelatorioPecas(String descricao, String qtde, String valorUnitario, String valortotal, String ordemServico,
			String valorTotalPecas, String dataInicial, String dataFinal) {
		this.descricao = descricao;
		this.qtde = qtde;
		this.valorUnitario = valorUnitario;
		this.valorTotal = valortotal;
		this.ordemServico = ordemServico;
		this.valorTotalPecas = valorTotalPecas;
		this.dataInicial = dataInicial;
		this.dataFinal = dataFinal;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public String getQtde() {
		return qtde;
	}

	public void setQtde(String qtde) {
		this.qtde = qtde;
	}

	public String getValorUnitario() {
		return valorUnitario;
	}

	public void setValorUnitario(String valorUnitario) {
		this.valorUnitario = valorUnitario;
	}

	public String getValorTotal() {
		return valorTotal;
	}

	public void setValorTotal(String valorTotal) {
		this.valorTotal = valorTotal;
	}

	public String getOrdemServico() {
		return ordemServico;
	}

	public void setOrdemServico(String ordemServico) {
		this.ordemServico = ordemServico;
	}

	public String getValorTotalPecas() {
		return valorTotalPecas;
	}

	public void setValorTotalPecas(String valorTotalPecas) {
		this.valorTotalPecas = valorTotalPecas;
	}

	public String getDataFinal() {
		return dataFinal;
	}

	public void setDataFinal(String dataFinal) {
		this.dataFinal = dataFinal;
	}

	public String getDataInicial() {
		return dataInicial;
	}

	public void setDataInicial(String dataInicial) {
		this.dataInicial = dataInicial;
	}

}
