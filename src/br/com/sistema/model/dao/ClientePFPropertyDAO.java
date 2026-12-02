package br.com.sistema.model.dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.com.sistema.conexao.AbstractGenericDAO;
import br.com.sistema.conexao.ConexaoLocal;
import br.com.sistema.model.ClientePFProperty;
import br.com.sistema.model.Email;
import br.com.sistema.model.Endereco;
import br.com.sistema.model.Telefone;

public class ClientePFPropertyDAO extends AbstractGenericDAO<ClientePFProperty> {

	public ClientePFPropertyDAO(ConexaoLocal conexao) {
		super(conexao);
		// TODO Auto-generated constructor stub
	}

	@Override
	public boolean inserir(ClientePFProperty pojo) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean apagar(ClientePFProperty pojo) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean atualizar(ClientePFProperty novo) {
		// TODO Auto-generated method stub
		return false;
	}

	public ClientePFProperty buscar(Integer id) {
		String sql = "SELECT p.id, p.Nome, p.Cpf_Cnpj, p.rg, DATE_FORMAT(p.dataNascimento, '%d/%m/%Y'), p.sexo, p.Iestadual, e.rua, e.bairro, e.numero, e.cidade, e.estado, e.cep, t.telComercial, t.telCelular, t.telResidencial, t.telWhatsapp, m.email, m.emailNFS FROM pessoa AS p INNER JOIN endereco e INNER JOIN telefone t INNER JOIN email m ON e.id = p.id AND t.id = p.id AND m.id = p.id WHERE p.id ='"
				+ id + "'";
		ClientePFProperty ClientePFProperty = new ClientePFProperty();
		Endereco endereco = new Endereco();
		Telefone telefone = new Telefone();
		Email email = new Email();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				int ids = rs.getInt("p.id");
				String nome = rs.getString("p.nome");
				String CpfCnpj = rs.getString("p.Cpf_Cnpj");
				String rg = rs.getString("p.rg");
				String dataNascimento = rs.getString("DATE_FORMAT(p.dataNascimento, '%d/%m/%Y')");
				String sexo = rs.getString("p.sexo");
				String IEstadual = rs.getString("p.Iestadual");
				String cidade = rs.getString("e.cidade");
				String bairro = rs.getString("e.bairro");
				String cep = rs.getString("e.cep");
				String numero = rs.getString("e.numero");
				String rua = rs.getString("e.rua");
				String estado = rs.getString("e.estado");

				String telCelular = rs.getString("t.telCelular");
				String telComercial = rs.getString("t.telComercial");
				String telResidencial = rs.getString("t.telResidencial");
				String telWhatsapp = rs.getString("t.telWhatsapp");

				String emails = rs.getString("m.email");
				String emailNFS = rs.getString("m.emailNFS");

				endereco = new Endereco(null, rua, bairro, numero, cidade, estado, cep);
				telefone = new Telefone(null, telComercial, telCelular, telResidencial, telWhatsapp);
				email = new Email(null, emails, emailNFS);

				ClientePFProperty = new ClientePFProperty(ids, nome, CpfCnpj, rg, sexo, dataNascimento, IEstadual,
						endereco, telefone, email);

			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return ClientePFProperty;
	}

