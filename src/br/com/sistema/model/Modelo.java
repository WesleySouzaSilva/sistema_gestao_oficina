package br.com.sistema.model;

public class Modelo {

	private Integer id;
	private Marca marca_id;
	private String nome;

	public Modelo() {
		this(null, null, null);
	}

	public Modelo(Integer id, Marca marca_id, String nome) {
		super();
		this.id = id;
		this.marca_id = marca_id;
		this.nome = nome;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Marca getMarca_id() {
		return marca_id;
	}

	public void setMarca_id(Marca marca_id) {
		this.marca_id = marca_id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return nome;
	}
}
