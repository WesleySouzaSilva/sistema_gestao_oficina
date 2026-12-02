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
import br.com.sistema.model.Despesa;
import br.com.sistema.model.RelatorioPecas;

public class DespesaDAO extends AbstractGenericDAO<Despesa> {

	public DespesaDAO(ConexaoLocal conexao) {
		super(conexao);
		// TODO Auto-generated constructor stub
	}

	@Override
	public boolean inserir(Despesa pojo) {
		String sql = "INSERT INTO despesas(tipo_despesa, descricao, valor, data, situacao) VALUES(?, ?, ?, ?, ?)";
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			cmd.setString(1, pojo.getTipoDespesa());
			cmd.setString(2, pojo.getDescricao());
			cmd.setBigDecimal(3, pojo.getValor());
			cmd.setDate(4, (Date) pojo.getData());
			cmd.setString(5, new String("PAGO"));
			int retorno = cmd.executeUpdate();
			if (retorno > 0) {
				// salva o id gerado pelo banco no próprio objeto
				pojo.setId(ultimoID("despesas"));
			}
			cmd.close();

			return retorno > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public boolean apagar(Despesa pojo) {
		String sql = "DELETE FROM despesas WHERE id = ?";
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			cmd.setInt(1, pojo.getId());

			int retorno = cmd.executeUpdate();
			if (retorno > 0) {
				// salva o id gerado pelo banco no próprio objeto
				pojo.setId(ultimoID("despesas"));
			}
			cmd.close();

			return retorno > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public boolean atualizar(Despesa novo) {
		String sql = "UPDATE despesas SET tipo_despesa = ?, descricao = ?, valor = ?, data = ?, situacao = ? WHERE id = ?";
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			cmd.setString(1, novo.getTipoDespesa());
			cmd.setString(2, novo.getDescricao());
			cmd.setBigDecimal(3, novo.getValor());
			cmd.setDate(4, (Date) novo.getData());
			cmd.setString(5, new String("PAGO"));
			cmd.setInt(6, novo.getId());

			int retorno = cmd.executeUpdate();
			if (retorno > 0) {
				// salva o id gerado pelo banco no próprio objeto
				novo.setId(ultimoID("despesas"));
			}
			cmd.close();

			return retorno > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public List<Despesa> listarTodos() {
		// TODO Auto-generated method stub
		return null;
	}

	public List<Despesa> listaTodosId(Integer id) {
		ArrayList<Despesa> lista = new ArrayList<>();
		String sql = "SELECT * FROM despesas WHERE id = " + id + "";
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			while (rs.next()) {
				int ids = rs.getInt("id");
				BigDecimal valor = rs.getBigDecimal("valor");
				String tipo = rs.getString("tipo_despesa");
				String descricao = rs.getString("descricao");

				Despesa despesas = new Despesa(ids, descricao, valor, null, tipo);
				lista.add(despesas);

			}

		} catch (Exception e) {
			// TODO: handle exception
		}
		return lista;
	}

	public List<Despesa> listaTodosPagamentosDespesa(java.util.Date dataInicial, java.util.Date dataFinal) {
		ArrayList<Despesa> lista = new ArrayList<>();
		String sql = "SELECT d.id, d.tipo_despesa, d.descricao, DATE_FORMAT(d.data, '%d/%m/%Y'), FORMAT(d.valor,2,'de_DE'), d.situacao FROM despesas AS d WHERE d.data BETWEEN '"
				+ dataInicial + "' AND '" + dataFinal + "' ORDER BY d.descricao";
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			while (rs.next()) {
				int id = rs.getInt("d.id");
				String dataFormatada = rs.getString("DATE_FORMAT(d.data, '%d/%m/%Y')");
				String valorFormatado = rs.getString("FORMAT(d.valor,2,'de_DE')");
				String situacao = rs.getString("d.situacao");
				String fornecedor = rs.getString("d.descricao");
				String tipoDespesa = rs.getString("d.tipo_despesa");

				Despesa despesas = new Despesa(id, fornecedor, dataFormatada, valorFormatado, situacao, tipoDespesa);
				lista.add(despesas);

			}

		} catch (Exception e) {
			// TODO: handle exception
		}
		return lista;
	}

	public List<Despesa> listaTodosPagamentosDespesaDescricao(java.util.Date dataInicial, java.util.Date dataFinal,
			String texto) {
		ArrayList<Despesa> lista = new ArrayList<>();
		String sql = "SELECT d.id, d.tipo_despesa, d.descricao, DATE_FORMAT(d.data, '%d/%m/%Y'), FORMAT(d.valor,2,'de_DE'), d.situacao FROM despesas AS d WHERE d.data BETWEEN '"
				+ dataInicial + "' AND '" + dataFinal + "' AND d.descricao LIKE '" + texto + "%' ORDER BY d.descricao";
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			while (rs.next()) {
				int id = rs.getInt("d.id");
				String dataFormatada = rs.getString("DATE_FORMAT(d.data, '%d/%m/%Y')");
				String valorFormatado = rs.getString("FORMAT(d.valor,2,'de_DE')");
				String situacao = rs.getString("d.situacao");
				String fornecedor = rs.getString("d.descricao");
				String tipoDespesa = rs.getString("d.tipo_despesa");

				Despesa despesas = new Despesa(id, fornecedor, dataFormatada, valorFormatado, situacao, tipoDespesa);
				lista.add(despesas);
			}

		} catch (Exception e) {
			// TODO: handle exception
		}
		return lista;
	}

