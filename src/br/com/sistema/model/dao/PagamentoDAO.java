package br.com.sistema.model.dao;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import br.com.sistema.conexao.AbstractGenericDAO;
import br.com.sistema.conexao.ConexaoLocal;
import br.com.sistema.model.Pagamento;

public class PagamentoDAO extends AbstractGenericDAO<Pagamento> {

	public PagamentoDAO(ConexaoLocal conexao) {
		super(conexao);
		// TODO Auto-generated constructor stub
	}

	@Override
	public boolean inserir(Pagamento pojo) {
		String sql = "INSERT INTO pagamento(tipo, tipo_entrada, observacoes, valor_total, valor_pendente, valor_pago, data_pagamento, data_fechamento_os, situacao, ordem_servico_id) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
		try {

			System.out.println("======================================");
			System.out.println("OBSERVAÇÃO RECEBIDA PELO DAO:");
			System.out.println("[" + pojo.getObservacoes() + "]");
			System.out.println("======================================");

			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			cmd.setString(1, pojo.getTipo());
			cmd.setString(2, pojo.getTipoEntrada());
			cmd.setString(3, pojo.getObservacoes());
			cmd.setBigDecimal(4, pojo.getValorTotal());
			cmd.setBigDecimal(5, pojo.getValorPendente());
			cmd.setBigDecimal(6, pojo.getValorPago());
			cmd.setDate(7, (Date) pojo.getDataFinal());
			cmd.setDate(8, (Date) pojo.getDataInicial());
			cmd.setString(9, pojo.getSituacao());
			cmd.setInt(10, pojo.getOs().getId());
			int retorno = cmd.executeUpdate();
			if (retorno > 0) {
				// salva o id gerado pelo banco no próprio objeto
				pojo.setId(ultimoID("pagamento"));
			}
			cmd.close();

			return retorno > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public boolean apagar(Pagamento pojo) {
		String sql = "DELETE FROM pagamento WHERE ordem_servico_id = ?";
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			cmd.setInt(1, pojo.getOs().getId());

			int retorno = cmd.executeUpdate();
			if (retorno > 0) {
				// salva o id gerado pelo banco no próprio objeto
				pojo.setId(ultimoID("pagamento"));
			}
			cmd.close();

			return retorno > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;

		}
	}

	@Override
	public boolean atualizar(Pagamento novo) {
		String sql = "UPDATE pagamento SET situacao = ? WHERE id = ?)";
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			cmd.setString(1, novo.getSituacao());
			cmd.setInt(2, novo.getId());

			int retorno = cmd.executeUpdate();
			if (retorno > 0) {
				// salva o id gerado pelo banco no próprio objeto
				novo.setId(ultimoID("pagamento"));
			}
			cmd.close();

			return retorno > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	// Buscar valor de uma coluna
	public BigDecimal buscarValor(String coluna, Integer idPagamento) throws SQLException {
		String sql = "SELECT " + coluna + " FROM pagamento WHERE id = ?";
		try (PreparedStatement ps = dbConnection.prepareStatement(sql)) {
			ps.setInt(1, idPagamento);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					return rs.getBigDecimal(coluna);
				}
			}
		}
		return null;
	}

	// Atualizar valor de uma coluna
	public boolean atualizarValor(String coluna, BigDecimal valor, Integer idPagamento) throws SQLException {
		String sql = "UPDATE pagamento SET " + coluna + " = ? WHERE id = ?";
		try (PreparedStatement ps = dbConnection.prepareStatement(sql)) {
			ps.setBigDecimal(1, valor);
			ps.setInt(2, idPagamento);
			return ps.executeUpdate() > 0;
		}
	}

	// Atualizar situação e valores de pagamento total
	public boolean atualizarPagamentoTotal(Integer idPagamento, BigDecimal valorTotal) throws SQLException {
		String sql = "UPDATE pagamento SET situacao = ?, valor_pendente = ?, valor_pago = ?, valor_total = ? WHERE id = ?";
		try (PreparedStatement ps = dbConnection.prepareStatement(sql)) {
			ps.setString(1, "PAGO");
			ps.setBigDecimal(2, BigDecimal.ZERO);
			ps.setBigDecimal(3, valorTotal);
			ps.setBigDecimal(4, valorTotal);
			ps.setInt(5, idPagamento);
			return ps.executeUpdate() > 0;
		}
	}

