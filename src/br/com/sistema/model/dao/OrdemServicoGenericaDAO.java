package br.com.sistema.model.dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import br.com.sistema.conexao.AbstractGenericDAO;
import br.com.sistema.conexao.ConexaoLocal;
import br.com.sistema.model.OrdemServicoGenerica;
import br.com.sistema.model.Pessoa;
import br.com.sistema.model.Veiculo;

public class OrdemServicoGenericaDAO extends AbstractGenericDAO<OrdemServicoGenerica> {

	public OrdemServicoGenericaDAO(ConexaoLocal conexao) {
		super(conexao);
		// TODO Auto-generated constructor stub
	}

	@Override
	public boolean inserir(OrdemServicoGenerica pojo) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean apagar(OrdemServicoGenerica pojo) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean atualizar(OrdemServicoGenerica novo) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public OrdemServicoGenerica buscar(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public OrdemServicoGenerica buscar(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServicoGenerica> listarTodos() {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id, v.id, v.modelo, v.chassis, v.placa, o.km, DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v WHERE status = 'Aberta' AND p.id = o.pessoa_id AND v.id = o.veiculo_id ORDER by o.id";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrdemServicoGenerica> buscarNome(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServicoGenerica> buscarCpfCnpj(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServicoGenerica> buscarNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServicoGenerica> buscarOrcamentoAbertoNumero() {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where status = 'Aberto' AND p.id = o.pessoa_id AND o.veiculo_id = v.id order by o.id";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrdemServicoGenerica> buscarOrcamentoAbertoPlaca() {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where status = 'Aberto' AND p.id = o.pessoa_id AND o.veiculo_id = v.id order by v.placa";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrdemServicoGenerica> buscarOrcamentoAbertoCliente() {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where status = 'Aberto' AND p.id = o.pessoa_id AND o.veiculo_id = v.id order by p.nome";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrdemServicoGenerica> buscarOrcamentoAbertoChassis() {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where status = 'Aberto' AND p.id = o.pessoa_id AND o.veiculo_id = v.id order by v.chassis";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrdemServicoGenerica> buscarOrcamentoAbertoResponsavel() {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where status = 'Aberto' AND p.id = o.pessoa_id AND o.veiculo_id = v.id order by o.responsavel";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrdemServicoGenerica> buscarOrcamentoAbertoServico() {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where status = 'Aberto' AND p.id = o.pessoa_id AND o.veiculo_id = v.id order by o.servico";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrdemServicoGenerica> buscarOrcamentoAbertoNumero(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where o.id like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Aberto'";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrdemServicoGenerica> buscarOrcamentoAbertoPlaca(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where v.placa like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Aberto'";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrdemServicoGenerica> buscarOrcamentoAbertoCliente(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where p.nome like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Aberto'";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrdemServicoGenerica> buscarOrcamentoAbertoChassis(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where v.chassis like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Aberto'";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrdemServicoGenerica> buscarOrcamentoAbertoResponsavel(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where o.responsavel = '"
				+ campo + "' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Aberto'";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrdemServicoGenerica> buscarOrcamentoAbertoServico(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where o.servico like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Aberto'";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrdemServicoGenerica> buscarOrcamentoAprovadoNumero(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where o.id like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Aprovado'";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrdemServicoGenerica> buscarOrcamentoAprovadoPlaca(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where v.placa like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Aprovado'";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrdemServicoGenerica> buscarOrcamentoAprovadoCliente(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where p.nome like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Aprovado'";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrdemServicoGenerica> buscarOrcamentoAprovadoChassis(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where v.chassis like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Aprovado'";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrdemServicoGenerica> buscarOrcamentoAprovadoresponsavel(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where o.responsavel = '"
				+ campo + "' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Aprovado'";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrdemServicoGenerica> buscarOrcamentoAprovadoServico(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where o.servico like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Aprovado'";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrdemServicoGenerica> buscarOrcamentoCanceladoNumero(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where o.id like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Cancelado'";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrdemServicoGenerica> buscarOrcamentoCanceladoPlaca(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where v.plava like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Cancelado'";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrdemServicoGenerica> buscarOrcamentoCanceladoCliente(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where p.nome like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Cancelado'";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrdemServicoGenerica> buscarOrcamentoCanceladoChassis(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where v.chassis like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Cancelado'";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrdemServicoGenerica> buscarOrcamentoCanceladoResponsavel(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where o.responsavel = '"
				+ campo + "' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Cancelado'";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrdemServicoGenerica> buscarOrcamentoCanceladoServico(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where o.servico like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Cancelado'";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrdemServicoGenerica> buscarOsAbertaNumero() {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where status = 'Aberta' AND p.id = o.pessoa_id AND o.veiculo_id = v.id order by o.id";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrdemServicoGenerica> buscarOsAbertaPlaca() {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where status = 'Aberta' AND p.id = o.pessoa_id AND o.veiculo_id = v.id order by v.placa";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrdemServicoGenerica> buscarOsAbertaCliente() {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where status = 'Aberta' AND p.id = o.pessoa_id AND o.veiculo_id = v.id order by p.nome";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrdemServicoGenerica> buscarOsAbertaChassis() {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where status = 'Aberta' AND p.id = o.pessoa_id AND o.veiculo_id = v.id order by v.chassis";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrdemServicoGenerica> buscarOsAbertaResponsavel() {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where status = 'Aberta' AND p.id = o.pessoa_id AND o.veiculo_id = v.id order by o.responsavel";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrdemServicoGenerica> buscarOsAbertaServico() {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where status = 'Aberta' AND p.id = o.pessoa_id AND o.veiculo_id = v.id order by o.servico";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrdemServicoGenerica> buscarOsAbertaNumero(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where o.id like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Aberta'";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrdemServicoGenerica> buscarOsAbertaPlaca(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where v.placa like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Aberta'";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrdemServicoGenerica> buscarOsAbertaCliente(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where p.nome like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Aberta'";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrdemServicoGenerica> buscarOsAbertaChassis(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where v.chassis like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Aberta'";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrdemServicoGenerica> buscarOsAbertaResponsavel(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where o.responsavel like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Aberta'";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrdemServicoGenerica> buscarOsAbertaServico(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where o.servico like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Aberta'";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrdemServicoGenerica> buscarOsFechadaNumero(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where o.id like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Fechada'";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrdemServicoGenerica> buscarOsFechadaPlaca(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where v.placa like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Fechada'";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrdemServicoGenerica> buscarOsFechadaCliente(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where p.nome like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Fechada'";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrdemServicoGenerica> buscarOsFechadaChassis(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where v.chassis like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Fechada'";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrdemServicoGenerica> buscarOsFechadaResponsavel(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where o.responsavel like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Fechada'";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrdemServicoGenerica> buscarOsFechadaServico(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where o.servico like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Fechada'";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrdemServicoGenerica> buscarOsCanceladaNumero(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where o.id like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Cancelada'";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrdemServicoGenerica> buscarOsCanceladaPlaca(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where v.placa like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Cancelada'";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrdemServicoGenerica> buscarOsCanceladaCliente(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where p.nome like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Cancelada'";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrdemServicoGenerica> buscarOsCanceladaChassis(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where v.chassis like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Cancelada'";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrdemServicoGenerica> buscarOsCanceladaResponsavel(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where o.responsavel like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Cancelada'";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrdemServicoGenerica> buscarOsCanceladaServico(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where o.servico like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Cancelada'";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrdemServicoGenerica> buscarIdVeiculo(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServicoGenerica> buscarIdServico(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean atualizarAprovado(OrdemServicoGenerica novo) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean atualizarCancelado(OrdemServicoGenerica novo) {
		// TODO Auto-generated method stub
		return false;
	}

	public List<OrdemServicoGenerica> listarTodosFechada() {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id, v.id, v.modelo, v.chassis, v.placa, o.km, DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v WHERE status = 'Fechada' AND p.id = o.pessoa_id AND v.id = o.veiculo_id ORDER by o.id";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	public List<OrdemServicoGenerica> listarTodosCancelada() {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id, v.id, v.modelo, v.chassis, v.placa, o.km, DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v WHERE status = 'Cancelada' AND p.id = o.pessoa_id AND v.id = o.veiculo_id ORDER by o.id";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	public List<OrdemServicoGenerica> buscarOsFechadaServico() {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where status = 'Fechada' AND p.id = o.pessoa_id AND o.veiculo_id = v.id order by o.servico";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	public List<OrdemServicoGenerica> buscarOsFechadaResponsavel() {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where status = 'Fechada' AND p.id = o.pessoa_id AND o.veiculo_id = v.id order by o.responsavel";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	public List<OrdemServicoGenerica> buscarOsFechadaChassis() {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where status = 'Fechada' AND p.id = o.pessoa_id AND o.veiculo_id = v.id order by v.chassis";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	public List<OrdemServicoGenerica> buscarOsFechadaCliente() {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where status = 'Fechada' AND p.id = o.pessoa_id AND o.veiculo_id = v.id order by p.nome";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	public List<OrdemServicoGenerica> buscarOsFechadaPlaca() {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where status = 'Fechada' AND p.id = o.pessoa_id AND o.veiculo_id = v.id order by v.placa";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	public List<OrdemServicoGenerica> buscarOsCanceladaPlaca() {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where status = 'Cancelada' AND p.id = o.pessoa_id AND o.veiculo_id = v.id order by v.placa";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	public List<OrdemServicoGenerica> buscarOsCanceladaServico() {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where status = 'Cancelada' AND p.id = o.pessoa_id AND o.veiculo_id = v.id order by o.servico";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	public List<OrdemServicoGenerica> buscarOsCanceladaResponsavel() {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where status = 'Cancelada' AND p.id = o.pessoa_id AND o.veiculo_id = v.id order by o.responsavel";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	public List<OrdemServicoGenerica> buscarOsCanceladaChassis() {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where status = 'Cancelada' AND p.id = o.pessoa_id AND o.veiculo_id = v.id order by v.chassis";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	public List<OrdemServicoGenerica> buscarOsCanceladaCliente() {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where status = 'Cancelada' AND p.id = o.pessoa_id AND o.veiculo_id = v.id order by p.nome";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, null, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	public List<OrdemServicoGenerica> buscaIdOs(Integer campo) {
		String sql = "SELECT o.id, p.id, p.nome, p.Cpf_Cnpj , o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where p.id = o.pessoa_id AND v.id = o.veiculo_id AND o.id = "
				+ campo + "";
		List<OrdemServicoGenerica> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrdemServicoGenerica orcamento_os = new OrdemServicoGenerica();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				String pessoas = rs.getString("p.nome");
				String cpfCnpj = rs.getString("p.Cpf_Cnpj");
				Integer ids = rs.getInt("o.id");
				pessoa = new Pessoa(null, pessoas, cpfCnpj, null, null, null, null, null, null, null);
				String modelo = rs.getString("v.modelo");
				String chassis = rs.getString("v.chassis");
				String placa = rs.getString("v.placa");
				veiculo = new Veiculo(null, null, modelo, null, placa, null, null, chassis, null, null, null);
				String servico = rs.getString("o.servico");
				String km = rs.getString("o.km");
				String entrada = rs.getString("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')");
				String prometida = rs.getString("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')");

				orcamento_os = new OrdemServicoGenerica(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}
}
