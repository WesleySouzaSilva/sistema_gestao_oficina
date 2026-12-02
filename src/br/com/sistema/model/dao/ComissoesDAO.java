package br.com.sistema.model.dao;

import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import br.com.sistema.conexao.AbstractGenericDAO;
import br.com.sistema.conexao.ConexaoLocal;
import br.com.sistema.model.Comissoes;

public class ComissoesDAO extends AbstractGenericDAO<Comissoes> {

	public ComissoesDAO(ConexaoLocal conexao) {
		super(conexao);
		// TODO Auto-generated constructor stub
	}

	@Override
	public boolean inserir(Comissoes pojo) {
		String sql = "INSERT INTO comissoes(nome, data_pagamento, valor_servico, porcentagem, salario, valor_pagamento) VALUES(?, ?, ?, ?, ?, ?)";
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			cmd.setString(1, pojo.getNomeFuncionario());
			cmd.setDate(2, (java.sql.Date) pojo.getDataPagamento());
			cmd.setBigDecimal(3, pojo.getValorServico());
			cmd.setInt(4, pojo.getPorcentagem());
			cmd.setBigDecimal(5, pojo.getSalario());
			cmd.setBigDecimal(6, pojo.getValorTotal());
			int retorno = cmd.executeUpdate();
			if (retorno > 0) {
				// salva o id gerado pelo banco no próprio objeto
				pojo.setId(ultimoID("comissoes"));
			}
			cmd.close();

			return retorno > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public boolean apagar(Comissoes pojo) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean atualizar(Comissoes novo) {
		String sql = "UPDATE comissoes SET nome = ?, data_pagamento = ?, valor_servico = ?, porcentagem = ?, salario = ?, valor_pagamento = ? WHERE id = ?";
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);

			cmd.setString(1, novo.getNomeFuncionario());
			cmd.setDate(2, (java.sql.Date) novo.getDataPagamento());
			cmd.setBigDecimal(3, novo.getValorServico());
			cmd.setInt(4, novo.getPorcentagem());
			cmd.setBigDecimal(5, novo.getSalario());
			cmd.setBigDecimal(6, novo.getValorTotal());
			cmd.setInt(7, novo.getId());

			int retorno = cmd.executeUpdate();
			cmd.close();
			if (retorno > 0) {
				// salva o id gerado pelo banco no próprio objeto
				novo.setId(ultimoID("comissoes"));
			}

			return retorno > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public boolean atualizarAprovado(Comissoes novo) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean atualizarCancelado(Comissoes novo) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public Comissoes buscar(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Comissoes buscar(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Comissoes> listarTodos() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Comissoes> buscarNome(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Comissoes> buscarCpfCnpj(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Comissoes> buscarNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Comissoes> buscarOrcamentoAbertoNumero() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Comissoes> buscarOrcamentoAbertoPlaca() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Comissoes> buscarOrcamentoAbertoCliente() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Comissoes> buscarOrcamentoAbertoChassis() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Comissoes> buscarOrcamentoAbertoResponsavel() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Comissoes> buscarOrcamentoAbertoServico() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Comissoes> buscarOrcamentoAbertoNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Comissoes> buscarOrcamentoAbertoPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Comissoes> buscarOrcamentoAbertoCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Comissoes> buscarOrcamentoAbertoChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Comissoes> buscarOrcamentoAbertoResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Comissoes> buscarOrcamentoAbertoServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Comissoes> buscarOrcamentoAprovadoNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Comissoes> buscarOrcamentoAprovadoPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Comissoes> buscarOrcamentoAprovadoCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Comissoes> buscarOrcamentoAprovadoChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Comissoes> buscarOrcamentoAprovadoresponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Comissoes> buscarOrcamentoAprovadoServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Comissoes> buscarOrcamentoCanceladoNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Comissoes> buscarOrcamentoCanceladoPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Comissoes> buscarOrcamentoCanceladoCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Comissoes> buscarOrcamentoCanceladoChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Comissoes> buscarOrcamentoCanceladoResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Comissoes> buscarOrcamentoCanceladoServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Comissoes> buscarOsAbertaNumero() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Comissoes> buscarOsAbertaPlaca() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Comissoes> buscarOsAbertaCliente() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Comissoes> buscarOsAbertaChassis() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Comissoes> buscarOsAbertaResponsavel() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Comissoes> buscarOsAbertaServico() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Comissoes> buscarOsAbertaNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Comissoes> buscarOsAbertaPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Comissoes> buscarOsAbertaCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Comissoes> buscarOsAbertaChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Comissoes> buscarOsAbertaResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Comissoes> buscarOsAbertaServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Comissoes> buscarOsFechadaNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Comissoes> buscarOsFechadaPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Comissoes> buscarOsFechadaCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Comissoes> buscarOsFechadaChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Comissoes> buscarOsFechadaResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Comissoes> buscarOsFechadaServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Comissoes> buscarOsCanceladaNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Comissoes> buscarOsCanceladaPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Comissoes> buscarOsCanceladaCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Comissoes> buscarOsCanceladaChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Comissoes> buscarOsCanceladaResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Comissoes> buscarOsCanceladaServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Comissoes> buscarIdVeiculo(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Comissoes> buscarIdServico(Integer id) {
		String sql = "SELECT c.id, c.nome, FORMAT(valor_servico,2,'de_DE'), c.porcentagem, FORMAT(salario,2,'de_DE'), FORMAT(valor_pagamento,2,'de_DE') FROM comissoes AS c WHERE c.id = "
				+ id + "";
		ArrayList<Comissoes> lista = new ArrayList<>();
		Comissoes comissoes = null;
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				int ids = rs.getInt("c.id");
				String funcionario = rs.getString("c.nome");
				String valorServicos = rs.getString("FORMAT(valor_servico,2,'de_DE')");
				Integer porcentagem = rs.getInt("c.porcentagem");
				String salario = rs.getString("FORMAT(salario,2,'de_DE')");
				String valorPagamento = rs.getString("FORMAT(valor_pagamento,2,'de_DE')");

				comissoes = new Comissoes(ids, funcionario, valorServicos, salario, porcentagem, valorPagamento);
				lista.add(comissoes);

			}

		} catch (Exception e) {
			// TODO: handle exception
		}

		return lista;
	}

	public List<Comissoes> buscarTodosComissoes(Date inicio, Date pagamento) {
		String sql = "SELECT c.id, c.nome, FORMAT(valor_servico,2,'de_DE'), c.porcentagem, FORMAT(salario,2,'de_DE'), FORMAT(valor_pagamento,2,'de_DE') FROM comissoes AS c WHERE c.data_pagamento BETWEEN '"
				+ inicio + "' AND '" + pagamento + "'";
		ArrayList<Comissoes> lista = new ArrayList<>();
		Comissoes comissoes = null;
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				int id = rs.getInt("c.id");
				String funcionario = rs.getString("c.nome");
				String valorServicos = rs.getString("FORMAT(valor_servico,2,'de_DE')");
				Integer porcentagem = rs.getInt("c.porcentagem");
				String salario = rs.getString("FORMAT(salario,2,'de_DE')");
				String valorPagamento = rs.getString("FORMAT(valor_pagamento,2,'de_DE')");

				comissoes = new Comissoes(id, funcionario, valorServicos, salario, porcentagem, valorPagamento);
				lista.add(comissoes);

			}

		} catch (Exception e) {
			// TODO: handle exception
		}

		return lista;

	}

	public List<Comissoes> buscarTodosComissoes(String nome, Date inicio, Date pagamento) {
		String sql = "SELECT c.id, c.nome, FORMAT(valor_servico,2,'de_DE'), c.porcentagem, FORMAT(salario,2,'de_DE'), FORMAT(valor_pagamento,2,'de_DE') FROM comissoes AS c WHERE c.data_pagamento BETWEEN '"
				+ inicio + "' AND '" + pagamento + "' AND c.nome like '" + nome + "%'";
		ArrayList<Comissoes> lista = new ArrayList<>();
		Comissoes comissoes = null;
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				int id = rs.getInt("c.id");
				String funcionario = rs.getString("c.nome");
				String valorServicos = rs.getString("FORMAT(valor_servico,2,'de_DE')");
				Integer porcentagem = rs.getInt("c.porcentagem");
				String salario = rs.getString("FORMAT(salario,2,'de_DE')");
				String valorPagamento = rs.getString("FORMAT(valor_pagamento,2,'de_DE')");

				comissoes = new Comissoes(id, funcionario, valorServicos, salario, porcentagem, valorPagamento);
				lista.add(comissoes);

			}

		} catch (Exception e) {
			// TODO: handle exception
		}

		return lista;

	}

