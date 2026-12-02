package br.com.sistema.model;

public class ComboboxSituacao {

	private Integer id;
	private String nome;
	private ComboboxTipo tipo_id;

	public ComboboxSituacao() {
		this(null, null, null);
	}

	public ComboboxSituacao(Integer id, String nome, ComboboxTipo tipo_id) {
		super();
		this.id = id;
		this.nome = nome;
		this.tipo_id = tipo_id;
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

	public ComboboxTipo getTipo_id() {
		return tipo_id;
	}

	public void setTipo_id(ComboboxTipo tipo_id) {
		this.tipo_id = tipo_id;
	}

	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return nome;
	}
}
