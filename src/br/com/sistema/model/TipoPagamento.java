package br.com.sistema.model;

public class TipoPagamento {

	private Integer id;
	private String nome;

	public TipoPagamento() {
		this(null, null);
	}

	public TipoPagamento(Integer id, String nome) {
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
		return nome;
	}
}