	public BigDecimal getValorTotalServico(Date inicio, Date pagamento) {
		BigDecimal total = null;
		String sql = "SELECT COALESCE(SUM(s.valor),0),p.id, DATE_FORMAT(p.data_fechamento_os, '%d/%m/%Y'), p.ordem_servico_id, s.id, s.funcionario, s.valor, s.ordem_servico_id, f.id, f.nome,f.salario_base, f.comissao, round(s.valor / f.comissao,2) FROM pagamento AS p, servico AS s, funcionario AS f WHERE p.data_fechamento_os BETWEEN '"
				+ inicio + "' AND '" + pagamento
				+ "' AND s.ordem_servico_id = p.ordem_servico_id AND s.funcionario = f.nome";

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			if (rs.next()) {
				total = rs.getBigDecimal("COALESCE(SUM(s.valor),0)");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return total;

	}

	public BigDecimal getValorTotalComissoes(Date inicio, Date pagamento) {
		BigDecimal total = null;
		String sql = "SELECT COALESCE(SUM(round(s.valor / f.comissao,2)),0),p.id, DATE_FORMAT(p.data_fechamento_os, '%d/%m/%Y'), p.ordem_servico_id, s.id, s.funcionario, s.valor, s.ordem_servico_id, f.id, f.nome,f.salario_base, f.comissao, round(s.valor / f.comissao,2) FROM pagamento AS p, servico AS s, funcionario AS f WHERE p.data_fechamento_os BETWEEN '"
				+ inicio + "' AND '" + pagamento
				+ "' AND s.ordem_servico_id = p.ordem_servico_id AND s.funcionario = f.nome";

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			if (rs.next()) {
				total = rs.getBigDecimal("COALESCE(SUM(round(s.valor / f.comissao,2)),0)");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return total;

	}

	public BigDecimal getValorTotalServico(String funcionario, Date inicio, Date pagamento) {
		BigDecimal total = null;
		String sql = "SELECT COALESCE(SUM(s.valor),0),p.id, DATE_FORMAT(p.data_fechamento_os, '%d/%m/%Y'), p.ordem_servico_id, s.id, s.funcionario, s.valor, s.ordem_servico_id, f.id, f.nome,f.salario_base, f.comissao, round(s.valor / f.comissao,2) FROM pagamento AS p, servico AS s, funcionario AS f WHERE p.data_fechamento_os BETWEEN '"
				+ inicio + "' AND '" + pagamento + "' AND s.funcionario like '" + funcionario
				+ "%' AND s.ordem_servico_id = p.ordem_servico_id AND s.funcionario = f.nome";

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			if (rs.next()) {
				total = rs.getBigDecimal("COALESCE(SUM(s.valor),0)");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return total;

	}

	public BigDecimal getValorTotalComissoes(String funcionario, Date inicio, Date pagamento) {
		BigDecimal total = null;
		String sql = "SELECT COALESCE(SUM(round(s.valor / f.comissao,2)),0),p.id, DATE_FORMAT(p.data_fechamento_os, '%d/%m/%Y'), p.ordem_servico_id, s.id, s.funcionario, s.valor, s.ordem_servico_id, f.id, f.nome,f.salario_base, f.comissao, round(s.valor / f.comissao,2) FROM pagamento AS p, servico AS s, funcionario AS f WHERE p.data_fechamento_os BETWEEN '"
				+ inicio + "' AND '" + pagamento + "' AND s.funcionario like '" + funcionario
				+ "%' AND s.ordem_servico_id = p.ordem_servico_id AND s.funcionario = f.nome";

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			if (rs.next()) {
				total = rs.getBigDecimal("COALESCE(SUM(round(s.valor / f.comissao,2)),0)");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return total;

	}

}
