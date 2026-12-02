package br.com.sistema.model;

public class ComboboxTipo {

	private Integer id;
	private String nome;

	public ComboboxTipo() {
		this(null, null);
	}

	public ComboboxTipo(Integer id, String nome) {
		super();
		this.id = id;
		this.nome = nome;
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

	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return nome;
	}
}