	public List<Despesa> listaTodosPagamentosDespesaTipoDespesa(java.util.Date dataInicial, java.util.Date dataFinal) {
		ArrayList<Despesa> lista = new ArrayList<>();
		String sql = "SELECT d.id, d.tipo_despesa, d.descricao, DATE_FORMAT(d.data, '%d/%m/%Y'), FORMAT(d.valor,2,'de_DE'), d.situacao FROM despesas AS d WHERE d.data BETWEEN '"
				+ dataInicial + "' AND '" + dataFinal + "' ORDER BY d.tipo_despesa";
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			while (rs.next()) {
				int id = rs.getInt("d.id");
				String dataFormatada = rs.getString("DATE_FORMAT(d.data, '%d/%m/%Y')");
				String valorFormatado = rs.getString("FORMAT(d.valor,2,'de_DE')");
				String situacao = rs.getString("d.situacao");
				String fornecedor = rs.getString("d.descricao");
				String tipoDespesa = rs.getString("d.tipo_despesa");

				Despesa despesas = new Despesa(id, fornecedor, dataFormatada, valorFormatado, situacao, tipoDespesa);
				lista.add(despesas);

			}

		} catch (Exception e) {
			// TODO: handle exception
		}
		return lista;
	}

	public List<Despesa> listaTodosPagamentosDespesaTipoDespesa(java.util.Date dataInicial, java.util.Date dataFinal,
			String texto) {
		ArrayList<Despesa> lista = new ArrayList<>();
		String sql = "SELECT d.id, d.tipo_despesa, d.descricao, DATE_FORMAT(d.data, '%d/%m/%Y'), FORMAT(d.valor,2,'de_DE'), d.situacao FROM despesas AS d WHERE d.data BETWEEN '"
				+ dataInicial + "' AND '" + dataFinal + "' AND d.tipo_despesa LIKE '" + texto
				+ "%' ORDER BY d.tipo_despesa";
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			while (rs.next()) {
				int id = rs.getInt("d.id");
				String dataFormatada = rs.getString("DATE_FORMAT(d.data, '%d/%m/%Y')");
				String valorFormatado = rs.getString("FORMAT(d.valor,2,'de_DE')");
				String situacao = rs.getString("d.situacao");
				String fornecedor = rs.getString("d.descricao");
				String tipoDespesa = rs.getString("d.tipo_despesa");

				Despesa despesas = new Despesa(id, fornecedor, dataFormatada, valorFormatado, situacao, tipoDespesa);
				lista.add(despesas);

			}

		} catch (Exception e) {
			// TODO: handle exception
		}
		return lista;
	}

	public BigDecimal getTotalDespesa(java.util.Date dataInicial, java.util.Date dataFinal, String campo,
			String valorCampo) {
		BigDecimal total = null;
		String sql = "SELECT COALESCE(SUM(valor),0) FROM despesas WHERE data BETWEEN '" + dataInicial + "' AND '"
				+ dataFinal + "' AND " + campo + " LIKE '" + valorCampo + "%'";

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

	public BigDecimal getTotalDespesa(java.util.Date dataInicial, java.util.Date dataFinal) {
		BigDecimal total = null;
		String sql = "SELECT COALESCE(SUM(valor),0) FROM despesas WHERE data BETWEEN '" + dataInicial + "' AND '"
				+ dataFinal + "'";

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

	public BigDecimal getTotalDespesa(java.util.Date dataInicial, java.util.Date dataFinal, String tipoDespesa,
			String campo, String valorCampo) {
		BigDecimal total = null;
		String sql = "SELECT COALESCE(SUM(valor),0) FROM despesas WHERE data BETWEEN '" + dataInicial + "' AND '"
				+ dataFinal + "' AND tipo_despesa = '" + tipoDespesa + "' AND " + campo + " LIKE '" + valorCampo + "%'";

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

	@Override
	public boolean atualizarAprovado(Despesa novo) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean atualizarCancelado(Despesa novo) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public Despesa buscar(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Despesa buscar(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Despesa> buscarNome(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Despesa> buscarCpfCnpj(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Despesa> buscarNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Despesa> buscarOrcamentoAbertoNumero() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Despesa> buscarOrcamentoAbertoPlaca() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Despesa> buscarOrcamentoAbertoCliente() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Despesa> buscarOrcamentoAbertoChassis() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Despesa> buscarOrcamentoAbertoResponsavel() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Despesa> buscarOrcamentoAbertoServico() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Despesa> buscarOrcamentoAbertoNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Despesa> buscarOrcamentoAbertoPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Despesa> buscarOrcamentoAbertoCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Despesa> buscarOrcamentoAbertoChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Despesa> buscarOrcamentoAbertoResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Despesa> buscarOrcamentoAbertoServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Despesa> buscarOrcamentoAprovadoNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Despesa> buscarOrcamentoAprovadoPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Despesa> buscarOrcamentoAprovadoCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Despesa> buscarOrcamentoAprovadoChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Despesa> buscarOrcamentoAprovadoresponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Despesa> buscarOrcamentoAprovadoServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Despesa> buscarOrcamentoCanceladoNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Despesa> buscarOrcamentoCanceladoPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Despesa> buscarOrcamentoCanceladoCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Despesa> buscarOrcamentoCanceladoChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Despesa> buscarOrcamentoCanceladoResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Despesa> buscarOrcamentoCanceladoServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Despesa> buscarOsAbertaNumero() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Despesa> buscarOsAbertaPlaca() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Despesa> buscarOsAbertaCliente() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Despesa> buscarOsAbertaChassis() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Despesa> buscarOsAbertaResponsavel() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Despesa> buscarOsAbertaServico() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Despesa> buscarOsAbertaNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Despesa> buscarOsAbertaPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Despesa> buscarOsAbertaCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Despesa> buscarOsAbertaChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Despesa> buscarOsAbertaResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Despesa> buscarOsAbertaServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Despesa> buscarOsFechadaNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Despesa> buscarOsFechadaPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Despesa> buscarOsFechadaCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Despesa> buscarOsFechadaChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Despesa> buscarOsFechadaResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Despesa> buscarOsFechadaServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Despesa> buscarOsCanceladaNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Despesa> buscarOsCanceladaPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Despesa> buscarOsCanceladaCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Despesa> buscarOsCanceladaChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Despesa> buscarOsCanceladaResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Despesa> buscarOsCanceladaServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Despesa> buscarIdVeiculo(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Despesa> buscarIdServico(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	public BigDecimal getValorDespesasTotal(java.util.Date dataInicial, java.util.Date dataFinal) {
		BigDecimal valor = null;
		String sql = "SELECT COALESCE(SUM(valor),0) FROM despesas WHERE data BETWEEN '" + dataInicial + "' AND '"
				+ dataFinal + "'";
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			if (rs.next()) {
				valor = rs.getBigDecimal("COALESCE(SUM(valor),0)");
			}
		} catch (Exception e) {
		}
		return valor;
	}

	public BigDecimal getValorPagamentoTotal(java.util.Date dataInicial, java.util.Date dataFinal) {
		BigDecimal valor = null;
		String sql = "SELECT COALESCE(SUM(valor),0) FROM pagamento WHERE data_fechamento_os BETWEEN '" + dataInicial
				+ "' AND '" + dataFinal + "'";
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			if (rs.next()) {
				valor = rs.getBigDecimal("COALESCE(SUM(valor),0)");
			}
		} catch (Exception e) {
		}
		return valor;
	}

	public Date getDataContasPagarPorId(Integer id) {
		String sql = "SELECT * FROM despesas WHERE id = " + id + "";
		Date valor = null;
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			if (rs.next()) {
				valor = rs.getDate("data");
			}
		} catch (Exception e) {
		}
		return valor;
	}

	public BigDecimal getTotalPecas(java.util.Date dataInicial, java.util.Date dataFinal) {
		BigDecimal total = null;
		String sql = "SELECT COALESCE(SUM(p.valor_total),0) FROM pecas AS p, ordem_servico AS o WHERE o.data_prometida BETWEEN '"
				+ dataInicial + "' AND '" + dataFinal + "' AND o.status = 'Fechada' AND o.id = p.ordem_servico_id";

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			if (rs.next()) {
				total = rs.getBigDecimal("COALESCE(SUM(p.valor_total),0)");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return total;
	}

	public List<RelatorioPecas> listaTodos(java.util.Date dataInicial, java.util.Date dataFinal) {
		ArrayList<RelatorioPecas> lista = new ArrayList<>();
		String sql = "SELECT p.id, p.nome, p.quantidade, FORMAT(p.valor_unitario,2,'de_DE'), FORMAT(p.valor_total,2,'de_DE'), p.ordem_servico_id FROM pecas AS p, ordem_servico AS o WHERE o.data_prometida BETWEEN '"
				+ dataInicial + "' AND '" + dataFinal + "' AND o.id = p.ordem_servico_id AND o.status = 'Fechada'";
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			while (rs.next()) {
				String descricao = rs.getString("p.nome");
				String qtde = rs.getString("p.quantidade");
				String valorUnitario = rs.getString("FORMAT(p.valor_unitario,2,'de_DE')");
				String valortotal = rs.getString("FORMAT(p.valor_total,2,'de_DE')");
				String ordemServico = rs.getString("p.ordem_servico_id");

				RelatorioPecas RelatorioPecas = new RelatorioPecas(descricao, qtde, valorUnitario, valortotal,
						ordemServico, null, null, null);
				lista.add(RelatorioPecas);

			}

		} catch (Exception e) {
			// TODO: handle exception
		}
		return lista;
	}
	
	public BigDecimal getTotalDespesaComissoes(java.util.Date dataInicial, java.util.Date dataFinal) {
		BigDecimal total = null;
		String sql = "SELECT COALESCE(SUM(valor_pagamento),0) FROM comissoes WHERE data_pagamento BETWEEN '"
				+ dataInicial + "' AND '" + dataFinal + "'";

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			if (rs.next()) {
				total = rs.getBigDecimal("COALESCE(SUM(valor_pagamento),0)");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return total;
	}

	public BigDecimal getTotalDespesaTipo(java.util.Date dataInicial, java.util.Date dataFinal, String tipo) {
		BigDecimal total = null;
		String sql = "SELECT COALESCE(SUM(valor),0) FROM despesas WHERE data BETWEEN '" + dataInicial + "' AND '"
				+ dataFinal + "' AND tipo_despesa = '" + tipo + "'";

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
	
	public BigDecimal getCountMediaDespesas(java.util.Date dataInicial, java.util.Date dataFinal) {
		BigDecimal valor = null;
		String sql = "SELECT COUNT(valor) FROM despesas WHERE data BETWEEN '" + dataInicial + "' AND '" + dataFinal
				+ "'";
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			if (rs.next()) {
				valor = rs.getBigDecimal("COUNT(valor)");
			}
		} catch (Exception e) {
		}
		return valor;
	}
	
	public BigDecimal getQtdeCompras(java.util.Date dataInicial, java.util.Date dataFinal) {
		BigDecimal valor = null;
		String sql = "SELECT COUNT(valor) FROM despesas WHERE data_emissao BETWEEN '" + dataInicial + "' AND '"
				+ dataFinal + "' AND tipo_despesa = 'DESPESA COMPRA PECAS'";
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			if (rs.next()) {
				valor = rs.getBigDecimal("COUNT(valor)");
			}
		} catch (Exception e) {
		}
		return valor;
	}

}
