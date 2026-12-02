package br.com.sistema.model;

import java.math.BigDecimal;

public class Servico {

	private Integer id;
	private String servico;
	private String descricao;
	private String funcionario;
	private BigDecimal valor;
	private Orcamento orcamento;
	private OrdemServico os;

	public Servico() {
		this(null, null, null, null, null, null);
	}

	public Servico(Integer id, String servico, String descricao, BigDecimal valor, Orcamento orcamento,
			OrdemServico os) {
		super();
		this.id = id;
		this.servico = servico;
		this.descricao = descricao;
		this.valor = valor;
		this.orcamento = orcamento;
		this.os = os;
	}

	public Servico(Integer id, String servico, String descricao, String funcionario, BigDecimal valor,
			Orcamento orcamento, OrdemServico os) {
		super();
		this.id = id;
		this.servico = servico;
		this.descricao = descricao;
		this.funcionario = funcionario;
		this.valor = valor;
		this.orcamento = orcamento;
		this.os = os;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getServico() {
		return servico;
	}

	public void setServico(String servico) {
		this.servico = servico;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public BigDecimal getValor() {
		return valor;
	}

	public void setValor(BigDecimal valor) {
		this.valor = valor;
	}

	public Orcamento getOrcamento() {
		return orcamento;
	}

	public void setOrcamento(Orcamento orcamento) {
		this.orcamento = orcamento;
	}

	public OrdemServico getOs() {
		return os;
	}

	public void setOs(OrdemServico os) {
		this.os = os;
	}

	public String getFuncionario() {
		return funcionario;
	}

	public void setFuncionario(String funcionario) {
		this.funcionario = funcionario;
	}

}
