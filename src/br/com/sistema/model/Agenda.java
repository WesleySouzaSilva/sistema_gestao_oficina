package br.com.sistema.model;

import java.util.Date;

public class Agenda {

	private Integer id;
	private String nomeCLiente;
	private String telefone;
	private String veiculo;
	private String placa;
	private String servico;
	private String periodo;
	private String funcionario;
	private Date dataAgendada;
	private String data;

	public Agenda() {
		this(null, null, null, null, null, null, null, null, null, null);
	}

	public Agenda(Integer id, String nomeCLiente, String telefone, String veiculo, String placa, String servico,
			String periodo, String funcionario, Date dataAgendada, String data) {
		super();
		this.id = id;
		this.nomeCLiente = nomeCLiente;
		this.telefone = telefone;
		this.veiculo = veiculo;
		this.placa = placa;
		this.servico = servico;
		this.periodo = periodo;
		this.funcionario = funcionario;
		this.dataAgendada = dataAgendada;
		this.data = data;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getNomeCLiente() {
		return nomeCLiente;
	}

	public void setNomeCLiente(String nomeCLiente) {
		this.nomeCLiente = nomeCLiente;
	}

	public String getTelefone() {
		return telefone;
	}

	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}

	public String getVeiculo() {
		return veiculo;
	}

	public void setVeiculo(String veiculo) {
		this.veiculo = veiculo;
	}

	public String getPlaca() {
		return placa;
	}

	public void setPlaca(String placa) {
		this.placa = placa;
	}

	public String getServico() {
		return servico;
	}

	public void setServico(String servico) {
		this.servico = servico;
	}

	public Date getDataAgendada() {
		return dataAgendada;
	}

	public void setDataAgendada(Date dataAgendada) {
		this.dataAgendada = dataAgendada;
	}

	public String getData() {
		return data;
	}

	public void setData(String data) {
		this.data = data;
	}

	public String getPeriodo() {
		return periodo;
	}

	public void setPeriodo(String periodo) {
		this.periodo = periodo;
	}

	public String getFuncionario() {
		return funcionario;
	}

	public void setFuncionario(String funcionario) {
		this.funcionario = funcionario;
	}
}
