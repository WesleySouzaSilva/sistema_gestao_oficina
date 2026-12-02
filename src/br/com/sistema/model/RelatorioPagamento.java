package br.com.sistema.model;

import java.math.BigDecimal;

public class RelatorioPagamento {

	private Integer id;
	private String tipo;
	private String observacoes;
	private BigDecimal valorPago;
	private BigDecimal valorPendente;
	private BigDecimal valorTotal;
	private String dataOs;
	private String dataPagamento;
	private Integer os;
	private String situacao;
	private String valorTotalFormatado;
	private String valorPendenteFormatado;
	private String valorPagoFormatado;
	private String nomeCliente;

	public RelatorioPagamento() {

	}

	public RelatorioPagamento(Integer id, String tipo, String observacoes, BigDecimal valorPago,
			BigDecimal valorPendente, BigDecimal valorTotal, String dataOs, String dataPagamento, Integer os,
			String situacao, String valorTotalFormatado, String valorPendenteFormatado, String valorPagoFormatado,
			String nomeCliente) {
		super();
		this.id = id;
		this.tipo = tipo;
		this.observacoes = observacoes;
		this.valorPago = valorPago;
		this.valorPendente = valorPendente;
		this.valorTotal = valorTotal;
		this.dataOs = dataOs;
		this.dataPagamento = dataPagamento;
		this.os = os;
		this.situacao = situacao;
		this.valorTotalFormatado = valorTotalFormatado;
		this.valorPendenteFormatado = valorPendenteFormatado;
		this.valorPagoFormatado = valorPagoFormatado;
		this.nomeCliente = nomeCliente;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public String getObservacoes() {
		return observacoes;
	}

	public void setObservacoes(String observacoes) {
		this.observacoes = observacoes;
	}

	public BigDecimal getValorPago() {
		return valorPago;
	}

	public void setValorPago(BigDecimal valorPago) {
		this.valorPago = valorPago;
	}

	public BigDecimal getValorPendente() {
		return valorPendente;
	}

	public void setValorPendente(BigDecimal valorPendente) {
		this.valorPendente = valorPendente;
	}

	public BigDecimal getValorTotal() {
		return valorTotal;
	}

	public void setValorTotal(BigDecimal valorTotal) {
		this.valorTotal = valorTotal;
	}

	public String getDataOs() {
		return dataOs;
	}

	public void setDataOs(String dataOs) {
		this.dataOs = dataOs;
	}

	public String getDataPagamento() {
		return dataPagamento;
	}

	public void setDataPagamento(String dataPagamento) {
		this.dataPagamento = dataPagamento;
	}

	public Integer getOs() {
		return os;
	}

	public void setOs(Integer os) {
		this.os = os;
	}

	public String getSituacao() {
		return situacao;
	}

	public void setSituacao(String situacao) {
		this.situacao = situacao;
	}

	public String getValorTotalFormatado() {
		return valorTotalFormatado;
	}

	public void setValorTotalFormatado(String valorTotalFormatado) {
		this.valorTotalFormatado = valorTotalFormatado;
	}

	public String getValorPendenteFormatado() {
		return valorPendenteFormatado;
	}

	public void setValorPendenteFormatado(String valorPendenteFormatado) {
		this.valorPendenteFormatado = valorPendenteFormatado;
	}

	public String getValorPagoFormatado() {
		return valorPagoFormatado;
	}

	public void setValorPagoFormatado(String valorPagoFormatado) {
		this.valorPagoFormatado = valorPagoFormatado;
	}

	public String getNomeCliente() {
		return nomeCliente;
	}

	public void setNomeCliente(String nomeCliente) {
		this.nomeCliente = nomeCliente;
	}

}
