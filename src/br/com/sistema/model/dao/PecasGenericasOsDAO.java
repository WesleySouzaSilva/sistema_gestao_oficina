package br.com.sistema.model.dao;

import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.com.sistema.conexao.AbstractGenericDAO;
import br.com.sistema.conexao.ConexaoLocal;
import br.com.sistema.model.PecasGenericas;

public class PecasGenericasOsDAO extends AbstractGenericDAO<PecasGenericas>{

	public PecasGenericasOsDAO(ConexaoLocal conexao) {
		super(conexao);
		// TODO Auto-generated constructor stub
	}

	@Override
	public boolean inserir(PecasGenericas pojo) {
		String sql = "INSERT INTO pecas_genericas(nome, quantidade, valor_unitario, valor_total ,ordem_servico_id) VALUES(?, ?, ?, ?, ?)";
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			cmd.setString(1, pojo.getProduto());
			cmd.setInt(2, pojo.getQuantidade());
			cmd.setBigDecimal(3, pojo.getValorUnitario());
			cmd.setBigDecimal(4, pojo.getValorTotal());
			cmd.setInt(5, pojo.getOrdemServico().getId());

			int retorno = cmd.executeUpdate();
			if (retorno > 0) {
				// salva o id gerado pelo banco no próprio objeto
				pojo.setId(ultimoID("pecas_genericas"));
			}
			cmd.close();

			return retorno > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public boolean apagar(PecasGenericas pojo) {
		String sql = "DELETE FROM pecas_genericas ";

		try {

			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			int retorno = cmd.executeUpdate();
			cmd.close();
			return retorno > 0;

		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}
	
	public boolean apagarSelecionado(PecasGenericas pojo) {
		String sql = "DELETE FROM pecas_genericas WHERE id =?";

		try {

			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			cmd.setInt(1, pojo.getId());
			int retorno = cmd.executeUpdate();
			cmd.close();
			return retorno > 0;

		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}
	
	public boolean apagarTodos(PecasGenericas pojo) {
		String sql = "DELETE FROM pecas_genericas WHERE ordem_servico_id =?";

		try {

			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			cmd.setInt(1, pojo.getOrdemServico().getId());
			int retorno = cmd.executeUpdate();
			cmd.close();
			return retorno > 0;

		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public boolean atualizar(PecasGenericas novo) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean atualizarAprovado(PecasGenericas novo) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean atualizarCancelado(PecasGenericas novo) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public PecasGenericas buscar(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public PecasGenericas buscar(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PecasGenericas> listarTodos() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PecasGenericas> buscarNome(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PecasGenericas> buscarCpfCnpj(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PecasGenericas> buscarNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PecasGenericas> buscarOrcamentoAbertoNumero() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PecasGenericas> buscarOrcamentoAbertoPlaca() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PecasGenericas> buscarOrcamentoAbertoCliente() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PecasGenericas> buscarOrcamentoAbertoChassis() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PecasGenericas> buscarOrcamentoAbertoResponsavel() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PecasGenericas> buscarOrcamentoAbertoServico() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PecasGenericas> buscarOrcamentoAbertoNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PecasGenericas> buscarOrcamentoAbertoPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PecasGenericas> buscarOrcamentoAbertoCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PecasGenericas> buscarOrcamentoAbertoChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PecasGenericas> buscarOrcamentoAbertoResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PecasGenericas> buscarOrcamentoAbertoServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PecasGenericas> buscarOrcamentoAprovadoNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PecasGenericas> buscarOrcamentoAprovadoPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PecasGenericas> buscarOrcamentoAprovadoCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PecasGenericas> buscarOrcamentoAprovadoChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PecasGenericas> buscarOrcamentoAprovadoresponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PecasGenericas> buscarOrcamentoAprovadoServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PecasGenericas> buscarOrcamentoCanceladoNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PecasGenericas> buscarOrcamentoCanceladoPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PecasGenericas> buscarOrcamentoCanceladoCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PecasGenericas> buscarOrcamentoCanceladoChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PecasGenericas> buscarOrcamentoCanceladoResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PecasGenericas> buscarOrcamentoCanceladoServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PecasGenericas> buscarOsAbertaNumero() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PecasGenericas> buscarOsAbertaPlaca() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PecasGenericas> buscarOsAbertaCliente() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PecasGenericas> buscarOsAbertaChassis() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PecasGenericas> buscarOsAbertaResponsavel() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PecasGenericas> buscarOsAbertaServico() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PecasGenericas> buscarOsAbertaNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PecasGenericas> buscarOsAbertaPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PecasGenericas> buscarOsAbertaCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PecasGenericas> buscarOsAbertaChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PecasGenericas> buscarOsAbertaResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PecasGenericas> buscarOsAbertaServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PecasGenericas> buscarOsFechadaNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PecasGenericas> buscarOsFechadaPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PecasGenericas> buscarOsFechadaCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PecasGenericas> buscarOsFechadaChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PecasGenericas> buscarOsFechadaResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PecasGenericas> buscarOsFechadaServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PecasGenericas> buscarOsCanceladaNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PecasGenericas> buscarOsCanceladaPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PecasGenericas> buscarOsCanceladaCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PecasGenericas> buscarOsCanceladaChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PecasGenericas> buscarOsCanceladaResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PecasGenericas> buscarOsCanceladaServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PecasGenericas> buscarIdVeiculo(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PecasGenericas> buscarIdServico(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}
	
	public List<PecasGenericas> buscarIdPecas(Integer id) {
		String sql = "SELECT * FROM pecas_genericas WHERE ordem_servico_id = " + id + " ";

		List<PecasGenericas> lista = new ArrayList<>();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			while (rs.next()) {
				int id1 = rs.getInt("id");
				String nome = rs.getString("nome");
				int quantidade = rs.getInt("quantidade");
				BigDecimal valorUni = rs.getBigDecimal("valor_unitario");
				BigDecimal valorTotal = rs.getBigDecimal("valor_total");
				PecasGenericas peca = new PecasGenericas(id1, nome, quantidade, valorUni, valorTotal, null, null);
				lista.add(peca);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return lista;
	}

	public BigDecimal getTotalPedido(Integer id) {
		BigDecimal total = null;
		String sql = "SELECT SUM(valor_total) FROM pecas_genericas WHERE ordem_servico_id = ?";

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			cmd.setInt(1, id);
			ResultSet rs = cmd.executeQuery();
			if (rs.next()) {
				total = rs.getBigDecimal("SUM(valor_total)");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return total;
	}


}
