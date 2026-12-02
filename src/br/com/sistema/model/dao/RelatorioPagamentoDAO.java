package br.com.sistema.model.dao;

import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

import br.com.sistema.conexao.AbstractGenericDAO;
import br.com.sistema.conexao.ConexaoLocal;
import br.com.sistema.model.RelatorioPagamento;

public class RelatorioPagamentoDAO extends AbstractGenericDAO<RelatorioPagamento> {

	public RelatorioPagamentoDAO(ConexaoLocal conexao) {
		super(conexao);
		// TODO Auto-generated constructor stub
	}

	@Override
	public boolean inserir(RelatorioPagamento pojo) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean apagar(RelatorioPagamento pojo) {
		String sqlDetalhes = "DELETE FROM detalhes_pagamento WHERE pagamento_id = ?";
		String sqlPagamento = "DELETE FROM pagamento WHERE id = ?";
		boolean sucesso = false;

		try (PreparedStatement cmdDetalhes = dbConnection.prepareStatement(sqlDetalhes);
				PreparedStatement cmdPagamento = dbConnection.prepareStatement(sqlPagamento)) {
			// Exclui os detalhes primeiro
			cmdDetalhes.setInt(1, pojo.getId());
			cmdDetalhes.executeUpdate();

			// Exclui o pagamento
			cmdPagamento.setInt(1, pojo.getId());
			int retorno = cmdPagamento.executeUpdate();

			sucesso = retorno > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			sucesso = false;
		}

		return sucesso;
	}

