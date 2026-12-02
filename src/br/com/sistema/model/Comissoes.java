package br.com.sistema.model;

import java.math.BigDecimal;
import java.util.Date;

public class Comissoes {

	private Integer id;
	private Integer porcentagem;
	private String nomeFuncionario, valorServicoFormatado, valorPagamento;
	private String lblValorServicos, valorComissoes, valorTotalPagamento, salarioFormatado;
	private BigDecimal valorServico;
	private BigDecimal salario;
	private BigDecimal valorTotal;
	private Date dataPagamento;
	private String dataInicio, dataFinal;

	public Comissoes() {

	}

	public Comissoes(Integer id, String nomeFuncionario, String valorServicoFormatado, String salarioFormatado,
			Integer porcentagem, String valorPagamento) {
		super();
		this.id = id;
		this.nomeFuncionario = nomeFuncionario;
		this.valorServicoFormatado = valorServicoFormatado;
		this.salarioFormatado = salarioFormatado;
		this.valorPagamento = valorPagamento;
		this.porcentagem = porcentagem;
	}

	public Comissoes(Integer id, String nomeFuncionario, String valorServicoFormatado, String salarioFormatado,
			Integer porcentagem, String valorPagamento, String dataInicio, String dataFinal) {
		super();
		this.id = id;
		this.nomeFuncionario = nomeFuncionario;
		this.valorServicoFormatado = valorServicoFormatado;
		this.salarioFormatado = salarioFormatado;
		this.valorPagamento = valorPagamento;
		this.porcentagem = porcentagem;
		this.dataInicio = dataInicio;
		this.dataFinal = dataFinal;
	}

	public Comissoes(Integer id, String nomeFuncionario, Date dataPagamento, BigDecimal valorServico,
			BigDecimal salario, BigDecimal valorTotal, Integer porcentagem) {
		super();
		this.id = id;
		this.nomeFuncionario = nomeFuncionario;
		this.valorServico = valorServico;
		this.salario = salario;
		this.valorTotal = valorTotal;
		this.dataPagamento = dataPagamento;
		this.porcentagem = porcentagem;
	}

	public Comissoes(String lblValorServicos) {
		super();
		this.lblValorServicos = lblValorServicos;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getNomeFuncionario() {
		return nomeFuncionario;
	}

	public void setNomeFuncionario(String nomeFuncionario) {
		this.nomeFuncionario = nomeFuncionario;
	}

	public String getValorPagamento() {
		return valorPagamento;
	}

	public void setValorPagamento(String valorPagamento) {
		this.valorPagamento = valorPagamento;
	}

	public String getValorComissoes() {
		return valorComissoes;
	}

	public void setValorComissoes(String valorComissoes) {
		this.valorComissoes = valorComissoes;
	}

	public Integer getPorcentagem() {
		return porcentagem;
	}

	public void setPorcentagem(Integer porcentagem) {
		this.porcentagem = porcentagem;
	}

	public String getValorServicoFormatado() {
		return valorServicoFormatado;
	}

	public void setValorServicoFormatado(String valorServicoFormatado) {
		this.valorServicoFormatado = valorServicoFormatado;
	}

	public String getLblValorServicos() {
		return lblValorServicos;
	}

	public void setLblValorServicos(String lblValorServicos) {
		this.lblValorServicos = lblValorServicos;
	}

	public String getValorTotalPagamento() {
		return valorTotalPagamento;
	}

	public void setValorTotalPagamento(String valorTotalPagamento) {
		this.valorTotalPagamento = valorTotalPagamento;
	}

	public BigDecimal getValorServico() {
		return valorServico;
	}

	public void setValorServico(BigDecimal valorServico) {
		this.valorServico = valorServico;
	}

	public BigDecimal getSalario() {
		return salario;
	}

	public void setSalario(BigDecimal salario) {
		this.salario = salario;
	}

	public BigDecimal getValorTotal() {
		return valorTotal;
	}

	public void setValorTotal(BigDecimal valorTotal) {
		this.valorTotal = valorTotal;
	}

	public String getSalarioFormatado() {
		return salarioFormatado;
	}

	public void setSalarioFormatado(String salarioFormatado) {
		this.salarioFormatado = salarioFormatado;
	}

	public Date getDataPagamento() {
		return dataPagamento;
	}

	public void setDataPagamento(Date dataPagamento) {
		this.dataPagamento = dataPagamento;
	}

	public String getDataFinal() {
		return dataFinal;
	}

	public void setDataFinal(String dataFinal) {
		this.dataFinal = dataFinal;
	}

	public String getDataInicio() {
		return dataInicio;
	}

	public void setDataInicio(String dataInicio) {
		this.dataInicio = dataInicio;
	}

}
