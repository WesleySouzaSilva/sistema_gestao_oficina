package br.com.sistema.model;

public class RelatorioServico {
	String funcionario, servico, valor_servico, numero_os, data_entrada, data_prometida, valor_total, data_inicio,
			data_final;

	String nomeVeiculo, placaVeiculo;

	public RelatorioServico() {

	}

	public RelatorioServico(String funcionario, String servico, String valor, String numero_os, String data_entrada,
			String data_prometida) {
		this.funcionario = funcionario;
		this.servico = servico;
		this.valor_servico = valor;
		this.numero_os = numero_os;
		this.data_entrada = data_entrada;
		this.data_prometida = data_prometida;
	}

	public RelatorioServico(String funcionario, String servico, String valor, String numero_os, String data_entrada,
			String data_prometida, String nomeVeiculo, String placa, String valor_total, String data_inicio, String data_final) {
		this.funcionario = funcionario;
		this.servico = servico;
		this.valor_servico = valor;
		this.numero_os = numero_os;
		this.data_entrada = data_entrada;
		this.data_prometida = data_prometida;
		this.nomeVeiculo = nomeVeiculo;
		this.placaVeiculo = placa;
		this.valor_total = valor_total;
		this.data_inicio = data_inicio;
		this.data_final = data_final;
	}

	public String getFuncionario() {
		return funcionario;
	}

	public void setFuncionario(String funcionario) {
		this.funcionario = funcionario;
	}

	public String getServico() {
		return servico;
	}

	public void setServico(String servico) {
		this.servico = servico;
	}

	public String getValor_servico() {
		return valor_servico;
	}

	public void setValor_servico(String valor_servico) {
		this.valor_servico = valor_servico;
	}

	public String getNumero_os() {
		return numero_os;
	}

	public void setNumero_os(String numero_os) {
		this.numero_os = numero_os;
	}

	public String getData_entrada() {
		return data_entrada;
	}

	public void setData_entrada(String data_entrada) {
		this.data_entrada = data_entrada;
	}

	public String getData_prometida() {
		return data_prometida;
	}

	public void setData_prometida(String data_prometida) {
		this.data_prometida = data_prometida;
	}

	public String getValor_total() {
		return valor_total;
	}

	public void setValor_total(String valor_total) {
		this.valor_total = valor_total;
	}

	public String getData_inicio() {
		return data_inicio;
	}

	public void setData_inicio(String data_inicio) {
		this.data_inicio = data_inicio;
	}

	public String getData_final() {
		return data_final;
	}

	public void setData_final(String data_final) {
		this.data_final = data_final;
	}

	public String getNomeVeiculo() {
		return nomeVeiculo;
	}

	public void setNomeVeiculo(String nomeVeiculo) {
		this.nomeVeiculo = nomeVeiculo;
	}

	public String getPlacaVeiculo() {
		return placaVeiculo;
	}

	public void setPlacaVeiculo(String placaVeiculo) {
		this.placaVeiculo = placaVeiculo;
	}

}
