package br.com.sistema.model;

public class RelatorioOs {

	private String numero, responsavel, status, data_entrada, data_saida, nomeEmpresa, cnpjEmpresa, enderecoEmpresa,
			bairroEmpresa, cepEmpresa, numeroEmpresa, estadoEmpresa, cidadeEmpresa, telefoneEmpresa, emailEmpresa,
			nomePessoa, cpfCnpjPessoa, enderecoPessoa, bairroPessoa, numeroPessoa, estadoPessoa, cidadePessoa,
			cepPessoa, telefonePessoa, emailPessoa, marca, modelo, placa, km, chassis, cor, ano, combustivel, codigo,
			produto, qtde, valor_unitario, valor_total, servico, descricao, valor, valorPecas, valorServico, valorTotal, observacao;

	public RelatorioOs() {

	}

	public RelatorioOs(String nomeEmpresa, String cnpjEmpresa, String enderecoEmpresa, String bairroEmpresa,
			String cepEmpresa, String numeroEmpresa, String estadoEmpresa, String cidadeEmpresa, String telefoneEmpresa,
			String emailEmpresa, String numero, String responsavel, String status, String data_entrada,
			String data_saida, String nomePessoa, String cpfCnpjPessoa, String enderecoPessoa, String bairroPessoa,
			String numeroPessoa, String estadoPessoa, String cidadePessoa, String cepPessoa, String telefonePessoa,
			String emailPessoa, String marca, String modelo, String placa, String km, String chassis, String cor,
			String ano, String combustivel, String valorPecas, String valorServico, String valorTotal, String observacao) {
		super();
		this.numero = numero;
		this.responsavel = responsavel;
		this.status = status;
		this.data_entrada = data_entrada;
		this.data_saida = data_saida;
		this.nomePessoa = nomePessoa;
		this.cpfCnpjPessoa = cpfCnpjPessoa;
		this.enderecoPessoa = enderecoPessoa;
		this.bairroPessoa = bairroPessoa;
		this.numeroPessoa = numeroPessoa;
		this.estadoPessoa = estadoPessoa;
		this.cidadePessoa = cidadePessoa;
		this.cepPessoa = cepPessoa;
		this.telefonePessoa = telefonePessoa;
		this.emailPessoa = emailPessoa;
		this.marca = marca;
		this.modelo = modelo;
		this.placa = placa;
		this.km = km;
		this.chassis = chassis;
		this.cor = cor;
		this.ano = ano;
		this.combustivel = combustivel;
		this.valorPecas = valorPecas;
		this.valorServico = valorServico;
		this.valorTotal = valorTotal;
		this.nomeEmpresa = nomeEmpresa;
		this.cnpjEmpresa = cnpjEmpresa;
		this.enderecoEmpresa = enderecoEmpresa;
		this.bairroEmpresa = bairroEmpresa;
		this.cepEmpresa = cepEmpresa;
		this.numeroEmpresa = numeroEmpresa;
		this.estadoEmpresa = estadoEmpresa;
		this.cidadeEmpresa = cidadeEmpresa;
		this.telefoneEmpresa = telefoneEmpresa;
		this.emailEmpresa = emailEmpresa;
		this.observacao = observacao;
	}

	public RelatorioOs(String servico, String descricao, String valor, String responsavel) {
		this.valor = valor;
		this.servico = servico;
		this.descricao = descricao;
		this.responsavel = responsavel;
	}

	public RelatorioOs(String codigo, String produto, String qtde, String valor_unitario, String valor_total) {
		this.codigo = codigo;
		this.produto = produto;
		this.qtde = qtde;
		this.valor_unitario = valor_unitario;
		this.valor_total = valor_total;
	}

	public String getNumero() {
		return numero;
	}

