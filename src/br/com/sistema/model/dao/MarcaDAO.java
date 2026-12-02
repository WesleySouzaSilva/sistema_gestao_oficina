package br.com.sistema.model.dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import br.com.sistema.conexao.AbstractGenericDAO;
import br.com.sistema.conexao.ConexaoLocal;
import br.com.sistema.model.Marca;

public class MarcaDAO extends AbstractGenericDAO<Marca> {

	public MarcaDAO(ConexaoLocal conexao) {
		super(conexao);
		// TODO Auto-generated constructor stub
	}

	@Override
	public boolean inserir(Marca pojo) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean apagar(Marca pojo) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean atualizar(Marca novo) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public Marca buscar(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Marca buscar(String campo) {
		String sql = "SELECT * FROM marca WHERE nome = ? ORDER BY nome";
		Marca marca = null;

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			cmd.setString(1, campo);
			ResultSet rs = cmd.executeQuery();

			if (rs.next()) {
				int ids = rs.getInt("id");
				String nome = rs.getString("nome");
				marca = new Marca(ids, nome);

			}

			cmd.close();

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return marca;
	}

	@Override
	public List<Marca> listarTodos() {
		String sql = "SELECT * FROM marca ORDER BY nome";
		List<Marca> lista = new ArrayList<Marca>();

		try {
			Statement cmd = dbConnection.createStatement();
			ResultSet rs = cmd.executeQuery(sql);
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String nome = rs.getString("nome");

				Marca marca = new Marca(null, nome);
				lista.add(marca);

			}
			rs.close();

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;

	}

	@Override
	public List<Marca> buscarNome(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Marca> buscarCpfCnpj(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Marca> buscarNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Marca> buscarOrcamentoAbertoNumero() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Marca> buscarOrcamentoAbertoPlaca() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Marca> buscarOrcamentoAbertoCliente() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Marca> buscarOrcamentoAbertoChassis() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Marca> buscarOrcamentoAbertoResponsavel() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Marca> buscarOrcamentoAbertoServico() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Marca> buscarOrcamentoAbertoNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Marca> buscarOrcamentoAbertoPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Marca> buscarOrcamentoAbertoCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Marca> buscarOrcamentoAbertoChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Marca> buscarOrcamentoAbertoResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Marca> buscarOrcamentoAbertoServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Marca> buscarOrcamentoAprovadoNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Marca> buscarOrcamentoAprovadoPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Marca> buscarOrcamentoAprovadoCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Marca> buscarOrcamentoAprovadoChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Marca> buscarOrcamentoAprovadoresponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Marca> buscarOrcamentoAprovadoServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Marca> buscarOrcamentoCanceladoNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Marca> buscarOrcamentoCanceladoPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Marca> buscarOrcamentoCanceladoCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Marca> buscarOrcamentoCanceladoChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Marca> buscarOrcamentoCanceladoResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Marca> buscarOrcamentoCanceladoServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Marca> buscarOsAbertaNumero() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Marca> buscarOsAbertaPlaca() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Marca> buscarOsAbertaCliente() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Marca> buscarOsAbertaChassis() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Marca> buscarOsAbertaResponsavel() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Marca> buscarOsAbertaServico() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Marca> buscarOsAbertaNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Marca> buscarOsAbertaPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Marca> buscarOsAbertaCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Marca> buscarOsAbertaChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Marca> buscarOsAbertaResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Marca> buscarOsAbertaServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Marca> buscarOsFechadaNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Marca> buscarOsFechadaPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Marca> buscarOsFechadaCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Marca> buscarOsFechadaChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Marca> buscarOsFechadaResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Marca> buscarOsFechadaServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Marca> buscarOsCanceladaNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Marca> buscarOsCanceladaPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Marca> buscarOsCanceladaCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Marca> buscarOsCanceladaChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Marca> buscarOsCanceladaResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Marca> buscarOsCanceladaServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Marca> buscarIdVeiculo(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Marca> buscarIdServico(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean atualizarAprovado(Marca novo) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean atualizarCancelado(Marca novo) {
		// TODO Auto-generated method stub
		return false;
	}

}
