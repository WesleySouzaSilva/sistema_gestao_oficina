package br.com.sistema.model;

import java.math.BigDecimal;
import java.util.Date;

public class Pagamento {

	private Integer id;
	private String tipo;
	private String tipoEntrada;
	private String observacoes;
	private BigDecimal valorPago;
	private BigDecimal valorPendente;
	private BigDecimal valorTotal;
	private OrdemServico os;
	private Date dataInicial;
	private Date dataFinal;
	private String situacao;

	public Pagamento() {

	}

	public Pagamento(Integer id, String tipo, String tipoEntrada, String observacoes, BigDecimal valorPago,
			BigDecimal valorPendente, BigDecimal valorTotal, OrdemServico os, Date dataInicial, Date dataFinal,
			String situacao) {
		super();
		this.id = id;
		this.tipo = tipo;
		this.tipoEntrada = tipoEntrada;
		this.observacoes = observacoes;
		this.valorPago = valorPago;
		this.valorPendente = valorPendente;
		this.valorTotal = valorTotal;
		this.os = os;
		this.dataInicial = dataInicial;
		this.dataFinal = dataFinal;
		this.situacao = situacao;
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

	public OrdemServico getOs() {
		return os;
	}

	public void setOs(OrdemServico os) {
		this.os = os;
	}

	public Date getDataInicial() {
		return dataInicial;
	}

	public void setDataInicial(Date dataInicial) {
		this.dataInicial = dataInicial;
	}

	public Date getDataFinal() {
		return dataFinal;
	}

	public void setDataFinal(Date dataFinal) {
		this.dataFinal = dataFinal;
	}

	public String getSituacao() {
		return situacao;
	}

	public void setSituacao(String situacao) {
		this.situacao = situacao;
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

	public String getTipoEntrada() {
		return tipoEntrada;
	}

	public void setTipoEntrada(String tipoEntrada) {
		this.tipoEntrada = tipoEntrada;
	}
}