	public boolean atualizarPagamentoParcelado(Integer idPagamento, BigDecimal valorRecebido) throws SQLException {
		// Buscar valores atuais
		BigDecimal pendente = buscarValor("valor_pendente", idPagamento);
		BigDecimal pago = buscarValor("valor_pago", idPagamento);
		BigDecimal total = buscarValor("valor_total", idPagamento);

		BigDecimal novoPendente = pendente.subtract(valorRecebido);
		BigDecimal novoPago = pago.add(valorRecebido);

		String sql;
		if (novoPendente.compareTo(BigDecimal.ZERO) == 0) {
			// Quitado
			sql = "UPDATE pagamento SET situacao = ?, valor_pendente = ?, valor_pago = ?, valor_total = ? WHERE id = ?";
			try (PreparedStatement ps = dbConnection.prepareStatement(sql)) {
				ps.setString(1, "PAGO");
				ps.setBigDecimal(2, BigDecimal.ZERO);
				ps.setBigDecimal(3, total);
				ps.setBigDecimal(4, total);
				ps.setInt(5, idPagamento);
				return ps.executeUpdate() > 0;
			}
		} else {
			// Parcial
			sql = "UPDATE pagamento SET situacao = ?, valor_pendente = ?, valor_pago = ? WHERE id = ?";
			try (PreparedStatement ps = dbConnection.prepareStatement(sql)) {
				ps.setString(1, "PENDENTE");
				ps.setBigDecimal(2, novoPendente);
				ps.setBigDecimal(3, novoPago);
				ps.setInt(4, idPagamento);
				return ps.executeUpdate() > 0;
			}
		}
	}

	public boolean reverterPagamento(Integer idPagamento, BigDecimal valorRestante) throws SQLException {
		String sql = "UPDATE pagamento SET situacao = ?, valor_pendente = valor_pendente + ?, valor_pago = valor_pago - ? WHERE id = ?";
		try (PreparedStatement ps = dbConnection.prepareStatement(sql)) {
			ps.setString(1, "PENDENTE");
			ps.setBigDecimal(2, valorRestante);
			ps.setBigDecimal(3, valorRestante);
			ps.setInt(4, idPagamento);
			return ps.executeUpdate() > 0;
		}
	}

