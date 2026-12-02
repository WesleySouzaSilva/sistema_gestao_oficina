package br.com.sistema.model;

public class OrdemServicoGenerica {

	private Integer id;
	private Pessoa pessoa;
	private Veiculo veiculo;
	private String servico, km;
	private String entrada;
	private String prometida;

	public OrdemServicoGenerica() {
		this(null, null, null, null, null, null, null);
	}

	public OrdemServicoGenerica(Integer id, Pessoa pessoa, Veiculo veiculo, String servico, String km, String entrada,
			String prometida) {
		super();
		this.id = id;
		this.pessoa = pessoa;
		this.veiculo = veiculo;
		this.servico = servico;
		this.km = km;
		this.entrada = entrada;
		this.prometida = prometida;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Pessoa getPessoa() {
		return pessoa;
	}

	public void setPessoa(Pessoa pessoa) {
		this.pessoa = pessoa;
	}

	public Veiculo getVeiculo() {
		return veiculo;
	}

	public void setVeiculo(Veiculo veiculo) {
		this.veiculo = veiculo;
	}

	public String getServico() {
		return servico;
	}

	public void setServico(String servico) {
		this.servico = servico;
	}

	public String getKm() {
		return km;
	}

	public void setKm(String km) {
		this.km = km;
	}

	public String getEntrada() {
		return entrada;
	}

	public void setEntrada(String entrada) {
		this.entrada = entrada;
	}

	public String getPrometida() {
		return prometida;
	}

	public void setPrometida(String prometida) {
		this.prometida = prometida;
	}

	@Override
	public String toString() {
		return "OrdemServicoGenerica [id=" + id + ", pessoa=" + pessoa + ", veiculo=" + veiculo + ", servico=" + servico
				+ ", km=" + km + ", entrada=" + entrada + ", prometida=" + prometida + "]";
	}

}