	public void setNumero(String numero) {
		this.numero = numero;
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

	public String getData_entrada() {
		return data_entrada;
	}

	public void setData_entrada(String data_entrada) {
		this.data_entrada = data_entrada;
	}

	public String getData_saida() {
		return data_saida;
	}

	public void setData_saida(String data_saida) {
		this.data_saida = data_saida;
	}

	public String getNomeEmpresa() {
		return nomeEmpresa;
	}

	public void setNomeEmpresa(String nomeEmpresa) {
		this.nomeEmpresa = nomeEmpresa;
	}

	public String getCnpjEmpresa() {
		return cnpjEmpresa;
	}

	public void setCnpjEmpresa(String cnpjEmpresa) {
		this.cnpjEmpresa = cnpjEmpresa;
	}

	public String getEnderecoEmpresa() {
		return enderecoEmpresa;
	}

	public void setEnderecoEmpresa(String enderecoEmpresa) {
		this.enderecoEmpresa = enderecoEmpresa;
	}

	public String getBairroEmpresa() {
		return bairroEmpresa;
	}

	public void setBairroEmpresa(String bairroEmpresa) {
		this.bairroEmpresa = bairroEmpresa;
	}

	public String getCepEmpresa() {
		return cepEmpresa;
	}

	public void setCepEmpresa(String cepEmpresa) {
		this.cepEmpresa = cepEmpresa;
	}

	public String getNumeroEmpresa() {
		return numeroEmpresa;
	}

	public void setNumeroEmpresa(String numeroEmpresa) {
		this.numeroEmpresa = numeroEmpresa;
	}

	public String getEstadoEmpresa() {
		return estadoEmpresa;
	}

	public void setEstadoEmpresa(String estadoEmpresa) {
		this.estadoEmpresa = estadoEmpresa;
	}

	public String getCidadeEmpresa() {
		return cidadeEmpresa;
	}

	public void setCidadeEmpresa(String cidadeEmpresa) {
		this.cidadeEmpresa = cidadeEmpresa;
	}

	public String getTelefoneEmpresa() {
		return telefoneEmpresa;
	}

	public void setTelefoneEmpresa(String telefoneEmpresa) {
		this.telefoneEmpresa = telefoneEmpresa;
	}

	public String getEmailEmpresa() {
		return emailEmpresa;
	}

	public void setEmailEmpresa(String emailEmpresa) {
		this.emailEmpresa = emailEmpresa;
	}

	public String getNomePessoa() {
		return nomePessoa;
	}

	public void setNomePessoa(String nomePessoa) {
		this.nomePessoa = nomePessoa;
	}

	public String getCpfCnpjPessoa() {
		return cpfCnpjPessoa;
	}

	public void setCpfCnpjPessoa(String cpfCnpjPessoa) {
		this.cpfCnpjPessoa = cpfCnpjPessoa;
	}

	public String getEnderecoPessoa() {
		return enderecoPessoa;
	}

	public void setEnderecoPessoa(String enderecoPessoa) {
		this.enderecoPessoa = enderecoPessoa;
	}

	public String getBairroPessoa() {
		return bairroPessoa;
	}

	public void setBairroPessoa(String bairroPessoa) {
		this.bairroPessoa = bairroPessoa;
	}

	public String getNumeroPessoa() {
		return numeroPessoa;
	}

	public void setNumeroPessoa(String numeroPessoa) {
		this.numeroPessoa = numeroPessoa;
	}

	public String getEstadoPessoa() {
		return estadoPessoa;
	}

	public void setEstadoPessoa(String estadoPessoa) {
		this.estadoPessoa = estadoPessoa;
	}

	public String getCidadePessoa() {
		return cidadePessoa;
	}

	public void setCidadePessoa(String cidadePessoa) {
		this.cidadePessoa = cidadePessoa;
	}

	public String getCepPessoa() {
		return cepPessoa;
	}

	public void setCepPessoa(String cepPessoa) {
		this.cepPessoa = cepPessoa;
	}

	public String getTelefonePessoa() {
		return telefonePessoa;
	}

	public void setTelefonePessoa(String telefonePessoa) {
		this.telefonePessoa = telefonePessoa;
	}

	public String getEmailPessoa() {
		return emailPessoa;
	}

	public void setEmailPessoa(String emailPessoa) {
		this.emailPessoa = emailPessoa;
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

	public String getPlaca() {
		return placa;
	}

	public void setPlaca(String placa) {
		this.placa = placa;
	}

	public String getKm() {
		return km;
	}

	public void setKm(String km) {
		this.km = km;
	}

	public String getChassis() {
		return chassis;
	}

	public void setChassis(String chassis) {
		this.chassis = chassis;
	}

	public String getCor() {
		return cor;
	}

	public void setCor(String cor) {
		this.cor = cor;
	}

	public String getAno() {
		return ano;
	}

	public void setAno(String ano) {
		this.ano = ano;
	}

	public String getCombustivel() {
		return combustivel;
	}

	public void setCombustivel(String combustivel) {
		this.combustivel = combustivel;
	}

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public String getProduto() {
		return produto;
	}

	public void setProduto(String produto) {
		this.produto = produto;
	}

	public String getQtde() {
		return qtde;
	}

	public void setQtde(String qtde) {
		this.qtde = qtde;
	}

	public String getValor_unitario() {
		return valor_unitario;
	}

	public void setValor_unitario(String valor_unitario) {
		this.valor_unitario = valor_unitario;
	}

	public String getValor_total() {
		return valor_total;
	}

	public void setValor_total(String valor_total) {
		this.valor_total = valor_total;
	}

	public String getServico() {
		return servico;
	}

	public void setServico(String servico) {
		this.servico = servico;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public String getValor() {
		return valor;
	}

	public void setValor(String valor) {
		this.valor = valor;
	}

	public String getValorPecas() {
		return valorPecas;
	}

	public void setValorPecas(String valorPecas) {
		this.valorPecas = valorPecas;
	}

	public String getValorServico() {
		return valorServico;
	}

	public void setValorServico(String valorServico) {
		this.valorServico = valorServico;
	}

	public String getValorTotal() {
		return valorTotal;
	}

	public void setValorTotal(String valorTotal) {
		this.valorTotal = valorTotal;
	}

	public String getObservacao() {
		return observacao;
	}
	
	public void setObservacao(String observacao) {
		this.observacao = observacao;
	}
}
