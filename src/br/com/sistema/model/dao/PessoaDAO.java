package br.com.sistema.model.dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import br.com.sistema.conexao.AbstractGenericDAO;

import br.com.sistema.conexao.ConexaoLocal;
import br.com.sistema.model.Email;
import br.com.sistema.model.Endereco;
import br.com.sistema.model.Pessoa;
import br.com.sistema.model.Telefone;

public class PessoaDAO extends AbstractGenericDAO<Pessoa> {

	public PessoaDAO(ConexaoLocal conexao) {
		super(conexao);
		// TODO Auto-generated constructor stub
	}
	
	public boolean isRegistro(String campo) throws SQLException {
		boolean result = false;

		String sql = "SELECT * FROM pessoa WHERE Cpf_Cnpj = ? AND ativo = 'SIM'";

		PreparedStatement cmd = dbConnection.prepareStatement(sql);
		cmd.setString(1, campo);
		ResultSet rs = cmd.executeQuery();
		if (rs.next()) {
			result = true;

		}

		return result;

	}
	
	public boolean isRegistroEmpresa(String campo) throws SQLException {
		boolean result = false;

		String sql = "SELECT * FROM empresa WHERE cnpj = ? ";

		PreparedStatement cmd = dbConnection.prepareStatement(sql);
		cmd.setString(1, campo);
		ResultSet rs = cmd.executeQuery();
		if (rs.next()) {
			result = true;

		}

		return result;

	}

	@Override
	public boolean inserir(Pessoa pojo) {
		String sql = "INSERT INTO empresa(nome, cnpj, endereco_id, email_id, telefone_id) VALUES (?, ?, ?, ?, ?)";
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);

			cmd.setString(1, pojo.getNome());
			cmd.setString(2, pojo.getCpfcnpj());
			cmd.setInt(3, pojo.getEndereco().getId());
			cmd.setInt(4, pojo.getEmail().getId());
			cmd.setInt(5, pojo.getTelefone().getId());

			int retorno = cmd.executeUpdate();
			if (retorno > 0) {
				// salva o id gerado pelo banco no próprio objeto
				pojo.setId(ultimoID("empresa"));
			}
			cmd.close();

