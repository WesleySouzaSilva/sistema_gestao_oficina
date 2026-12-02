package br.com.sistema.model.dao;

import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import br.com.sistema.conexao.AbstractGenericDAO;
import br.com.sistema.conexao.ConexaoLocal;
import br.com.sistema.model.RelatorioServico;

public class RelatorioServicoDAO extends AbstractGenericDAO<RelatorioServico> {

	public RelatorioServicoDAO(ConexaoLocal conexao) {
		super(conexao);
		// TODO Auto-generated constructor stub
	}

	@Override
	public boolean inserir(RelatorioServico pojo) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean apagar(RelatorioServico pojo) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean atualizar(RelatorioServico novo) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean atualizarAprovado(RelatorioServico novo) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean atualizarCancelado(RelatorioServico novo) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public RelatorioServico buscar(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public RelatorioServico buscar(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioServico> listarTodos() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioServico> buscarNome(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioServico> buscarCpfCnpj(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioServico> buscarNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioServico> buscarOrcamentoAbertoNumero() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioServico> buscarOrcamentoAbertoPlaca() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioServico> buscarOrcamentoAbertoCliente() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioServico> buscarOrcamentoAbertoChassis() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioServico> buscarOrcamentoAbertoResponsavel() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioServico> buscarOrcamentoAbertoServico() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioServico> buscarOrcamentoAbertoNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioServico> buscarOrcamentoAbertoPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioServico> buscarOrcamentoAbertoCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioServico> buscarOrcamentoAbertoChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioServico> buscarOrcamentoAbertoResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioServico> buscarOrcamentoAbertoServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioServico> buscarOrcamentoAprovadoNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioServico> buscarOrcamentoAprovadoPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioServico> buscarOrcamentoAprovadoCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioServico> buscarOrcamentoAprovadoChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioServico> buscarOrcamentoAprovadoresponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioServico> buscarOrcamentoAprovadoServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioServico> buscarOrcamentoCanceladoNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioServico> buscarOrcamentoCanceladoPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioServico> buscarOrcamentoCanceladoCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioServico> buscarOrcamentoCanceladoChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioServico> buscarOrcamentoCanceladoResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioServico> buscarOrcamentoCanceladoServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioServico> buscarOsAbertaNumero() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioServico> buscarOsAbertaPlaca() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioServico> buscarOsAbertaCliente() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioServico> buscarOsAbertaChassis() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioServico> buscarOsAbertaResponsavel() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioServico> buscarOsAbertaServico() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioServico> buscarOsAbertaNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioServico> buscarOsAbertaPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioServico> buscarOsAbertaCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioServico> buscarOsAbertaChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioServico> buscarOsAbertaResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioServico> buscarOsAbertaServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioServico> buscarOsFechadaNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioServico> buscarOsFechadaPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioServico> buscarOsFechadaCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioServico> buscarOsFechadaChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioServico> buscarOsFechadaResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioServico> buscarOsFechadaServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioServico> buscarOsCanceladaNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioServico> buscarOsCanceladaPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioServico> buscarOsCanceladaCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioServico> buscarOsCanceladaChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioServico> buscarOsCanceladaResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioServico> buscarOsCanceladaServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioServico> buscarIdVeiculo(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RelatorioServico> buscarIdServico(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	public List<RelatorioServico> listaRelatorioServico(java.util.Date inicio, java.util.Date fechada,
			String funcionario) {

		String sql = "SELECT s.funcionario, o.servico, s.valor, o.id, o.veiculo_id, v.id, v.modelo, v.placa,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, servico AS s, Veiculo AS v WHERE o.data_entrada BETWEEN '"
				+ inicio + "' AND '" + fechada
				+ "' AND s.ordem_servico_id = o.id AND o.status = 'Fechada' AND v.id = o.veiculo_id AND s.funcionario = '"
				+ funcionario + "'";
		ArrayList<RelatorioServico> lista = new ArrayList<>();
		RelatorioServico relatorio = null;
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String id = rs.getString("o.id");
				String funcionarios = rs.getString("s.funcionario");
				String servico = rs.getString("o.servico");
				String valor = rs.getString("s.valor");
				String dataEntrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String dataPrometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");
				String nomeVeiculo = rs.getString("v.modelo");
				String placaVeiculo = rs.getString("v.placa");

				relatorio = new RelatorioServico(funcionarios, servico, valor, id, dataEntrada, dataPrometida,
						nomeVeiculo, placaVeiculo, null, null, null);
				lista.add(relatorio);
			}

		} catch (Exception e) {
			// TODO: handle exception
		}

		return lista;
	}

	public BigDecimal getValorTotalServico(java.util.Date inicio, java.util.Date fechada, String funcionario) {
		String sql = "SELECT COALESCE(SUM(s.valor),0) AS total " + "FROM servico AS s "
				+ "JOIN ordem_servico AS o ON o.id = s.ordem_servico_id " + "WHERE o.data_entrada BETWEEN ? AND ? "
				+ "AND o.status = 'Fechada' " + "AND s.funcionario = ?";

		BigDecimal valor = BigDecimal.ZERO;

		try (PreparedStatement cmd = dbConnection.prepareStatement(sql)) {
			cmd.setDate(1, new java.sql.Date(inicio.getTime()));
			cmd.setDate(2, new java.sql.Date(fechada.getTime()));
			cmd.setString(3, funcionario);

			ResultSet rs = cmd.executeQuery();
			if (rs.next()) {
				valor = rs.getBigDecimal("total"); // usa o alias definido
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return valor;
	}

	public BigDecimal getValorTotalServico(Date dataInicial, Date dataFinal) {
		BigDecimal valor = null;
		String sql = "SELECT COALESCE(SUM(s.valor),0) FROM servico AS s, ordem_servico AS o WHERE o.data_prometida BETWEEN '"
				+ dataInicial + "' AND '" + dataFinal + "' AND o.id = s.ordem_servico_id";
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			if (rs.next()) {
				valor = rs.getBigDecimal("COALESCE(SUM(s.valor),0)");
			}
		} catch (Exception e) {
		}
		return valor;
	}

	public BigDecimal getValorTotalVendaPecas(Date dataInicial, Date dataFinal) {
		BigDecimal valor = null;
		String sql = "SELECT COALESCE(SUM(p.valor_total),0) FROM pecas AS p, ordem_servico AS o WHERE o.data_prometida BETWEEN '"
				+ dataInicial + "' AND '" + dataFinal + "' AND o.id = p.ordem_servico_id";
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			if (rs.next()) {
				valor = rs.getBigDecimal("COALESCE(SUM(p.valor_total),0)");
			}
		} catch (Exception e) {
		}
		return valor;
	}

}
