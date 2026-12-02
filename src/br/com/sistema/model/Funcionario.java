package br.com.sistema.model;

import java.math.BigDecimal;

public class Funcionario {

	private Integer id;
	private String nome;
	private String profissao;
	private BigDecimal salarioBase;
	private String comissao;
	private String ativo;

	public Funcionario() {
		this(null, null, null, null);
	}

	public Funcionario(Integer id, String nome, String profissao, String ativo) {
		super();
		this.id = id;
		this.nome = nome;
		this.profissao = profissao;
		this.ativo = ativo;
	}

	public Funcionario(Integer id, String nome, String profissao, BigDecimal salarioBase, String comissao,
			String ativo) {
		super();
		this.id = id;
		this.nome = nome;
		this.profissao = profissao;
		this.salarioBase = salarioBase;
		this.comissao = comissao;
		this.ativo = ativo;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getProfissao() {
		return profissao;
	}

	public void setProfissao(String profissao) {
		this.profissao = profissao;
	}

	@Override
	public String toString() {
		return nome;
	}

	public String getAtivo() {
		return ativo;
	}

	public void setAtivo(String ativo) {
		this.ativo = ativo;
	}

	public String getComissao() {
		return comissao;
	}

	public void setComissao(String comissao) {
		this.comissao = comissao;
	}

	public BigDecimal getSalarioBase() {
		return salarioBase;
	}

	public void setSalarioBase(BigDecimal salarioBase) {
		this.salarioBase = salarioBase;
	}

}
