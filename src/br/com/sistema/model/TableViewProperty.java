package br.com.sistema.model;

public class TableViewProperty {

	private Integer id;
	private String cliente, veiculo, servico, responsavel, chassis, placa;
	private String data_entrada;
	private String data_prometida;
	private OrcamentoGenerico orcamento;
	private OrdemServicoGenerica ordem;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getCliente() {
		return cliente;
	}

	public void setCliente(String cliente) {
		this.cliente = cliente;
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

	public String getChassis() {
		return chassis;
	}

	public void setChassis(String chassis) {
		this.chassis = chassis;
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

	public OrcamentoGenerico getOrcamento_os() {
		return orcamento;
	}

	public void setOrcamento_os(OrcamentoGenerico orcamento_os) {
		this.orcamento = orcamento_os;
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

	public OrcamentoGenerico getOrcamento() {
		return orcamento;
	}

	public void setOrcamento(OrcamentoGenerico orcamento) {
		this.orcamento = orcamento;
	}

	public OrdemServicoGenerica getOrdem() {
		return ordem;
	}

	public void setOrdem(OrdemServicoGenerica ordem) {
		this.ordem = ordem;
	}

	public TableViewProperty(OrcamentoGenerico orcamento) {
		this.orcamento = orcamento;
		id = new Integer(orcamento.getId());
		cliente = new String(orcamento.getPessoa().getNome().toString());
		servico = new String(orcamento.getServico().toString());
		veiculo = new String(orcamento.getVeiculo().getModelo().toString());
		if (orcamento.getVeiculo().getChassis() == null) {
			chassis = new String("");
		} else {
			chassis = new String(orcamento.getVeiculo().getChassis().toString());
		}

		if (orcamento.getVeiculo().getPlaca() == null) {
			placa = new String("");
		} else {
			placa = new String(orcamento.getVeiculo().getPlaca().toString());
		}
		data_entrada = new String(orcamento.getEntrada().toString());
		data_prometida = new String(orcamento.getPrometida()).toString();

	}

	public TableViewProperty(OrdemServicoGenerica ordem) {
		this.ordem = ordem;
		id = new Integer(ordem.getId());
		cliente = new String(ordem.getPessoa().getNome().toString());
		servico = new String(ordem.getServico().toString());
		veiculo = new String(ordem.getVeiculo().getModelo().toString());
		if (ordem.getVeiculo().getChassis() == null) {
			chassis = new String("");
		} else {
			chassis = new String(ordem.getVeiculo().getChassis().toString());
		}

		if (ordem.getVeiculo().getPlaca() == null) {
			placa = new String("");
		} else {
			placa = new String(ordem.getVeiculo().getPlaca().toString());
		}
		data_entrada = new String(ordem.getEntrada().toString());
		data_prometida = new String(ordem.getPrometida()).toString();

	}

}
