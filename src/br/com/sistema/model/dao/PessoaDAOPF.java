package br.com.sistema.model.dao;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.com.sistema.conexao.AbstractGenericDAO;
import br.com.sistema.conexao.ConexaoLocal;
import br.com.sistema.model.Pessoa;

public class PessoaDAOPF extends AbstractGenericDAO<Pessoa> {


	public PessoaDAOPF(ConexaoLocal conexao) {
		super(conexao);
		
		// TODO Auto-generated constructor stub
	}

	@Override
	public boolean inserir(Pessoa pojo) {
		String sql = "INSERT INTO pessoa(Nome, Cpf_Cnpj, rg, dataNascimento, sexo, endereco_id, email_id, telefone_id, ativo, tipo) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);

			cmd.setString(1, pojo.getNome());
			cmd.setString(2, pojo.getCpfcnpj());
			cmd.setString(3, pojo.getRg());
			cmd.setDate(4, (Date) pojo.getDataNascimento());
			cmd.setString(5, pojo.getSexo());
			cmd.setInt(6, pojo.getEndereco().getId());
			cmd.setInt(7, pojo.getEmail().getId());
			cmd.setInt(8, pojo.getTelefone().getId());
			cmd.setString(9, pojo.getAtivo());
			cmd.setString(10, pojo.getTipo());

			int retorno = cmd.executeUpdate();
			cmd.close();
			if (retorno > 0) {
				// salva o id gerado pelo banco no próprio objeto
				pojo.setId(ultimoID("pessoa"));
			}

			return retorno > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public boolean apagar(Pessoa pojo) {
		// melhor usar ON DELETE CASCADE durante a criação da tabela no
				// constraint
				String sqlPessoa = "DELETE FROM pessoa WHERE id =?";
				String sqlEndereco = "DELETE FROM endereco WHERE id =?";
				String sqlTelefone = "DELETE FROM telefone WHERE id = ?";
				String sqlEmail = "DELETE FROM email WHERE id = ?";

				try {
					PreparedStatement cmdEmail = dbConnection.prepareStatement(sqlEmail);
					cmdEmail.setInt(1, pojo.getEmail().getId());
					cmdEmail.executeUpdate();
					cmdEmail.close();

					PreparedStatement cmdTelefone = dbConnection.prepareStatement(sqlTelefone);
					cmdTelefone.setInt(1, pojo.getTelefone().getId());
					cmdTelefone.executeUpdate();
					cmdTelefone.close();
					
					PreparedStatement cmdEndereco = dbConnection.prepareStatement(sqlEndereco);
					cmdEndereco.setInt(1, pojo.getEndereco().getId());
					cmdEndereco.executeUpdate();
					cmdEndereco.close();
					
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
	public boolean atualizar(Pessoa pojo) {
		String sql = "UPDATE pessoa SET Nome = ?, Cpf_Cnpj = ?, rg = ?, dataNascimento = ?, sexo = ?, endereco_id = ?, email_id = ?, telefone_id = ? WHERE id = ?";
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);

			cmd.setString(1, pojo.getNome());
			cmd.setString(2, pojo.getCpfcnpj());
			cmd.setString(3, pojo.getRg());
			cmd.setDate(4, (Date) pojo.getDataNascimento());
			cmd.setString(5, pojo.getSexo());
			cmd.setInt(6, pojo.getEndereco().getId());
			cmd.setInt(7, pojo.getEmail().getId());
			cmd.setInt(8, pojo.getTelefone().getId());
			cmd.setInt(9, pojo.getId());

			int retorno = cmd.executeUpdate();
			cmd.close();
			if (retorno > 0) {
				// salva o id gerado pelo banco no próprio objeto
				pojo.setId(ultimoID("pessoa"));
			}

			return retorno > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public Pessoa buscar(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Pessoa buscar(String campo) {
		// TODO Auto-generated method stub
		return null;
	}


	public List<Pessoa> buscarCpfCnpj(String campo) {
		String sql = "SELECT * FROM pessoa WHERE Cpf_Cnpj ='" + campo + "'";
		String cpf = "SELECT formata_cpf('"+campo+"') FROM pessoa";
		Pessoa pessoa = null;
		ArrayList<Pessoa> lista = new ArrayList<>();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			PreparedStatement cmdCpf = dbConnection.prepareStatement(cpf);
			ResultSet rs = cmd.executeQuery();
			ResultSet rsCpf = cmdCpf.executeQuery();
			// enquanto houver um próximo registro, leia-os
			if (rs.next()) {
				int id = rs.getInt("id");
				String nome = rs.getString("Nome");
				String cpfcnpj = rsCpf.getString("formata_cpf('"+campo+"')");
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
		// TODO Auto-generated method stub
		return null;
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

	@Override
	public List<Pessoa> listarTodos() {
		// TODO Auto-generated method stub
		return null;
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
		// TODO Auto-generated method stub
		return null;
	}
}
