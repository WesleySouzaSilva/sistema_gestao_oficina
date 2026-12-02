package br.com.sistema.model.dao;

import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import br.com.sistema.conexao.AbstractGenericDAO;
import br.com.sistema.conexao.ConexaoLocal;
import br.com.sistema.model.Funcionario;

public class FuncionarioDAO extends AbstractGenericDAO<Funcionario> {

	public FuncionarioDAO(ConexaoLocal conexao) {
		super(conexao);
		// TODO Auto-generated constructor stub
	}

	@Override
	public boolean inserir(Funcionario pojo) {
		String sql = "INSERT INTO funcionario(nome, profissao, salario_base, comissao,ativo) VALUES(?, ?, ?, ?, ?)";
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			cmd.setString(1, pojo.getNome());
			cmd.setString(2, pojo.getProfissao());
			cmd.setBigDecimal(3, pojo.getSalarioBase());
			cmd.setString(4, pojo.getComissao());
			cmd.setString(5, pojo.getAtivo());

			int retorno = cmd.executeUpdate();
			if (retorno > 0) {
				// salva o id gerado pelo banco no próprio objeto
				pojo.setId(ultimoID("funcionario"));
			}
			cmd.close();

			return retorno > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public boolean apagar(Funcionario pojo) {
		String sqlPessoa = "UPDATE funcionario SET ativo = ? where id = ?";

		try {

			PreparedStatement cmdPessoa = dbConnection.prepareStatement(sqlPessoa);
			cmdPessoa.setString(1, pojo.getAtivo());
			cmdPessoa.setInt(2, pojo.getId());
			int retornoPessoa = cmdPessoa.executeUpdate();
			cmdPessoa.close();
			return retornoPessoa > 0;

		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public boolean atualizar(Funcionario novo) {
		String sqlPessoa = "UPDATE funcionario SET nome = ?, profissao = ?, salario_base = ?, comissao = ? where id = ?";

		try {

			PreparedStatement cmdPessoa = dbConnection.prepareStatement(sqlPessoa);
			cmdPessoa.setString(1, novo.getNome());
			cmdPessoa.setString(2, novo.getProfissao());
			cmdPessoa.setBigDecimal(3, novo.getSalarioBase());
			cmdPessoa.setString(4, novo.getComissao());
			cmdPessoa.setInt(5, novo.getId());
			int retornoPessoa = cmdPessoa.executeUpdate();
			cmdPessoa.close();
			return retornoPessoa > 0;

		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public Funcionario buscar(Integer id) {
		String sql = "SELECT * FROM funcionario where id = '" + id + "' AND ativo = 'SIM' ";
		Funcionario funcionario = null;
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			if (rs.next()) {
				int ids = rs.getInt("id");
				String nome = rs.getString("Nome");
				String profissao = rs.getString("profissao");
				String ativo = rs.getString("ativo");

				funcionario = new Funcionario(ids, nome, profissao, ativo);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return funcionario;
	}

	public List<Funcionario> listarTodosFuncionarios() {
		String sql = "SELECT * FROM funcionario ORDER BY nome";
		List<Funcionario> lista = new ArrayList<Funcionario>();

		try {
			Statement cmd = dbConnection.createStatement();
			ResultSet rs = cmd.executeQuery(sql);
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String nome = rs.getString("nome");

				Funcionario tipo = new Funcionario(null, nome, null, null);
				lista.add(tipo);

			}
			rs.close();

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;

	}

	@Override
	public Funcionario buscar(String campo) {
		String sql = "SELECT * FROM funcionario where nome = '" + campo + "' AND ativo = 'SIM' ";
		Funcionario funcionario = null;
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			if (rs.next()) {
				int id = rs.getInt("id");
				String nome = rs.getString("Nome");
				String profissao = rs.getString("profissao");
				String ativo = rs.getString("ativo");

				funcionario = new Funcionario(id, nome, profissao, ativo);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return funcionario;
	}

	@Override
	public List<Funcionario> listarTodos() {
		String sql = "SELECT * FROM funcionario WHERE ativo = 'SIM'";
		Funcionario funcionario = null;
		ArrayList<Funcionario> lista = new ArrayList<>();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				int id = rs.getInt("id");
				String nome = rs.getString("nome");
				String profissao = rs.getString("profissao");
				String ativo = rs.getString("ativo");
				BigDecimal salario = rs.getBigDecimal("salario_base");
				String comissao = rs.getString("comissao");

				funcionario = new Funcionario(id, nome, profissao, salario, comissao, ativo);

				lista.add(funcionario);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;

	}

	@Override
	public List<Funcionario> buscarNome(String campo) {
		String sql = "SELECT * FROM funcionario WHERE nome like '" + campo + "%' AND ativo = 'SIM' ORDER BY nome";
		Funcionario funcionario = null;
		ArrayList<Funcionario> lista = new ArrayList<>();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				int id = rs.getInt("id");
				String nome = rs.getString("nome");
				String profissao = rs.getString("profissao");
				String ativo = rs.getString("ativo");
				BigDecimal salario = rs.getBigDecimal("salario_base");
				String comissao = rs.getString("comissao");

				funcionario = new Funcionario(id, nome, profissao, salario, comissao, ativo);

				lista.add(funcionario);

			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<Funcionario> buscarCpfCnpj(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Funcionario> buscarNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Funcionario> buscarOrcamentoAbertoNumero() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Funcionario> buscarOrcamentoAbertoPlaca() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Funcionario> buscarOrcamentoAbertoCliente() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Funcionario> buscarOrcamentoAbertoChassis() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Funcionario> buscarOrcamentoAbertoResponsavel() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Funcionario> buscarOrcamentoAbertoServico() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Funcionario> buscarOrcamentoAbertoNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Funcionario> buscarOrcamentoAbertoPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Funcionario> buscarOrcamentoAbertoCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Funcionario> buscarOrcamentoAbertoChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Funcionario> buscarOrcamentoAbertoResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Funcionario> buscarOrcamentoAbertoServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Funcionario> buscarOrcamentoAprovadoNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Funcionario> buscarOrcamentoAprovadoPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Funcionario> buscarOrcamentoAprovadoCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Funcionario> buscarOrcamentoAprovadoChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Funcionario> buscarOrcamentoAprovadoresponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Funcionario> buscarOrcamentoAprovadoServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Funcionario> buscarOrcamentoCanceladoNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Funcionario> buscarOrcamentoCanceladoPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Funcionario> buscarOrcamentoCanceladoCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Funcionario> buscarOrcamentoCanceladoChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Funcionario> buscarOrcamentoCanceladoResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Funcionario> buscarOrcamentoCanceladoServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Funcionario> buscarOsAbertaNumero() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Funcionario> buscarOsAbertaPlaca() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Funcionario> buscarOsAbertaCliente() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Funcionario> buscarOsAbertaChassis() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Funcionario> buscarOsAbertaResponsavel() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Funcionario> buscarOsAbertaServico() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Funcionario> buscarOsAbertaNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Funcionario> buscarOsAbertaPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Funcionario> buscarOsAbertaCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Funcionario> buscarOsAbertaChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Funcionario> buscarOsAbertaResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Funcionario> buscarOsAbertaServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Funcionario> buscarOsFechadaNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Funcionario> buscarOsFechadaPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Funcionario> buscarOsFechadaCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Funcionario> buscarOsFechadaChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Funcionario> buscarOsFechadaResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Funcionario> buscarOsFechadaServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Funcionario> buscarOsCanceladaNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Funcionario> buscarOsCanceladaPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Funcionario> buscarOsCanceladaCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Funcionario> buscarOsCanceladaChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Funcionario> buscarOsCanceladaResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Funcionario> buscarOsCanceladaServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Funcionario> buscarIdVeiculo(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Funcionario> buscarIdServico(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean atualizarAprovado(Funcionario novo) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean atualizarCancelado(Funcionario novo) {
		// TODO Auto-generated method stub
		return false;
	}

	public List<Funcionario> buscarId(Integer campo) {
		String sql = "SELECT * FROM funcionario WHERE id = " + campo + " AND ativo = 'SIM'";
		Funcionario funcionario = null;
		ArrayList<Funcionario> lista = new ArrayList<>();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			if (rs.next()) {
				int id = rs.getInt("id");
				String nome = rs.getString("nome");
				String profissao = rs.getString("profissao");
				BigDecimal salario = rs.getBigDecimal("salario_base");
				String comissao = rs.getString("comissao");
				String ativo = rs.getString("ativo");

				funcionario = new Funcionario(id, nome, profissao, salario, comissao, ativo);

				lista.add(funcionario);

			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

}
