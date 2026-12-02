package br.com.sistema.model.dao;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.com.sistema.conexao.AbstractGenericDAO;
import br.com.sistema.conexao.ConexaoLocal;
import br.com.sistema.model.DetalhesPagamento;

public class DetalhesPagamentoDAO extends AbstractGenericDAO<DetalhesPagamento> {

	public DetalhesPagamentoDAO(ConexaoLocal conexao) {
		super(conexao);
		// TODO Auto-generated constructor stub
	}

	@Override
	public boolean inserir(DetalhesPagamento pojo) {
		String sql = "INSERT INTO detalhes_pagamento(tipo, valor, data_pagamento,pagamento_id) VALUES (?, ?, ?, ?)";
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			cmd.setString(1, pojo.getTipo());
			cmd.setBigDecimal(2, pojo.getValor());
			cmd.setDate(3, (Date) pojo.getData());
			cmd.setInt(4, pojo.getPagamento().getId());
			int retorno = cmd.executeUpdate();
			if (retorno > 0) {
				// salva o id gerado pelo banco no próprio objeto
				pojo.setId(ultimoID("detalhes_pagamento"));
			}
			cmd.close();

			return retorno > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public boolean apagar(DetalhesPagamento pojo) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean atualizar(DetalhesPagamento novo) {
		String sql = "UPDATE SET situacao = ? FROM pagamento WHERE id = ?";
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			cmd.setString(1, novo.getPagamento().getSituacao());
			cmd.setInt(2, novo.getPagamento().getId());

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

	public BigDecimal getTotalPagamentoSituacao(Integer id, String situacao) {
		BigDecimal total = null;
		String sql = "SELECT COALESCE((SELECT valor FROM pagamento WHERE id = " + id + " AND situacao = '" + situacao
				+ "'), 0) AS valor_pago";

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			if (rs.next()) {
				total = rs.getBigDecimal("valor_pago");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return total;
	}

	public BigDecimal buscarValor(Integer idDetalhe) throws SQLException {
		String sql = "SELECT valor FROM detalhes_pagamento WHERE id = ?";
		try (PreparedStatement ps = dbConnection.prepareStatement(sql)) {
			ps.setInt(1, idDetalhe);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					return rs.getBigDecimal("valor");
				}
			}
		}
		return null;
	}
	
	public boolean excluir(Integer idDetalhe) throws SQLException {
	    String sql = "DELETE FROM detalhes_pagamento WHERE id = ?";
	    try (PreparedStatement ps = dbConnection.prepareStatement(sql)) {
	        ps.setInt(1, idDetalhe);
	        return ps.executeUpdate() > 0;
	    }
	}

	// Atualizar valor
	public boolean atualizarValor(BigDecimal valor, Integer idDetalhe) throws SQLException {
		String sql = "UPDATE detalhes_pagamento SET valor = ? WHERE id = ?";
		try (PreparedStatement ps = dbConnection.prepareStatement(sql)) {
			ps.setBigDecimal(1, valor);
			ps.setInt(2, idDetalhe);
			return ps.executeUpdate() > 0;
		}
	}
	
	public BigDecimal buscarValorPorId(Integer idDetalhe) throws SQLException {
	    String sql = "SELECT valor FROM detalhes_pagamento WHERE id = ?";
	    try (PreparedStatement ps = dbConnection.prepareStatement(sql)) {
	        ps.setInt(1, idDetalhe);
	        try (ResultSet rs = ps.executeQuery()) {
	            if (rs.next()) {
	                return rs.getBigDecimal("valor");
	            }
	        }
	    }
	    return BigDecimal.ZERO;
	}

	@Override
	public boolean atualizarAprovado(DetalhesPagamento novo) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean atualizarCancelado(DetalhesPagamento novo) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public DetalhesPagamento buscar(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public DetalhesPagamento buscar(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DetalhesPagamento> listarTodos() {
		// TODO Auto-generated method stub
		return null;
	}

	public List<DetalhesPagamento> listarTodos(Integer id) {
		DetalhesPagamento detalhesPagamento = null;
		ArrayList<DetalhesPagamento> lista = new ArrayList<>();
		String sql = "SELECT dp.id, dp.tipo, dp.valor, DATE_FORMAT(dp.data_pagamento, '%d/%m/%Y') FROM detalhes_pagamento AS dp WHERE dp.pagamento_id = "
				+ id + "";
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			while (rs.next()) {
				Integer ids = rs.getInt("dp.id");
				String tipo = rs.getString("dp.tipo");
				BigDecimal valor = rs.getBigDecimal("dp.valor");
				String dataFormatada = rs.getString("DATE_FORMAT(dp.data_pagamento, '%d/%m/%Y')");

				detalhesPagamento = new DetalhesPagamento(ids, tipo, valor, null, dataFormatada, null);
				lista.add(detalhesPagamento);

			}

		} catch (Exception e) {
			// TODO: handle exception
		}
		return lista;
	}

	@Override
	public List<DetalhesPagamento> buscarNome(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DetalhesPagamento> buscarCpfCnpj(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DetalhesPagamento> buscarNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DetalhesPagamento> buscarOrcamentoAbertoNumero() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DetalhesPagamento> buscarOrcamentoAbertoPlaca() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DetalhesPagamento> buscarOrcamentoAbertoCliente() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DetalhesPagamento> buscarOrcamentoAbertoChassis() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DetalhesPagamento> buscarOrcamentoAbertoResponsavel() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DetalhesPagamento> buscarOrcamentoAbertoServico() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DetalhesPagamento> buscarOrcamentoAbertoNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DetalhesPagamento> buscarOrcamentoAbertoPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DetalhesPagamento> buscarOrcamentoAbertoCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DetalhesPagamento> buscarOrcamentoAbertoChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DetalhesPagamento> buscarOrcamentoAbertoResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DetalhesPagamento> buscarOrcamentoAbertoServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DetalhesPagamento> buscarOrcamentoAprovadoNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DetalhesPagamento> buscarOrcamentoAprovadoPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DetalhesPagamento> buscarOrcamentoAprovadoCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DetalhesPagamento> buscarOrcamentoAprovadoChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DetalhesPagamento> buscarOrcamentoAprovadoresponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DetalhesPagamento> buscarOrcamentoAprovadoServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DetalhesPagamento> buscarOrcamentoCanceladoNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DetalhesPagamento> buscarOrcamentoCanceladoPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DetalhesPagamento> buscarOrcamentoCanceladoCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DetalhesPagamento> buscarOrcamentoCanceladoChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DetalhesPagamento> buscarOrcamentoCanceladoResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DetalhesPagamento> buscarOrcamentoCanceladoServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DetalhesPagamento> buscarOsAbertaNumero() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DetalhesPagamento> buscarOsAbertaPlaca() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DetalhesPagamento> buscarOsAbertaCliente() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DetalhesPagamento> buscarOsAbertaChassis() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DetalhesPagamento> buscarOsAbertaResponsavel() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DetalhesPagamento> buscarOsAbertaServico() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DetalhesPagamento> buscarOsAbertaNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DetalhesPagamento> buscarOsAbertaPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DetalhesPagamento> buscarOsAbertaCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DetalhesPagamento> buscarOsAbertaChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DetalhesPagamento> buscarOsAbertaResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DetalhesPagamento> buscarOsAbertaServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DetalhesPagamento> buscarOsFechadaNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DetalhesPagamento> buscarOsFechadaPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DetalhesPagamento> buscarOsFechadaCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DetalhesPagamento> buscarOsFechadaChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DetalhesPagamento> buscarOsFechadaResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DetalhesPagamento> buscarOsFechadaServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DetalhesPagamento> buscarOsCanceladaNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DetalhesPagamento> buscarOsCanceladaPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DetalhesPagamento> buscarOsCanceladaCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DetalhesPagamento> buscarOsCanceladaChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DetalhesPagamento> buscarOsCanceladaResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DetalhesPagamento> buscarOsCanceladaServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DetalhesPagamento> buscarIdVeiculo(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DetalhesPagamento> buscarIdServico(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	public List<DetalhesPagamento> buscarIdPagamento(Integer id) {
		String sql = "SELECT d.id, d.tipo, d.valor, DATE_FORMAT(d.data_pagamento, '%d/%m/%Y') FROM detalhes_pagamento AS d WHERE d.pagamento_id = "
				+ id + "";
		ArrayList<DetalhesPagamento> lista = new ArrayList<>();
		DetalhesPagamento detalhes = null;
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				Integer ids = rs.getInt("d.id");
				String tipo = rs.getString("d.tipo");
				BigDecimal valor = rs.getBigDecimal("d.valor");
				String data = rs.getString("DATE_FORMAT(d.data_pagamento, '%d/%m/%Y')");

				detalhes = new DetalhesPagamento(ids, tipo, valor, null, data, null);
				lista.add(detalhes);

			}
		} catch (Exception e) {
			// TODO: handle exception
		}
		return lista;
	}

	public BigDecimal getTotal(Integer id) {
		BigDecimal total = BigDecimal.ZERO;
		String sql = "SELECT COALESCE(SUM(valor),0) FROM detalhes_pagamento WHERE pagamento_id = ?";

		try (PreparedStatement cmd = dbConnection.prepareStatement(sql)) {
			cmd.setInt(1, id);
			ResultSet rs = cmd.executeQuery();
			if (rs.next()) {
				total = rs.getBigDecimal(1);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return total;
	}

	public BigDecimal getTotalRecebido(Integer id) {
		BigDecimal total = BigDecimal.ZERO;
		String sql = "SELECT COALESCE(SUM(valor),0) FROM detalhes_pagamento WHERE pagamento_id = ?";

		try (PreparedStatement cmd = dbConnection.prepareStatement(sql)) {
			cmd.setInt(1, id);
			ResultSet rs = cmd.executeQuery();
			if (rs.next()) {
				total = rs.getBigDecimal(1);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return total;
	}

	public BigDecimal getTotalReceber(Integer id) {
		BigDecimal total = BigDecimal.ZERO;
		String sql = "SELECT COALESCE(SUM(valor),0) FROM pagamento WHERE id = ?";

		try (PreparedStatement cmd = dbConnection.prepareStatement(sql)) {
			cmd.setInt(1, id);
			ResultSet rs = cmd.executeQuery();
			if (rs.next()) {
				total = rs.getBigDecimal(1);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return total;
	}

	public BigDecimal getTotalPagamentoReceber(Integer id) {
		BigDecimal total = BigDecimal.ZERO;
		String sql = "SELECT * FROM pagamento WHERE id = ?";

		try (PreparedStatement cmd = dbConnection.prepareStatement(sql)) {
			cmd.setInt(1, id);
			ResultSet rs = cmd.executeQuery();
			if (rs.next()) {
				total = rs.getBigDecimal("valor_pendente");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return total;
	}
	
	public BigDecimal getTotalPagamento(Integer pagamentoId, String coluna) {
		BigDecimal total = BigDecimal.ZERO;
		String sql = "SELECT * FROM pagamento WHERE id = ?";

		try (PreparedStatement cmd = dbConnection.prepareStatement(sql)) {
			cmd.setInt(1, pagamentoId);
			ResultSet rs = cmd.executeQuery();
			if (rs.next()) {
				total = rs.getBigDecimal(coluna);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return total;
	}
}