			return retorno > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public boolean apagar(Pessoa pojo) {
		String sqlPessoa = "DELETE FROM empresa WHERE id =?";

		try {

			PreparedStatement cmdPessoa = dbConnection.prepareStatement(sqlPessoa);
			cmdPessoa.setInt(1, pojo.getId());
			int retornoPessoa = cmdPessoa.executeUpdate();
			cmdPessoa.close();
			return retornoPessoa > 0;

		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public boolean atualizar(Pessoa novo) {
		String sql = "UPDATE pessoa SET ativo = ? WHERE id = ?";
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);

			cmd.setString(1, novo.getTipo());
			cmd.setInt(2, novo.getId());

			int retorno = cmd.executeUpdate();
			cmd.close();
			if (retorno > 0) {
				// salva o id gerado pelo banco no próprio objeto
				novo.setId(ultimoID("pessoa"));
			}

			return retorno > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public Pessoa buscar(Integer ids) {
		String sql = "SELECT * FROM pessoa WHERE id ='" + ids + "'";
		Pessoa pessoa = null;

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			if (rs.next()) {
				int id = rs.getInt("id");
				String nome = rs.getString("Nome");
				String cpfcnpj = rs.getString("Cpf_Cnpj");
				pessoa = new Pessoa(id, nome, cpfcnpj, null, null, null, null, null, null, null);

				System.out.println("id: " + id);
				System.out.println("nome: " + nome);
				System.out.println("cpf_cnpj: " + cpfcnpj);

				// lista.add(pessoa);

			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return pessoa;
	}

	@Override
	public Pessoa buscar(String campo) {
		String sql = "SELECT * FROM pessoa WHERE Cpf_Cnpj ='" + campo + "'";
		Pessoa pessoa = null;

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			if (rs.next()) {
				int id = rs.getInt("id");
				String nome = rs.getString("Nome");
				String cpfcnpj = rs.getString("Cpf_Cnpj");
				pessoa = new Pessoa(id, nome, cpfcnpj, null, null, null, null, null, null, null);

				System.out.println("id: " + id);
				System.out.println("nome: " + nome);
				System.out.println("cpf_cnpj: " + cpfcnpj);

				// lista.add(pessoa);

			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return pessoa;
	}

	@Override
	public List<Pessoa> listarTodos() {
		String sql = "SELECT * FROM pessoa WHERE ativo = 'SIM' ORDER BY Nome";
		Pessoa pessoa = null;
		ArrayList<Pessoa> lista = new ArrayList<>();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				int id = rs.getInt("id");
				String nome = rs.getString("Nome");
				String cpfcnpj = rs.getString("Cpf_Cnpj");
//				Integer clientepf_id = rs.getInt("clientePF_id");
//				ClientePF clientepf = clientePFDAO.buscarNome(clientepf_id);
//				Integer clientepj_id = rs.getInt("clientePJ_id");
//				ClientePJ clientepj = clientePJDAO.buscarNome(clientepj_id);

				pessoa = new Pessoa(id, nome, cpfcnpj, null, null, null, null, null, null, null);

				System.out.println("id: " + id);
				System.out.println("nome: " + nome);
				System.out.println("cpf_cnpj: " + cpfcnpj);

				lista.add(pessoa);

			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<Pessoa> buscarNome(String campo) {
		String sql = "SELECT * FROM pessoa WHERE Nome like '" + campo + "%' and ATIVO = 'SIM' ORDER BY Nome";
		Pessoa pessoa = null;
		ArrayList<Pessoa> lista = new ArrayList<>();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				int id = rs.getInt("id");
				String nome = rs.getString("Nome");
				String cpfcnpj = rs.getString("Cpf_Cnpj");

				pessoa = new Pessoa(id, nome, cpfcnpj, null, null, null, null, null, null, null);

				System.out.println("id: " + id);
				System.out.println("nome: " + nome);
				System.out.println("cpf_cnpj: " + cpfcnpj);

				lista.add(pessoa);

			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	public List<Pessoa> buscarNomeEmpresa(String campo) {
		String sql = "SELECT * FROM empresa WHERE nome like '" + campo + "%' ORDER BY nome";
		Pessoa pessoa = null;
		ArrayList<Pessoa> lista = new ArrayList<>();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				int id = rs.getInt("id");
				String nome = rs.getString("nome");
				String cpfcnpj = rs.getString("cnpj");

				pessoa = new Pessoa(id, nome, cpfcnpj, null, null, null, null, null, null, null);

				System.out.println("id: " + id);
				System.out.println("nome: " + nome);
				System.out.println("cpf_cnpj: " + cpfcnpj);

				lista.add(pessoa);

			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<Pessoa> buscarCpfCnpj(String campo) {
		String sql = "SELECT * FROM empresa WHERE cnpj ='" + campo + "' AND ativo = 'SIM'";
		Pessoa pessoa = null;
		ArrayList<Pessoa> lista = new ArrayList<>();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			if (rs.next()) {
				int id = rs.getInt("id");
				String nome = rs.getString("nome");
				String cpfcnpj = rs.getString("cnpj");
//				Integer clientepf_id = rs.getInt("clientePF_id");
//				ClientePF clientepf = clientePFDAO.buscarNome(clientepf_id);
//				Integer clientepj_id = rs.getInt("clientePJ_id");
//				ClientePJ clientepj = clientePJDAO.buscarNome(clientepj_id);

				pessoa = new Pessoa(id, nome, cpfcnpj, null, null, null, null, null, null, null);

				System.out.println("id: " + id);
				System.out.println("nome: " + nome);
				System.out.println("cpf_cnpj: " + cpfcnpj);

				lista.add(pessoa);

			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	public List<Pessoa> buscarCpfCnpjCliente(String campo) {
		String sql = "SELECT * FROM pessoa WHERE Cpf_Cnpj ='" + campo + "' AND ativo = 'SIM'";
		Pessoa pessoa = null;
		ArrayList<Pessoa> lista = new ArrayList<>();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			if (rs.next()) {
				int id = rs.getInt("id");
				String nome = rs.getString("nome");
				String cpfcnpj = rs.getString("cnpj");
//				Integer clientepf_id = rs.getInt("clientePF_id");
//				ClientePF clientepf = clientePFDAO.buscarNome(clientepf_id);
//				Integer clientepj_id = rs.getInt("clientePJ_id");
//				ClientePJ clientepj = clientePJDAO.buscarNome(clientepj_id);

				pessoa = new Pessoa(id, nome, cpfcnpj, null, null, null, null, null, null, null);

				System.out.println("id: " + id);
				System.out.println("nome: " + nome);
				System.out.println("cpf_cnpj: " + cpfcnpj);

				lista.add(pessoa);

			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<Pessoa> buscarNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pessoa> buscarOrcamentoAbertoNumero() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pessoa> buscarOrcamentoAbertoPlaca() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pessoa> buscarOrcamentoAbertoCliente() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pessoa> buscarOrcamentoAbertoChassis() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pessoa> buscarOrcamentoAbertoResponsavel() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pessoa> buscarOrcamentoAbertoServico() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pessoa> buscarOrcamentoAbertoNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pessoa> buscarOrcamentoAbertoPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pessoa> buscarOrcamentoAbertoCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pessoa> buscarOrcamentoAbertoChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pessoa> buscarOrcamentoAbertoResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pessoa> buscarOrcamentoAbertoServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pessoa> buscarOrcamentoAprovadoNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pessoa> buscarOrcamentoAprovadoPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pessoa> buscarOrcamentoAprovadoCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pessoa> buscarOrcamentoAprovadoChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pessoa> buscarOrcamentoAprovadoresponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pessoa> buscarOrcamentoAprovadoServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pessoa> buscarOrcamentoCanceladoNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pessoa> buscarOrcamentoCanceladoPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pessoa> buscarOrcamentoCanceladoCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pessoa> buscarOrcamentoCanceladoChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pessoa> buscarOrcamentoCanceladoResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pessoa> buscarOrcamentoCanceladoServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pessoa> buscarOsAbertaNumero() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pessoa> buscarOsAbertaPlaca() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pessoa> buscarOsAbertaCliente() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pessoa> buscarOsAbertaChassis() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pessoa> buscarOsAbertaResponsavel() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pessoa> buscarOsAbertaServico() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pessoa> buscarOsAbertaNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pessoa> buscarOsAbertaPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pessoa> buscarOsAbertaCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pessoa> buscarOsAbertaChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pessoa> buscarOsAbertaResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pessoa> buscarOsAbertaServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pessoa> buscarOsFechadaNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pessoa> buscarOsFechadaPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pessoa> buscarOsFechadaCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pessoa> buscarOsFechadaChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pessoa> buscarOsFechadaResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pessoa> buscarOsFechadaServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pessoa> buscarOsCanceladaNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pessoa> buscarOsCanceladaPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pessoa> buscarOsCanceladaCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pessoa> buscarOsCanceladaChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pessoa> buscarOsCanceladaResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pessoa> buscarOsCanceladaServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pessoa> buscarIdVeiculo(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pessoa> buscarIdServico(Integer id) {
		String sql = "SELECT p.id, p.Nome, p.Cpf_Cnpj, p.rg, p.dataNascimento, p.sexo, p.Iestadual, e.rua, e.bairro, e.numero, e.cidade, e.estado, e.cep, t.telComercial, t.telCelular, t.telResidencial, t.telWhatsapp, m.email, m.emailNFS FROM pessoa AS p INNER JOIN endereco e INNER JOIN telefone t INNER JOIN email m ON e.id = p.id AND t.id = p.id AND m.id = p.id WHERE p.id = '"
				+ id + "'";
		List<Pessoa> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Endereco endereco = new Endereco();
		Telefone telefone = new Telefone();
		Email email = new Email();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				pessoa.setId(rs.getInt("p.id"));
				pessoa.setNome(rs.getString("p.nome"));
				pessoa.setCpfcnpj(rs.getString("p.Cpf_Cnpj"));
				pessoa.setRg(rs.getString("p.rg"));
				pessoa.setDataNascimento(rs.getDate("p.dataNascimento"));
				pessoa.setSexo(rs.getString("p.sexo"));
				pessoa.setIestadual(rs.getString("p.Iestadual"));
				endereco.setCidade(rs.getString("e.cidade"));
				endereco.setBairro(rs.getString("e.bairro"));
				endereco.setCep(rs.getString("e.cep"));
				endereco.setNumero(rs.getString("e.numero"));
				endereco.setRua(rs.getString("e.rua"));
				endereco.setUf(rs.getString("e.estado"));
				pessoa.setEndereco(endereco);
				telefone.setTelCelular(rs.getString("t.telCelular"));
				telefone.setTelComercial(rs.getString("t.telComercial"));
				telefone.setTelResidencial(rs.getString("t.telResidencial"));
				telefone.setTelWhatsapp(rs.getString("t.telWhatsapp"));
				pessoa.setTelefone(telefone);
				email.setEmail(rs.getString("m.email"));
				email.setEmailNFS(rs.getString("m.emailNFS"));
				pessoa.setEmail(email);
				lista.add(pessoa);

			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public boolean atualizarAprovado(Pessoa novo) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean atualizarCancelado(Pessoa novo) {
		// TODO Auto-generated method stub
		return false;
	}

	public List<Pessoa> buscarEmpresa(Integer id) {
		String sql = "SELECT p.id, p.nome, p.cnpj, e.rua, e.bairro, e.numero, e.cidade, e.estado, e.cep, t.telComercial, t.telCelular, t.telResidencial, t.telWhatsapp, m.email, m.emailNFS FROM empresa AS p INNER JOIN endereco e INNER JOIN telefone t INNER JOIN email m ON e.id = p.endereco_id AND t.id = p.telefone_id AND m.id = p.email_id WHERE p.id = '"
				+ id + "'";
		List<Pessoa> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Endereco endereco = new Endereco();
		Telefone telefone = new Telefone();
		Email email = new Email();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				pessoa.setId(rs.getInt("p.id"));
				pessoa.setNome(rs.getString("p.nome"));
				pessoa.setCpfcnpj(rs.getString("p.cnpj"));
				endereco.setCidade(rs.getString("e.cidade"));
				endereco.setBairro(rs.getString("e.bairro"));
				endereco.setCep(rs.getString("e.cep"));
				endereco.setNumero(rs.getString("e.numero"));
				endereco.setRua(rs.getString("e.rua"));
				endereco.setUf(rs.getString("e.estado"));
				pessoa.setEndereco(endereco);
				telefone.setTelCelular(rs.getString("t.telCelular"));
				telefone.setTelComercial(rs.getString("t.telComercial"));
				telefone.setTelResidencial(rs.getString("t.telResidencial"));
				telefone.setTelWhatsapp(rs.getString("t.telWhatsapp"));
				pessoa.setTelefone(telefone);
				email.setEmail(rs.getString("m.email"));
				email.setEmailNFS(rs.getString("m.emailNFS"));
				pessoa.setEmail(email);
				lista.add(pessoa);

			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	public List<Pessoa> buscarCidade(Integer id) {
		String sql = "SELECT p.id, p.nome, p.Cpf_Cnpj, p.rg , DATE_FORMAT(p.dataNascimento, '%d/%m/%Y'),e.rua, e.bairro, e.numero, e.cidade, e.estado, e.cep, t.telComercial, t.telCelular, t.telResidencial, t.telWhatsapp, m.email, m.emailNFS FROM pessoa AS p INNER JOIN endereco e INNER JOIN telefone t INNER JOIN email m ON e.id = p.endereco_id AND t.id = p.telefone_id AND m.id = p.email_id WHERE p.id = '"
				+ id + "'";
		List<Pessoa> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Endereco endereco = new Endereco();
		Telefone telefone = new Telefone();
		Email email = new Email();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				pessoa.setId(rs.getInt("p.id"));
				pessoa.setNome(rs.getString("p.nome"));
				pessoa.setCpfcnpj(rs.getString("p.Cpf_Cnpj"));
				pessoa.setRg(rs.getString("p.rg"));
				pessoa.setDataNascimentoFormatada(rs.getString("DATE_FORMAT(p.dataNascimento, '%d/%m/%Y')"));
				endereco.setCidade(rs.getString("e.cidade"));
				endereco.setBairro(rs.getString("e.bairro"));
				endereco.setCep(rs.getString("e.cep"));
				endereco.setNumero(rs.getString("e.numero"));
				endereco.setRua(rs.getString("e.rua"));
				endereco.setUf(rs.getString("e.estado"));
				pessoa.setEndereco(endereco);
				telefone.setTelCelular(rs.getString("t.telCelular"));
				telefone.setTelComercial(rs.getString("t.telComercial"));
				telefone.setTelResidencial(rs.getString("t.telResidencial"));
				telefone.setTelWhatsapp(rs.getString("t.telWhatsapp"));
				pessoa.setTelefone(telefone);
				email.setEmail(rs.getString("m.email"));
				email.setEmailNFS(rs.getString("m.emailNFS"));
				pessoa.setEmail(email);
				lista.add(pessoa);

			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	public Integer getEnderecoId(Integer id) {
		Integer valor = null;
		String sql = "SELECT * FROM empresa WHERE id = " + id + "";
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			if (rs.next()) {
				valor = rs.getInt("endereco_id");
			}
		} catch (Exception e) {
		}
		return valor;
	}

	public Integer getEmailId(Integer id) {
		Integer valor = null;
		String sql = "SELECT * FROM empresa WHERE id = " + id + "";
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			if (rs.next()) {
				valor = rs.getInt("email_id");
			}
		} catch (Exception e) {
		}
		return valor;
	}

	public Integer getTelefoneId(Integer id) {
		Integer valor = null;
		String sql = "SELECT * FROM empresa WHERE id = " + id + "";
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			if (rs.next()) {
				valor = rs.getInt("telefone_id");
			}
		} catch (Exception e) {
		}
		return valor;
	}

	public Integer getEmail(Integer id) {
		String sql = "SELECT * FROM pessoa WHERE id = " + id + "";
		Pessoa pessoa = null;
		Email email = null;
		try {
			Statement cmd = dbConnection.createStatement();
			ResultSet rs = cmd.executeQuery(sql);
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				int ids = rs.getInt("email_id");
				email = new Email(ids, null, null);
				pessoa = new Pessoa(null, null, null, null, null, null, null, null, null, email, null, null);

			}
			rs.close();

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return pessoa.getEmail().getId();
	}

	public Integer getEndereco(Integer id) {
		String sql = "SELECT * FROM pessoa WHERE id = " + id + "";
		Pessoa pessoa = null;
		Endereco endereco = null;
		try {
			Statement cmd = dbConnection.createStatement();
			ResultSet rs = cmd.executeQuery(sql);
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				int ids = rs.getInt("endereco_id");
				endereco = new Endereco(ids, null, null, null, null, null, null);
				pessoa = new Pessoa(null, null, null, null, null, null, null, endereco, null, null, null, null);

			}
			rs.close();

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return pessoa.getEndereco().getId();
	}

	public Integer getTelefone(Integer id) {
		String sql = "SELECT * FROM pessoa WHERE id = " + id + "";
		Pessoa pessoa = null;
		Telefone telefone = null;
		try {
			Statement cmd = dbConnection.createStatement();
			ResultSet rs = cmd.executeQuery(sql);
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				int ids = rs.getInt("telefone_id");
				telefone = new Telefone(ids, null, null, null, null);
				pessoa = new Pessoa(null, null, null, null, null, null, null, null, telefone, null, null, null);

			}
			rs.close();

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return pessoa.getTelefone().getId();
	}

	public String nomeCliente(Integer id) {
		String nome = null;
		String sql = "SELECT * FROM pessoa WHERE id = '" + id + "'";

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			if (rs.next()) {
				nome = rs.getString("Nome");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return nome;

	}

	public String isRegistroPessoa(Integer id) throws SQLException {
		String result = null;

		String sql = "SELECT * FROM pessoa WHERE id = " + id + " ";

		PreparedStatement cmd = dbConnection.prepareStatement(sql);
		ResultSet rs = cmd.executeQuery();
		if (rs.next()) {
			result = rs.getString("tipo");

		}

		return result;

	}

	public boolean verificaEmpresaJaCadastrada() throws SQLException {
		boolean result = false;

		String sql = "SELECT COUNT(*) AS quant FROM empresa";

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();

			if (rs.next() && rs.getInt("quant") > 0) {
				result = true;
			}
			cmd.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return result;
	}

	public boolean atualizarEmpresa(Pessoa novo) {
		String sql = "UPDATE empresa SET nome = ?, cnpj = ? WHERE id = ?";
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);

			cmd.setString(1, novo.getNome());
			cmd.setString(2, novo.getCpfcnpj());
			cmd.setInt(3, novo.getId());

			int retorno = cmd.executeUpdate();
			cmd.close();
			if (retorno > 0) {
				// salva o id gerado pelo banco no próprio objeto
				novo.setId(ultimoID("empresa"));
			}

			return retorno > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}

	}

	public boolean verificaCadastroEmpresa(String campo) throws SQLException {
		boolean result = false;

		String sql = "SELECT * FROM empresa WHERE cnpj = ?";

		PreparedStatement cmd = dbConnection.prepareStatement(sql);
		cmd.setString(1, campo);
		ResultSet rs = cmd.executeQuery();
		if (rs.next()) {
			result = true;

		}

		return result;

	}
}
