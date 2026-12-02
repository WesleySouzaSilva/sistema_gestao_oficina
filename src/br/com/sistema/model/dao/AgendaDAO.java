package br.com.sistema.model.dao;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.com.sistema.conexao.AbstractGenericDAO;
import br.com.sistema.conexao.ConexaoLocal;
import br.com.sistema.model.Agenda;

public class AgendaDAO extends AbstractGenericDAO<Agenda> {

	public AgendaDAO(ConexaoLocal conexao) {
		super(conexao);
		// TODO Auto-generated constructor stub
	}

	@Override
	public boolean inserir(Agenda pojo) {
		String sql = "INSERT INTO agenda(nome_cliente, telefone, veiculo, placa, servico, periodo, funcionario ,data_agendada) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			cmd.setString(1, pojo.getNomeCLiente());
			cmd.setString(2, pojo.getTelefone());
			cmd.setString(3, pojo.getVeiculo());
			cmd.setString(4, pojo.getPlaca());
			cmd.setString(5, pojo.getServico());
			cmd.setString(6, pojo.getPeriodo());
			cmd.setString(7, pojo.getFuncionario());
			cmd.setDate(8, (Date) pojo.getDataAgendada());
			int retorno = cmd.executeUpdate();
			if (retorno > 0) {
				// salva o id gerado pelo banco no próprio objeto
				pojo.setId(ultimoID("agenda"));
			}
			cmd.close();

			return retorno > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public boolean apagar(Agenda pojo) {
		String sqlPessoa = "DELETE FROM agenda WHERE id =?";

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
	public boolean atualizar(Agenda novo) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean atualizarAprovado(Agenda novo) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean atualizarCancelado(Agenda novo) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public Agenda buscar(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Agenda buscar(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Agenda> listarTodos() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Agenda> buscarNome(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Agenda> buscarCpfCnpj(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Agenda> buscarNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Agenda> buscarOrcamentoAbertoNumero() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Agenda> buscarOrcamentoAbertoPlaca() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Agenda> buscarOrcamentoAbertoCliente() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Agenda> buscarOrcamentoAbertoChassis() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Agenda> buscarOrcamentoAbertoResponsavel() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Agenda> buscarOrcamentoAbertoServico() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Agenda> buscarOrcamentoAbertoNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Agenda> buscarOrcamentoAbertoPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Agenda> buscarOrcamentoAbertoCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Agenda> buscarOrcamentoAbertoChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Agenda> buscarOrcamentoAbertoResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Agenda> buscarOrcamentoAbertoServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Agenda> buscarOrcamentoAprovadoNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Agenda> buscarOrcamentoAprovadoPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Agenda> buscarOrcamentoAprovadoCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Agenda> buscarOrcamentoAprovadoChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Agenda> buscarOrcamentoAprovadoresponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Agenda> buscarOrcamentoAprovadoServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Agenda> buscarOrcamentoCanceladoNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Agenda> buscarOrcamentoCanceladoPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Agenda> buscarOrcamentoCanceladoCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Agenda> buscarOrcamentoCanceladoChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Agenda> buscarOrcamentoCanceladoResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Agenda> buscarOrcamentoCanceladoServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Agenda> buscarOsAbertaNumero() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Agenda> buscarOsAbertaPlaca() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Agenda> buscarOsAbertaCliente() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Agenda> buscarOsAbertaChassis() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Agenda> buscarOsAbertaResponsavel() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Agenda> buscarOsAbertaServico() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Agenda> buscarOsAbertaNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Agenda> buscarOsAbertaPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Agenda> buscarOsAbertaCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Agenda> buscarOsAbertaChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Agenda> buscarOsAbertaResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Agenda> buscarOsAbertaServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Agenda> buscarOsFechadaNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Agenda> buscarOsFechadaPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Agenda> buscarOsFechadaCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Agenda> buscarOsFechadaChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Agenda> buscarOsFechadaResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Agenda> buscarOsFechadaServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Agenda> buscarOsCanceladaNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Agenda> buscarOsCanceladaPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Agenda> buscarOsCanceladaCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Agenda> buscarOsCanceladaChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Agenda> buscarOsCanceladaResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Agenda> buscarOsCanceladaServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Agenda> buscarIdVeiculo(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Agenda> buscarIdServico(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	public List<Agenda> listarTodos(Date data) {
		ArrayList<Agenda> lista = new ArrayList<>();
		Agenda agenda = null;
		String sql = "SELECT a.id, a.nome_cliente, a.telefone, a.veiculo, a.placa, a.servico, a.periodo, a.funcionario, DATE_FORMAT(a.data_agendada, '%d/%m/%Y') FROM agenda AS a WHERE a.data_agendada >= '"
				+ data + "' ";
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			while (rs.next()) {
				Integer id = rs.getInt("a.id");
				String nome = rs.getString("a.nome_cliente");
				String telefone = rs.getString("a.telefone");
				String veiculo = rs.getString("a.veiculo");
				String placa = rs.getString("a.placa");
				String servico = rs.getString("a.servico");
				String periodo = rs.getString("a.periodo");
				String funcionario = rs.getString("a.funcionario");
				String dataFormatada = rs.getString("DATE_FORMAT(a.data_agendada, '%d/%m/%Y')");

				agenda = new Agenda(id, nome, telefone, veiculo, placa, servico, periodo, funcionario, null,
						dataFormatada);
				lista.add(agenda);

			}

		} catch (Exception e) {
			// TODO: handle exception
		}
		return lista;

	}

	public List<Agenda> listarTodos(Integer id) {
		ArrayList<Agenda> lista = new ArrayList<>();
		Agenda agenda = null;
		String sql = "SELECT a.id, a.nome_cliente, a.telefone, a.veiculo, a.placa, a.servico, a.periodo, a.funcionario, DATE_FORMAT(a.data_agendada, '%d/%m/%Y') FROM agenda AS a WHERE a.id = '"
				+ id + "' ";
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			while (rs.next()) {
				Integer ids = rs.getInt("a.id");
				String nome = rs.getString("a.nome_cliente");
				String telefone = rs.getString("a.telefone");
				String veiculo = rs.getString("a.veiculo");
				String placa = rs.getString("a.placa");
				String servico = rs.getString("a.servico");
				String periodo = rs.getString("a.periodo");
				String funcionario = rs.getString("a.funcionario");
				String dataFormatada = rs.getString("DATE_FORMAT(a.data_agendada, '%d/%m/%Y')");

				agenda = new Agenda(ids, nome, telefone, veiculo, placa, servico, periodo, funcionario, null,
						dataFormatada);
				lista.add(agenda);

			}

		} catch (Exception e) {
			// TODO: handle exception
		}
		return lista;

	}
}
