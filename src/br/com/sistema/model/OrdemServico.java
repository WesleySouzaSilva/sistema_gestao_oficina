package br.com.sistema.model;

import java.util.Date;

public class OrdemServico {

	private Integer id;
	private String servico, responsavel, status, orcamento_id, km, observacao;
	private Date data_entrada;
	private Date data_saida;
	private Pessoa pessoa_id;
	private Veiculo veiculo_id;

	public OrdemServico() {

	}

	public OrdemServico(Integer id, String servico, String responsavel, String status, Date data_entrada,
			Date data_saida, Pessoa pessoa_id, Veiculo veiculo_id, String orcamento_id, String km, String observacao) {
		super();
		this.id = id;
		this.servico = servico;
		this.responsavel = responsavel;
		this.status = status;
		this.data_entrada = data_entrada;
		this.data_saida = data_saida;
		this.pessoa_id = pessoa_id;
		this.veiculo_id = veiculo_id;
		this.orcamento_id = orcamento_id;
		this.km = km;
		this.observacao = observacao;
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

	public String getResponsavel() {
		return responsavel;
	}

	public void setResponsavel(String responsavel) {
		this.responsavel = responsavel;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Date getData_entrada() {
		return data_entrada;
	}

	public void setData_entrada(Date data_entrada) {
		this.data_entrada = data_entrada;
	}

	public Date getData_saida() {
		return data_saida;
	}

	public void setData_saida(Date data_saida) {
		this.data_saida = data_saida;
	}

	public Pessoa getPessoa_id() {
		return pessoa_id;
	}

	public void setPessoa_id(Pessoa pessoa_id) {
		this.pessoa_id = pessoa_id;
	}

	public Veiculo getVeiculo_id() {
		return veiculo_id;
	}

	public void setVeiculo_id(Veiculo veiculo_id) {
		this.veiculo_id = veiculo_id;
	}

	public String getOrcamento_id() {
		return orcamento_id;
	}

	public void setOrcamento_id(String orcamento_id) {
		this.orcamento_id = orcamento_id;
	}

	public String getKm() {
		return km;
	}

	public void setKm(String km) {
		this.km = km;
	}
	
	public String getObservacao() {
		return observacao;
	}
	
	public void setObservacao(String observacao) {
		this.observacao = observacao;
	}

	@Override
	public String toString() {
		return "OrdemServico [id=" + id + ", servico=" + servico + ", responsavel=" + responsavel + ", status=" + status
				+ ", data_entrada=" + data_entrada + ", data_saida=" + data_saida + ", pessoa_id=" + pessoa_id
				+ ", veiculo_id=" + veiculo_id + "]";
	}

}
