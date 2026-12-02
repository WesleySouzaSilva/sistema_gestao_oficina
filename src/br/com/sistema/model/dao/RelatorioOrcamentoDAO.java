package br.com.sistema.model.dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.com.sistema.conexao.AbstractGenericDAO;
import br.com.sistema.conexao.ConexaoLocal;
import br.com.sistema.model.RelatorioOrcamento;

public class RelatorioOrcamentoDAO extends AbstractGenericDAO<RelatorioOrcamento> {

	public RelatorioOrcamentoDAO(ConexaoLocal conexao) {
		super(conexao);
		// TODO Auto-generated constructor stub
	}

	@Override
	public boolean inserir(RelatorioOrcamento pojo) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean apagar(RelatorioOrcamento pojo) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean atualizar(RelatorioOrcamento novo) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean atualizarAprovado(RelatorioOrcamento novo) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean atualizarCancelado(RelatorioOrcamento novo) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public RelatorioOrcamento buscar(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public RelatorioOrcamento buscar(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioOrcamento> listarTodos() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioOrcamento> buscarNome(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioOrcamento> buscarCpfCnpj(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioOrcamento> buscarNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioOrcamento> buscarOrcamentoAbertoNumero() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioOrcamento> buscarOrcamentoAbertoPlaca() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioOrcamento> buscarOrcamentoAbertoCliente() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioOrcamento> buscarOrcamentoAbertoChassis() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioOrcamento> buscarOrcamentoAbertoResponsavel() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioOrcamento> buscarOrcamentoAbertoServico() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioOrcamento> buscarOrcamentoAbertoNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioOrcamento> buscarOrcamentoAbertoPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioOrcamento> buscarOrcamentoAbertoCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioOrcamento> buscarOrcamentoAbertoChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioOrcamento> buscarOrcamentoAbertoResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioOrcamento> buscarOrcamentoAbertoServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioOrcamento> buscarOrcamentoAprovadoNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioOrcamento> buscarOrcamentoAprovadoPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioOrcamento> buscarOrcamentoAprovadoCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioOrcamento> buscarOrcamentoAprovadoChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioOrcamento> buscarOrcamentoAprovadoresponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioOrcamento> buscarOrcamentoAprovadoServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioOrcamento> buscarOrcamentoCanceladoNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioOrcamento> buscarOrcamentoCanceladoPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioOrcamento> buscarOrcamentoCanceladoCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioOrcamento> buscarOrcamentoCanceladoChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioOrcamento> buscarOrcamentoCanceladoResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioOrcamento> buscarOrcamentoCanceladoServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioOrcamento> buscarOsAbertaNumero() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioOrcamento> buscarOsAbertaPlaca() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioOrcamento> buscarOsAbertaCliente() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioOrcamento> buscarOsAbertaChassis() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioOrcamento> buscarOsAbertaResponsavel() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioOrcamento> buscarOsAbertaServico() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioOrcamento> buscarOsAbertaNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioOrcamento> buscarOsAbertaPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioOrcamento> buscarOsAbertaCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioOrcamento> buscarOsAbertaChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioOrcamento> buscarOsAbertaResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioOrcamento> buscarOsAbertaServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioOrcamento> buscarOsFechadaNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioOrcamento> buscarOsFechadaPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioOrcamento> buscarOsFechadaCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioOrcamento> buscarOsFechadaChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioOrcamento> buscarOsFechadaResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioOrcamento> buscarOsFechadaServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioOrcamento> buscarOsCanceladaNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioOrcamento> buscarOsCanceladaPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioOrcamento> buscarOsCanceladaCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioOrcamento> buscarOsCanceladaChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioOrcamento> buscarOsCanceladaResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioOrcamento> buscarOsCanceladaServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioOrcamento> buscarIdVeiculo(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioOrcamento> buscarIdServico(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	public List<RelatorioOrcamento> IdOrcamento(Integer id, Integer idveiculo) throws SQLException {
		String sql = "SELECT DISTINCT emp.id, emp.nome, emp.cnpj, em.cidade, em.estado, em.numero, em.rua, em.cep, em.bairro, me.email, te.telCelular,te.telComercial, te.telResidencial, te.telWhatsapp ,p.id, p.Nome, p.Cpf_Cnpj, p.sexo, e.rua, e.bairro, e.numero, e.cidade, e.estado, e.cep, t.telComercial, t.telCelular, t.telResidencial, t.telWhatsapp, m.email, m.emailNFS, o.id, o.servico, o.km, DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y'), o.status, o.observacao, o.pessoa_id, o.veiculo_id, v.id, v.marca, v.modelo, v.cor, v.placa, v.ano, v.chassis, v.combustivel, v.pessoa_id, o.km FROM orcamento AS o, empresa AS emp, endereco AS e, endereco AS em, telefone AS t, telefone AS te, email AS m, email AS me, veiculo AS v, pessoa AS p WHERE o.id = '"
				+ id
				+ "' AND p.id = o.pessoa_id AND e.id = p.endereco_id AND t.id = p.telefone_id AND m.id = p.email_id AND v.id = '"
				+ idveiculo + "' AND emp.id = " + empresaId()
				+ " AND te.id = emp.telefone_id AND me.id = emp.email_id AND em.id = emp.endereco_id GROUP BY o.id";
		ArrayList<RelatorioOrcamento> lista = new ArrayList<>();
		RelatorioOrcamento relatorio = new RelatorioOrcamento();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				relatorio.setAno(rs.getString("v.ano"));
				relatorio.setBairroPessoa(rs.getString("e.bairro"));
				relatorio.setCepPessoa(rs.getString("e.cep"));
				relatorio.setChassis(rs.getString("v.chassis"));
				relatorio.setCidadePessoa(rs.getString("e.cidade"));
				relatorio.setCombustivel(rs.getString("v.combustivel"));
				relatorio.setCor(rs.getString("v.cor"));
				relatorio.setCpfCnpjPessoa(rs.getString("p.Cpf_Cnpj"));
				relatorio.setData_entrada(rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')"));
				relatorio.setData_saida(rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')"));
				relatorio.setEmailPessoa(rs.getString("m.email"));
				relatorio.setEnderecoPessoa(rs.getString("e.rua"));
				relatorio.setEstadoPessoa(rs.getString("e.estado"));
				relatorio.setKm(rs.getString("o.km"));
				relatorio.setMarca(rs.getString("v.marca"));
				relatorio.setModelo(rs.getString("v.modelo"));
				relatorio.setNomePessoa(rs.getString("p.Nome"));
				relatorio.setNumero(rs.getString("o.id"));
				relatorio.setNumeroPessoa(rs.getString("e.numero"));
				relatorio.setPlaca(rs.getString("v.placa"));
				relatorio.setKm(rs.getString("o.km"));
				relatorio.setStatus(rs.getString("o.status"));
				relatorio.setObservacao(rs.getString("o.observacao"));
				if (rs.getString("t.telCelular") == null || rs.getString("t.telCelular").isEmpty()) {

				} else {
					relatorio.setTelefonePessoa(rs.getString("t.telCelular"));
					System.out.println("telefone : " + relatorio.getTelefonePessoa());
				}
				if (rs.getString("t.telComercial") == null || rs.getString("t.telComercial").isEmpty()) {

				} else {
					relatorio.setTelefonePessoa(rs.getString("t.telComercial"));
					System.out.println("telefone : " + relatorio.getTelefonePessoa());
				}
				if (rs.getString("t.telResidencial") == null || rs.getString("t.telResidencial").isEmpty()) {

				} else {
					relatorio.setTelefonePessoa(rs.getString("t.telResidencial"));
					System.out.println("telefone : " + relatorio.getTelefonePessoa());
				}
				if (rs.getString("t.telWhatsapp") == null || rs.getString("t.telWhatsapp").isEmpty()) {

				} else {
					relatorio.setTelefonePessoa(rs.getString("t.telWhatsapp"));
					System.out.println("telefone : " + relatorio.getTelefonePessoa());
				}

				relatorio.setBairroEmpresa(rs.getString("em.bairro"));
				relatorio.setCepEmpresa(rs.getString("em.cep"));
				relatorio.setCidadeEmpresa(rs.getString("em.cidade"));
				relatorio.setCnpjEmpresa(rs.getString("emp.cnpj"));
				relatorio.setEmailEmpresa(rs.getString("me.email"));
				relatorio.setEnderecoEmpresa(rs.getString("em.rua"));
				relatorio.setEstadoEmpresa(rs.getString("em.estado"));
				relatorio.setNomeEmpresa(rs.getString("emp.nome"));
				relatorio.setNumeroEmpresa(rs.getString("em.numero"));
				if (rs.getString("te.telCelular") == null || rs.getString("te.telCelular").isEmpty()) {

				} else {
					relatorio.setTelefoneEmpresa(rs.getString("te.telCelular"));
					System.out.println("telefone : " + relatorio.getTelefonePessoa());
				}
				if (rs.getString("te.telComercial") == null || rs.getString("te.telComercial").isEmpty()) {

				} else {
					relatorio.setTelefoneEmpresa(rs.getString("te.telComercial"));
					System.out.println("telefone : " + relatorio.getTelefonePessoa());
				}
				if (rs.getString("te.telResidencial") == null || rs.getString("te.telResidencial").isEmpty()) {

				} else {
					relatorio.setTelefoneEmpresa(rs.getString("te.telResidencial"));
					System.out.println("telefone : " + relatorio.getTelefonePessoa());
				}
				if (rs.getString("te.telWhatsapp") == null || rs.getString("te.telWhatsapp").isEmpty()) {

				} else {
					relatorio.setTelefoneEmpresa(rs.getString("te.telWhatsapp"));
					System.out.println("telefone : " + relatorio.getTelefonePessoa());
				}

				lista.add(relatorio);

			}

		} catch (SQLException e) {
			e.printStackTrace();

		}

		System.out.println("relatorio dao : " + relatorio.getAno() + relatorio.getMarca());
		return lista;
	}

	public List<RelatorioOrcamento> IdEmpresa(Integer id) {
		String sql = "SELECT p.id, p.nome, p.cnpj, e.rua, e.bairro, e.numero, e.cidade, e.estado, e.cep, t.telComercial, t.telCelular, t.telResidencial, t.telWhatsapp, m.email, m.emailNFS FROM empresa AS p, endereco AS e, telefone AS t, email AS m  WHERE p.id = '"
				+ id + "' AND e.id = p.endereco_id AND t.id = p.telefone_id AND m.id = p.email_id";
		ArrayList<RelatorioOrcamento> lista = new ArrayList<>();
		RelatorioOrcamento relatorio = new RelatorioOrcamento();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				relatorio.setBairroEmpresa(rs.getString("e.bairro"));
				relatorio.setCepEmpresa(rs.getString("e.cep"));
				relatorio.setCidadeEmpresa(rs.getString("e.cidade"));
				relatorio.setCnpjEmpresa(rs.getString("p.cnpj"));
				relatorio.setEmailEmpresa(rs.getString("m.email"));
				relatorio.setEnderecoEmpresa(rs.getString("e.rua"));
				relatorio.setEstadoEmpresa(rs.getString("e.estado"));
				relatorio.setNomeEmpresa(rs.getString("p.nome"));
				relatorio.setNumeroEmpresa(rs.getString("e.numero"));
				relatorio.setTelefoneEmpresa(rs.getString("t.telCelular"));
				relatorio.setTelefoneEmpresa(rs.getString("t.telComercial"));
				relatorio.setTelefoneEmpresa(rs.getString("t.telResidencial"));
				relatorio.setTelefoneEmpresa(rs.getString("t.telWhatsapp"));

				lista.add(relatorio);

			}

		} catch (SQLException e) {
			e.printStackTrace();

		}
		return lista;
	}

	public Integer empresaId() throws SQLException {
		Integer id = null;
		String sql = "SELECT MAX(id) as id FROM empresa";

		PreparedStatement cmd = dbConnection.prepareStatement(sql);
		ResultSet rs = cmd.executeQuery();
		try {
			if (rs.next()) {
				id = rs.getInt("id");
				System.out.println("id empresa pegou do banco : " + id);

			}
		} catch (Exception e) {
			// TODO: handle exception
		}
		return id;
	}

}
