package br.com.sistema.model;

import java.math.BigDecimal;

public class Pecas {

	private Integer id;
	private String produto;
	private Integer quantidade;
	private BigDecimal valorUnitario;
	private BigDecimal valorTotal;
	private OrdemServico ordemServico;
	private Orcamento orcamento;

	public Pecas() {
		this(null, null, null, null, null, null, null);
	}

	public Pecas(Integer id, String produto, Integer quantidade, BigDecimal valorUnitario, BigDecimal valorTotal,
			OrdemServico ordemServico, Orcamento orcamento) {
		super();
		this.id = id;
		this.produto = produto;
		this.quantidade = quantidade;
		this.valorUnitario = valorUnitario;
		this.valorTotal = valorTotal;
		this.ordemServico = ordemServico;
		this.orcamento = orcamento;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getProduto() {
		return produto;
	}

	public void setProduto(String produto) {
		this.produto = produto;
	}

	public Integer getQuantidade() {
		return quantidade;
	}

	public void setQuantidade(Integer quantidade) {
		this.quantidade = quantidade;
	}

	public BigDecimal getValorUnitario() {
		return valorUnitario;
	}

	public void setValorUnitario(BigDecimal valorUnitario) {
		this.valorUnitario = valorUnitario;
	}

	public BigDecimal getValorTotal() {
		return valorTotal;
	}

	public void setValorTotal(BigDecimal valorTotal) {
		this.valorTotal = valorTotal;
	}

	public OrdemServico getOrdemServico() {
		return ordemServico;
	}

	public void setOrdemServico(OrdemServico ordemServico) {
		this.ordemServico = ordemServico;
	}

	public Orcamento getOrcamento() {
		return orcamento;
	}

	public void setOrcamento(Orcamento orcamento) {
		this.orcamento = orcamento;
	}

}
