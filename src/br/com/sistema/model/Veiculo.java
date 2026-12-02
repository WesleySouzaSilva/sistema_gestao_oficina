package br.com.sistema.model;

public class Veiculo {

	private Integer id;
	private String marca;
	private String modelo;
	private String cor;
	private String placa;
	private String ano;
	private String km;
	private String chassis;
	private String combustivel;
	private Pessoa pessoa;
	private String ativo;
	private String nomeCliente;

	public Veiculo() {
		
	}

	public Veiculo(Integer id, String marca, String modelo, String cor, String placa, String ano, String km,
			String chassis, String combustivel, Pessoa pessoa, String ativo) {
		super();
		this.id = id;
		this.marca = marca;
		this.modelo = modelo;
		this.cor = cor;
		this.placa = placa;
		this.ano = ano;
		this.km = km;
		this.chassis = chassis;
		this.combustivel = combustivel;
		this.pessoa = pessoa;
		this.ativo = ativo;
	}
	
	public Veiculo(Integer id, String marca, String modelo, String cor, String placa, String ano, String km,
			String chassis, String combustivel, Pessoa pessoa, String ativo, String nomeCliente) {
		super();
		this.id = id;
		this.marca = marca;
		this.modelo = modelo;
		this.cor = cor;
		this.placa = placa;
		this.ano = ano;
		this.km = km;
		this.chassis = chassis;
		this.combustivel = combustivel;
		this.pessoa = pessoa;
		this.ativo = ativo;
		this.nomeCliente = nomeCliente;
	}

	public Veiculo(Pessoa pessoa, String modelo, String ativo) {
		super();
		this.pessoa = pessoa;
		this.modelo = modelo;
		this.ativo = ativo;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public String getCor() {
		return cor;
	}

	public void setCor(String cor) {
		this.cor = cor;
	}

	public String getPlaca() {
		return placa;
	}

	public void setPlaca(String placa) {
		this.placa = placa;
	}

	public String getAno() {
		return ano;
	}

	public void setAno(String ano) {
		this.ano = ano;
	}

	public String getChassis() {
		return chassis;
	}

	public void setChassis(String chassis) {
		this.chassis = chassis;
	}

	public String getCombustivel() {
		return combustivel;
	}

	public void setCombustivel(String combustivel) {
		this.combustivel = combustivel;
	}

	public Pessoa getPessoa() {
		return pessoa;
	}

	public void setPessoa(Pessoa pessoa) {
		this.pessoa = pessoa;
	}

	public String getKm() {
		return km;
	}

	public void setKm(String km) {
		this.km = km;
	}

	public String getAtivo() {
		return ativo;
	}

	public void setAtivo(String ativo) {
		this.ativo = ativo;
	}

	public String getNomeCliente() {
		return nomeCliente;
	}
	
	public void setNomeCliente(String nomeCliente) {
		this.nomeCliente = nomeCliente;
	}

	@Override
	public String toString() {
		return "Veiculo [id=" + id + ", marca=" + marca + ", modelo=" + modelo + ", cor=" + cor + ", placa=" + placa
				+ ", ano=" + ano + ", chassis=" + chassis + ", combustivel=" + combustivel + ", km=" + km + ", pessoa="
				+ pessoa + "]";
	}

}
