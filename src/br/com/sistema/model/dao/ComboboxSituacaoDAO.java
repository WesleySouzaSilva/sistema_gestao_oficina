package br.com.sistema.model.dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.com.sistema.conexao.AbstractGenericDAO;
import br.com.sistema.conexao.ConexaoLocal;
import br.com.sistema.model.ComboboxSituacao;

public class ComboboxSituacaoDAO extends AbstractGenericDAO<ComboboxSituacao> {

	public ComboboxSituacaoDAO(ConexaoLocal conexao) {
		super(conexao);
		// TODO Auto-generated constructor stub
	}

	@Override
	public boolean inserir(ComboboxSituacao pojo) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean apagar(ComboboxSituacao pojo) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean atualizar(ComboboxSituacao novo) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public ComboboxSituacao buscar(Integer id) {
		String sql = "SELECT * FROM combobox_situacao WHERE tipo_id = ? ORDER BY nome";
		ComboboxSituacao situacao = null;

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			cmd.setInt(1, id);
			ResultSet rs = cmd.executeQuery();

			if (rs.next()) {
				int ids = rs.getInt("id");
				String nome = rs.getString("nome");
				
				situacao = new ComboboxSituacao(ids, nome, null);

			}

			cmd.close();

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return situacao;
	}

	@Override
	public ComboboxSituacao buscar(String campo) {
		String sql = "SELECT * FROM combobox_situacao WHERE nome = ? ORDER BY nome";
		ComboboxSituacao situacao = null;

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			cmd.setString(1, campo);
			ResultSet rs = cmd.executeQuery();

			if (rs.next()) {
				int ids = rs.getInt("id");
				String nome = rs.getString("nome");
				situacao = new ComboboxSituacao(ids, nome, null);

			}

			cmd.close();

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return situacao;
	}

	@Override
	public List<ComboboxSituacao> listarTodos() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ComboboxSituacao> buscarNome(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ComboboxSituacao> buscarCpfCnpj(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ComboboxSituacao> buscarNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ComboboxSituacao> buscarOrcamentoAbertoNumero() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ComboboxSituacao> buscarOrcamentoAbertoPlaca() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ComboboxSituacao> buscarOrcamentoAbertoCliente() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ComboboxSituacao> buscarOrcamentoAbertoChassis() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ComboboxSituacao> buscarOrcamentoAbertoResponsavel() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ComboboxSituacao> buscarOrcamentoAbertoServico() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ComboboxSituacao> buscarOrcamentoAbertoNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ComboboxSituacao> buscarOrcamentoAbertoPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ComboboxSituacao> buscarOrcamentoAbertoCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ComboboxSituacao> buscarOrcamentoAbertoChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ComboboxSituacao> buscarOrcamentoAbertoResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ComboboxSituacao> buscarOrcamentoAbertoServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ComboboxSituacao> buscarOrcamentoAprovadoNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ComboboxSituacao> buscarOrcamentoAprovadoPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ComboboxSituacao> buscarOrcamentoAprovadoCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ComboboxSituacao> buscarOrcamentoAprovadoChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ComboboxSituacao> buscarOrcamentoAprovadoresponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ComboboxSituacao> buscarOrcamentoAprovadoServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ComboboxSituacao> buscarOrcamentoCanceladoNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ComboboxSituacao> buscarOrcamentoCanceladoPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ComboboxSituacao> buscarOrcamentoCanceladoCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ComboboxSituacao> buscarOrcamentoCanceladoChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ComboboxSituacao> buscarOrcamentoCanceladoResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ComboboxSituacao> buscarOrcamentoCanceladoServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ComboboxSituacao> buscarOsAbertaNumero() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ComboboxSituacao> buscarOsAbertaPlaca() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ComboboxSituacao> buscarOsAbertaCliente() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ComboboxSituacao> buscarOsAbertaChassis() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ComboboxSituacao> buscarOsAbertaResponsavel() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ComboboxSituacao> buscarOsAbertaServico() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ComboboxSituacao> buscarOsAbertaNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ComboboxSituacao> buscarOsAbertaPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ComboboxSituacao> buscarOsAbertaCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ComboboxSituacao> buscarOsAbertaChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ComboboxSituacao> buscarOsAbertaResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ComboboxSituacao> buscarOsAbertaServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ComboboxSituacao> buscarOsFechadaNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ComboboxSituacao> buscarOsFechadaPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ComboboxSituacao> buscarOsFechadaCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ComboboxSituacao> buscarOsFechadaChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ComboboxSituacao> buscarOsFechadaResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ComboboxSituacao> buscarOsFechadaServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ComboboxSituacao> buscarOsCanceladaNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ComboboxSituacao> buscarOsCanceladaPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ComboboxSituacao> buscarOsCanceladaCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ComboboxSituacao> buscarOsCanceladaChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ComboboxSituacao> buscarOsCanceladaResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ComboboxSituacao> buscarOsCanceladaServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ComboboxSituacao> buscarIdVeiculo(Integer id) {
		String sql = "SELECT * FROM combobox_situacao WHERE tipo_id = ? ORDER BY nome";
		List<ComboboxSituacao> lista = new ArrayList<>();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			cmd.setInt(1, id);
			ResultSet rs = cmd.executeQuery();

			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				int id_cidade = rs.getInt("id");
				String nome = rs.getString("nome");

				ComboboxSituacao situacao = new ComboboxSituacao(id_cidade, nome, null);
				lista.add(situacao);

			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<ComboboxSituacao> buscarIdServico(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean atualizarAprovado(ComboboxSituacao novo) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean atualizarCancelado(ComboboxSituacao novo) {
		// TODO Auto-generated method stub
		return false;
	}

}