	@Override
	public boolean atualizar(RelatorioPagamento novo) {
		String sql = "UPDATE pagamento SET situacao = ?  WHERE id = ?";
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

	@Override
	public boolean atualizarAprovado(RelatorioPagamento novo) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean atualizarCancelado(RelatorioPagamento novo) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public RelatorioPagamento buscar(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public RelatorioPagamento buscar(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioPagamento> listarTodos() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioPagamento> buscarNome(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioPagamento> buscarCpfCnpj(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioPagamento> buscarNumero(String campo) {
		return null;
	}

	@Override
	public List<RelatorioPagamento> buscarOrcamentoAbertoNumero() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioPagamento> buscarOrcamentoAbertoPlaca() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioPagamento> buscarOrcamentoAbertoCliente() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioPagamento> buscarOrcamentoAbertoChassis() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioPagamento> buscarOrcamentoAbertoResponsavel() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioPagamento> buscarOrcamentoAbertoServico() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioPagamento> buscarOrcamentoAbertoNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioPagamento> buscarOrcamentoAbertoPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioPagamento> buscarOrcamentoAbertoCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioPagamento> buscarOrcamentoAbertoChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioPagamento> buscarOrcamentoAbertoResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioPagamento> buscarOrcamentoAbertoServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioPagamento> buscarOrcamentoAprovadoNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioPagamento> buscarOrcamentoAprovadoPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioPagamento> buscarOrcamentoAprovadoCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioPagamento> buscarOrcamentoAprovadoChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioPagamento> buscarOrcamentoAprovadoresponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioPagamento> buscarOrcamentoAprovadoServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioPagamento> buscarOrcamentoCanceladoNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioPagamento> buscarOrcamentoCanceladoPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioPagamento> buscarOrcamentoCanceladoCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioPagamento> buscarOrcamentoCanceladoChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioPagamento> buscarOrcamentoCanceladoResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioPagamento> buscarOrcamentoCanceladoServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioPagamento> buscarOsAbertaNumero() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioPagamento> buscarOsAbertaPlaca() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioPagamento> buscarOsAbertaCliente() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioPagamento> buscarOsAbertaChassis() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioPagamento> buscarOsAbertaResponsavel() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioPagamento> buscarOsAbertaServico() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioPagamento> buscarOsAbertaNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioPagamento> buscarOsAbertaPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioPagamento> buscarOsAbertaCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioPagamento> buscarOsAbertaChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioPagamento> buscarOsAbertaResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioPagamento> buscarOsAbertaServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioPagamento> buscarOsFechadaNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioPagamento> buscarOsFechadaPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioPagamento> buscarOsFechadaCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioPagamento> buscarOsFechadaChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioPagamento> buscarOsFechadaResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioPagamento> buscarOsFechadaServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioPagamento> buscarOsCanceladaNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioPagamento> buscarOsCanceladaPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioPagamento> buscarOsCanceladaCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioPagamento> buscarOsCanceladaChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioPagamento> buscarOsCanceladaResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioPagamento> buscarOsCanceladaServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioPagamento> buscarIdVeiculo(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioPagamento> buscarIdServico(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	public List<RelatorioPagamento> listarRelatorioPagamentos(String tipoPesquisa, String campoPesquisa,
			java.util.Date dataInicio, java.util.Date dataFim) {

		List<RelatorioPagamento> lista = new ArrayList<>();

		String sql = "SELECT p.id, p.tipo, p.observacoes, " + "p.valor_pago, p.valor_pendente, p.valor_total, "
				+ "DATE_FORMAT(p.data_fechamento_os, '%d/%m/%Y') AS dataFechamento, "
				+ "DATE_FORMAT(p.data_pagamento, '%d/%m/%Y') AS dataPagamento, "
				+ "p.ordem_servico_id, p.situacao, pe.nome " + "FROM pagamento AS p "
				+ "INNER JOIN ordem_servico AS o ON o.id = p.ordem_servico_id "
				+ "INNER JOIN Pessoa AS pe ON pe.id = o.pessoa_id " + "WHERE p.tipo_entrada = 'SERVICO' ";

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

		// Ordenação padronizada
		if ("Nome Cliente".equalsIgnoreCase(tipoPesquisa)) {
			sql += "ORDER BY pe.nome";
		} else if ("Tipo de Pagamento".equalsIgnoreCase(tipoPesquisa)) {
			sql += "ORDER BY p.tipo";
		} else {
			sql += "ORDER BY p.data_fechamento_os";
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
			while (rs.next()) {
				Integer id = rs.getInt("p.id");
				String tipo = rs.getString("p.tipo");
				String observacoes = rs.getString("p.observacoes");
				BigDecimal valorPago = rs.getBigDecimal("p.valor_pago");
				BigDecimal valorPendente = rs.getBigDecimal("p.valor_pendente");
				BigDecimal valorTotal = rs.getBigDecimal("p.valor_total");
				String dataOs = rs.getString("dataFechamento");
				String dataPagamento = rs.getString("dataPagamento");
				Integer os = rs.getInt("p.ordem_servico_id");
				String situacao = rs.getString("p.situacao");
				String nomeCliente = rs.getString("pe.nome");

				// Formatação dos valores
				NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
				String valorTotalFormatado = nf.format(valorTotal != null ? valorTotal : BigDecimal.ZERO);
				String valorPendenteFormatado = nf.format(valorPendente != null ? valorPendente : BigDecimal.ZERO);
				String valorPagoFormatado = nf.format(valorPago != null ? valorPago : BigDecimal.ZERO);

				RelatorioPagamento relatorio = new RelatorioPagamento(id, tipo, observacoes, valorPago, valorPendente,
						valorTotal, dataOs, dataPagamento, os, situacao, valorTotalFormatado, valorPendenteFormatado,
						valorPagoFormatado, nomeCliente);

				lista.add(relatorio);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return lista;
	}

	public Map<java.sql.Date, Integer> contarReceitasPorDia(java.util.Date dataInicial, java.util.Date dataFinal) {
		TreeMap<java.sql.Date, Integer> despesasPorDia = new TreeMap<>();

		String sql = "SELECT todas_datas.data, IFNULL(qtd_pagamentos.quantidadePagamentos, 0) AS quantidadePagamentos\r\n"
				+ "FROM (\r\n" + "    SELECT DATE_FORMAT(ADDDATE('" + dataInicial
				+ "', INTERVAL n - 1 DAY), '%Y-%m-%d') AS data\r\n" + "    FROM (\r\n" + "        SELECT n FROM (\r\n"
				+ "            SELECT 1 AS n UNION ALL SELECT 2 UNION ALL SELECT 3 UNION ALL\r\n"
				+ "            SELECT 4 UNION ALL SELECT 5 UNION ALL SELECT 6 UNION ALL\r\n"
				+ "            SELECT 7 UNION ALL SELECT 8 UNION ALL SELECT 9 UNION ALL\r\n"
				+ "            SELECT 10 UNION ALL SELECT 11 UNION ALL SELECT 12 UNION ALL\r\n"
				+ "            SELECT 13 UNION ALL SELECT 14 UNION ALL SELECT 15 UNION ALL\r\n"
				+ "            SELECT 16 UNION ALL SELECT 17 UNION ALL SELECT 18 UNION ALL\r\n"
				+ "            SELECT 19 UNION ALL SELECT 20 UNION ALL SELECT 21 UNION ALL\r\n"
				+ "            SELECT 22 UNION ALL SELECT 23 UNION ALL SELECT 24 UNION ALL\r\n"
				+ "            SELECT 25 UNION ALL SELECT 26 UNION ALL SELECT 27 UNION ALL\r\n"
				+ "            SELECT 28 UNION ALL SELECT 29 UNION ALL SELECT 30 UNION ALL\r\n"
				+ "            SELECT 31\r\n" + "        ) AS numbers\r\n" + "    ) AS dates\r\n"
				+ ") AS todas_datas\r\n" + "LEFT JOIN (\r\n"
				+ "    SELECT DATE_FORMAT(p.data_pagamento, '%Y-%m-%d') AS data_pagamento, COUNT(*) AS quantidadePagamentos\r\n"
				+ "    FROM pagamento p\r\n" + "    WHERE p.data_pagamento BETWEEN '" + dataInicial + "' AND '"
				+ dataFinal + "'\r\n" + "    GROUP BY p.data_pagamento\r\n"
				+ ") AS qtd_pagamentos ON todas_datas.data = qtd_pagamentos.data_pagamento ORDER BY todas_datas.data ASC";

		try (PreparedStatement cmd = dbConnection.prepareStatement(sql)) {
			// Define os parâmetros da consulta

			ResultSet rs = cmd.executeQuery();
			while (rs.next()) {
				int quantidadeDespesas = rs.getInt("quantidadePagamentos");
				java.sql.Date dataSql = rs.getDate("data");
				@SuppressWarnings("unused")
				java.util.Date data = new java.util.Date(dataSql.getTime());

				despesasPorDia.put(dataSql, quantidadeDespesas);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return despesasPorDia;
	}

	public BigDecimal getTotalRecebido(Date inicio, Date pagamento) {
		BigDecimal total = null;
		String sql = "SELECT COALESCE(SUM(valor),0) FROM pagamento WHERE data_fechamento_os BETWEEN '" + inicio
				+ "' AND '" + pagamento + "' AND situacao = 'PAGO' AND tipo_entrada = 'SERVICO'";

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			if (rs.next()) {
				total = rs.getBigDecimal("COALESCE(SUM(valor),0)");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return total;
	}

//	public BigDecimal getTotalReceber(Date inicio, Date pagamento) {
//		BigDecimal total = null;
//		String sql = "SELECT COALESCE(SUM(valor_restante),0) FROM pagamento WHERE data_fechamento_os BETWEEN '" + inicio
//				+ "' AND '" + pagamento + "' AND situacao = 'PENDENTE' AND tipo_entrada = 'SERVICO'";
//
//		try {
//			PreparedStatement cmd = dbConnection.prepareStatement(sql);
//			ResultSet rs = cmd.executeQuery();
//			if (rs.next()) {
//				total = rs.getBigDecimal("COALESCE(SUM(valor_restante),0)");
//			}
//		} catch (SQLException e) {
//			e.printStackTrace();
//		}
//
//		return total;
//	}
//
//	public BigDecimal getValorTotal(Date inicio, Date pagamento) {
//		BigDecimal total = null;
//		String sql = "SELECT COALESCE(SUM(valor),0) FROM pagamento WHERE data_fechamento_os BETWEEN '" + inicio
//				+ "' AND '" + pagamento + "' AND tipo_entrada = 'SERVICO'";
//
//		try {
//			PreparedStatement cmd = dbConnection.prepareStatement(sql);
//			ResultSet rs = cmd.executeQuery();
//			if (rs.next()) {
//				total = rs.getBigDecimal("COALESCE(SUM(valor),0)");
//			}
//		} catch (SQLException e) {
//			e.printStackTrace();
//		}
//
//		return total;
//	}
//
//	public BigDecimal getValorTotalReceberParcelado(Integer id) {
//		BigDecimal total = null;
//		String sql = "SELECT COALESCE(SUM(valor),0) FROM detalhes_pagamento WHERE pagamento_id = " + id + "";
//
//		try {
//			PreparedStatement cmd = dbConnection.prepareStatement(sql);
//			ResultSet rs = cmd.executeQuery();
//			if (rs.next()) {
//				total = rs.getBigDecimal("COALESCE(SUM(valor),0)");
//			}
//		} catch (SQLException e) {
//			e.printStackTrace();
//		}
//
//		return total;
//	}

	public BigDecimal somarRelatorioPagamentos(String tipoPesquisa, String campoPesquisa, java.util.Date dataInicio,
			java.util.Date dataFim, String colunaValor) {

		BigDecimal soma = BigDecimal.ZERO;

// Aqui usamos diretamente a coluna passada como parâmetro
		String sql = "SELECT COALESCE(SUM(p." + colunaValor + "), 0) AS total " + "FROM pagamento AS p "
				+ "INNER JOIN ordem_servico AS o ON o.id = p.ordem_servico_id "
				+ "INNER JOIN pessoa AS pe ON pe.id = o.pessoa_id " + "WHERE p.tipo_entrada = 'SERVICO' ";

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

	public BigDecimal getValorReceberParcelado(Integer detalheId) {
		BigDecimal total = null;
		String sql = "SELECT COALESCE(SUM(valor),0) FROM detalhes_pagamento WHERE id = " + detalheId + "";

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			if (rs.next()) {
				total = rs.getBigDecimal("COALESCE(SUM(valor),0)");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return total;
	}

	public BigDecimal getValorPagamento(Integer pagamentoId) {
		BigDecimal total = null;
		String sql = "SELECT COALESCE(SUM(valor),0) FROM pagamento WHERE id = " + pagamentoId + "";

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			if (rs.next()) {
				total = rs.getBigDecimal("COALESCE(SUM(valor),0)");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return total;
	}

}