	public List<ClientePFProperty> buscarCidade(Integer id) {
		String sql = "SELECT p.id, p.Nome, p.Cpf_Cnpj, p.rg, DATE_FORMAT(p.dataNascimento, '%d/%m/%Y'), p.sexo, p.Iestadual, p.telefone_id, p.endereco_id, p.email_id, e.rua, e.bairro, e.numero, e.cidade, e.estado, e.cep, t.telComercial, t.telCelular, t.telResidencial, t.telWhatsapp, m.email, m.emailNFS FROM pessoa AS p INNER JOIN endereco e INNER JOIN telefone t INNER JOIN email m ON e.id = p.endereco_id AND t.id = p.telefone_id AND m.id = p.email_id WHERE p.id ='"
				+ id + "'";
		ClientePFProperty ClientePFProperty = new ClientePFProperty();
		Endereco endereco = new Endereco();
		Telefone telefone = new Telefone();
		Email email = new Email();
		ArrayList<ClientePFProperty> lista = new ArrayList<>();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				int ids = rs.getInt("p.id");
				String nome = rs.getString("p.nome");
				String CpfCnpj = rs.getString("p.Cpf_Cnpj");
				String rg = rs.getString("p.rg");
				String dataNascimento = rs.getString("DATE_FORMAT(p.dataNascimento, '%d/%m/%Y')");
				String sexo = rs.getString("p.sexo");
				String IEstadual = rs.getString("p.Iestadual");
				String cidade = rs.getString("e.cidade");
				String bairro = rs.getString("e.bairro");
				String cep = rs.getString("e.cep");
				String numero = rs.getString("e.numero");
				String rua = rs.getString("e.rua");
				String estado = rs.getString("e.estado");

				String telCelular = rs.getString("t.telCelular");
				String telComercial = rs.getString("t.telComercial");
				String telResidencial = rs.getString("t.telResidencial");
				String telWhatsapp = rs.getString("t.telWhatsapp");

				String emails = rs.getString("m.email");
				String emailNFS = rs.getString("m.emailNFS");

				endereco = new Endereco(null, rua, bairro, numero, cidade, estado, cep);
				telefone = new Telefone(null, telComercial, telCelular, telResidencial, telWhatsapp);
				email = new Email(null, emails, emailNFS);

				ClientePFProperty = new ClientePFProperty(ids, nome, CpfCnpj, rg, sexo, dataNascimento, IEstadual,
						endereco, telefone, email);
				lista.add(ClientePFProperty);

			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<ClientePFProperty> listarTodos() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean atualizarAprovado(ClientePFProperty novo) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean atualizarCancelado(ClientePFProperty novo) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public ClientePFProperty buscar(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ClientePFProperty> buscarNome(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ClientePFProperty> buscarCpfCnpj(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ClientePFProperty> buscarNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ClientePFProperty> buscarOrcamentoAbertoNumero() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ClientePFProperty> buscarOrcamentoAbertoPlaca() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ClientePFProperty> buscarOrcamentoAbertoCliente() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ClientePFProperty> buscarOrcamentoAbertoChassis() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ClientePFProperty> buscarOrcamentoAbertoResponsavel() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ClientePFProperty> buscarOrcamentoAbertoServico() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ClientePFProperty> buscarOrcamentoAbertoNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ClientePFProperty> buscarOrcamentoAbertoPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ClientePFProperty> buscarOrcamentoAbertoCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ClientePFProperty> buscarOrcamentoAbertoChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ClientePFProperty> buscarOrcamentoAbertoResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ClientePFProperty> buscarOrcamentoAbertoServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ClientePFProperty> buscarOrcamentoAprovadoNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ClientePFProperty> buscarOrcamentoAprovadoPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ClientePFProperty> buscarOrcamentoAprovadoCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ClientePFProperty> buscarOrcamentoAprovadoChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ClientePFProperty> buscarOrcamentoAprovadoresponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ClientePFProperty> buscarOrcamentoAprovadoServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ClientePFProperty> buscarOrcamentoCanceladoNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ClientePFProperty> buscarOrcamentoCanceladoPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ClientePFProperty> buscarOrcamentoCanceladoCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ClientePFProperty> buscarOrcamentoCanceladoChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ClientePFProperty> buscarOrcamentoCanceladoResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ClientePFProperty> buscarOrcamentoCanceladoServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ClientePFProperty> buscarOsAbertaNumero() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ClientePFProperty> buscarOsAbertaPlaca() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ClientePFProperty> buscarOsAbertaCliente() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ClientePFProperty> buscarOsAbertaChassis() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ClientePFProperty> buscarOsAbertaResponsavel() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ClientePFProperty> buscarOsAbertaServico() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ClientePFProperty> buscarOsAbertaNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ClientePFProperty> buscarOsAbertaPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ClientePFProperty> buscarOsAbertaCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ClientePFProperty> buscarOsAbertaChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ClientePFProperty> buscarOsAbertaResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ClientePFProperty> buscarOsAbertaServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ClientePFProperty> buscarOsFechadaNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ClientePFProperty> buscarOsFechadaPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ClientePFProperty> buscarOsFechadaCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ClientePFProperty> buscarOsFechadaChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ClientePFProperty> buscarOsFechadaResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ClientePFProperty> buscarOsFechadaServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ClientePFProperty> buscarOsCanceladaNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ClientePFProperty> buscarOsCanceladaPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ClientePFProperty> buscarOsCanceladaCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ClientePFProperty> buscarOsCanceladaChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ClientePFProperty> buscarOsCanceladaResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ClientePFProperty> buscarOsCanceladaServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ClientePFProperty> buscarIdVeiculo(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ClientePFProperty> buscarIdServico(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

}
