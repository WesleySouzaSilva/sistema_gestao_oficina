package br.com.sistema.model;

public class CondicaoPagamento {

	private Integer id;
	private String tipo;
	private TipoPagamento pagamento_id;

	public CondicaoPagamento() {
		this(null, null, null);
	}

	public CondicaoPagamento(Integer id, String tipo, TipoPagamento pagamento_id) {
		super();
		this.id = id;
		this.tipo = tipo;
		this.pagamento_id = pagamento_id;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public TipoPagamento getPagamento_id() {
		return pagamento_id;
	}

	public void setPagamento_id(TipoPagamento pagamento_id) {
		this.pagamento_id = pagamento_id;
	}
	
	@Override
	public String toString() {
		return tipo;
	}

}