	@Override
	public boolean atualizarAprovado(Pagamento novo) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean atualizarCancelado(Pagamento novo) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public Pagamento buscar(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Pagamento buscar(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pagamento> listarTodos() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pagamento> buscarNome(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pagamento> buscarCpfCnpj(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pagamento> buscarNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pagamento> buscarOrcamentoAbertoNumero() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pagamento> buscarOrcamentoAbertoPlaca() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pagamento> buscarOrcamentoAbertoCliente() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pagamento> buscarOrcamentoAbertoChassis() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pagamento> buscarOrcamentoAbertoResponsavel() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pagamento> buscarOrcamentoAbertoServico() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pagamento> buscarOrcamentoAbertoNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pagamento> buscarOrcamentoAbertoPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pagamento> buscarOrcamentoAbertoCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pagamento> buscarOrcamentoAbertoChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pagamento> buscarOrcamentoAbertoResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pagamento> buscarOrcamentoAbertoServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pagamento> buscarOrcamentoAprovadoNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pagamento> buscarOrcamentoAprovadoPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pagamento> buscarOrcamentoAprovadoCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pagamento> buscarOrcamentoAprovadoChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pagamento> buscarOrcamentoAprovadoresponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pagamento> buscarOrcamentoAprovadoServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pagamento> buscarOrcamentoCanceladoNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pagamento> buscarOrcamentoCanceladoPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pagamento> buscarOrcamentoCanceladoCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pagamento> buscarOrcamentoCanceladoChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pagamento> buscarOrcamentoCanceladoResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pagamento> buscarOrcamentoCanceladoServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pagamento> buscarOsAbertaNumero() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pagamento> buscarOsAbertaPlaca() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pagamento> buscarOsAbertaCliente() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pagamento> buscarOsAbertaChassis() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pagamento> buscarOsAbertaResponsavel() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pagamento> buscarOsAbertaServico() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pagamento> buscarOsAbertaNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pagamento> buscarOsAbertaPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pagamento> buscarOsAbertaCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pagamento> buscarOsAbertaChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pagamento> buscarOsAbertaResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pagamento> buscarOsAbertaServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pagamento> buscarOsFechadaNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pagamento> buscarOsFechadaPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pagamento> buscarOsFechadaCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pagamento> buscarOsFechadaChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pagamento> buscarOsFechadaResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pagamento> buscarOsFechadaServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pagamento> buscarOsCanceladaNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pagamento> buscarOsCanceladaPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pagamento> buscarOsCanceladaCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pagamento> buscarOsCanceladaChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pagamento> buscarOsCanceladaResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pagamento> buscarOsCanceladaServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pagamento> buscarIdVeiculo(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Pagamento> buscarIdServico(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	public Double getTotal(Integer id) {
		double total = 0.00;
		String sql = "SELECT SUM(s.valor + p.valor_total) FROM servico AS s, pecas AS p WHERE ordem_servico_id = ?";

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			cmd.setInt(1, id);
			ResultSet rs = cmd.executeQuery();
			if (rs.next()) {
				total = rs.getFloat("SUM(valor)");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return total;
	}

	public BigDecimal somarValorTotal(String tipoPesquisa, String campoPesquisa, java.util.Date dataInicio,
			java.util.Date dataFim) {
		return executarSoma("COALESCE(SUM(p.valor_total),0) AS total", tipoPesquisa, campoPesquisa, dataInicio,
				dataFim);
	}

	public BigDecimal somarValorPago(String tipoPesquisa, String campoPesquisa, java.util.Date dataInicio,
			java.util.Date dataFim) {
		return executarSoma("COALESCE(SUM(p.valor_pago),0) AS total", tipoPesquisa, campoPesquisa, dataInicio, dataFim);
	}

	public BigDecimal somarValorPendente(String tipoPesquisa, String campoPesquisa, java.util.Date dataInicio,
			java.util.Date dataFim) {
		return executarSoma("COALESCE(SUM(p.valor_pendente),0) AS total", tipoPesquisa, campoPesquisa, dataInicio,
				dataFim);
	}

	private BigDecimal executarSoma(String campoSoma, String tipoPesquisa, String campoPesquisa,
			java.util.Date dataInicio, java.util.Date dataFim) {
		BigDecimal soma = BigDecimal.ZERO;

		String sql = "SELECT " + campoSoma + " FROM pagamento AS p "
				+ "INNER JOIN ordem_servico AS o ON o.id = p.ordem_servico_id "
				+ "INNER JOIN Pessoa AS pe ON pe.id = o.pessoa_id WHERE 1=1 ";

		boolean temFiltro = tipoPesquisa != null && !"Todos".equalsIgnoreCase(tipoPesquisa) && campoPesquisa != null
				&& !campoPesquisa.trim().isEmpty();

		if (temFiltro) {
			if ("Nome Cliente".equalsIgnoreCase(tipoPesquisa)) {
				sql += "AND pe.nome LIKE ? ";
			} else if ("Tipo de Pagamento".equalsIgnoreCase(tipoPesquisa)) {
				sql += "AND p.tipo LIKE ? ";
			} else if ("Situação".equalsIgnoreCase(tipoPesquisa)) {
				sql += "AND p.situacao LIKE ? ";
			} else if ("Observações".equalsIgnoreCase(tipoPesquisa)) {
				sql += "AND p.observacoes LIKE ? ";
			}
		}

		if (dataInicio != null && dataFim != null) {
			sql += "AND p.data_fechamento_os BETWEEN ? AND ? ";
		}

		try (PreparedStatement stmt = dbConnection.prepareStatement(sql)) {
			int idx = 1;

			if (temFiltro) {
				stmt.setString(idx++, campoPesquisa.trim() + "%");
			}

			if (dataInicio != null && dataFim != null) {
				stmt.setDate(idx++, new java.sql.Date(dataInicio.getTime()));
				stmt.setDate(idx++, new java.sql.Date(dataFim.getTime()));
			}

			ResultSet rs = stmt.executeQuery();
			if (rs.next()) {
				soma = rs.getBigDecimal("total");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return soma;
	}

}
