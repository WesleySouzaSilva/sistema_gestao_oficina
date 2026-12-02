package br.com.sistema.model.dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.com.sistema.conexao.AbstractGenericDAO;
import br.com.sistema.conexao.ConexaoLocal;
import br.com.sistema.model.OrcamentoGenerico;
import br.com.sistema.model.Pessoa;
import br.com.sistema.model.Veiculo;

public class OrcamentoGenericoDAO extends AbstractGenericDAO<OrcamentoGenerico> {

	public OrcamentoGenericoDAO(ConexaoLocal conexao) {
		super(conexao);
		// TODO Auto-generated constructor stub
	}

	@Override
	public boolean inserir(OrcamentoGenerico pojo) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean apagar(OrcamentoGenerico pojo) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean atualizar(OrcamentoGenerico novo) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public OrcamentoGenerico buscar(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public OrcamentoGenerico buscar(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrcamentoGenerico> listarTodos() {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v WHERE status = 'Aberto' AND p.id = o.pessoa_id AND o.veiculo_id = v.id order by o.id";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrcamentoGenerico> buscarNome(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrcamentoGenerico> buscarCpfCnpj(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrcamentoGenerico> buscarNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrcamentoGenerico> buscarOrcamentoAbertoNumero() {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where status = 'Aberto' AND p.id = o.pessoa_id AND o.veiculo_id = v.id order by o.id";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrcamentoGenerico> buscarOrcamentoAbertoPlaca() {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where status = 'Aberto' AND p.id = o.pessoa_id AND o.veiculo_id = v.id order by v.placa";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrcamentoGenerico> buscarOrcamentoAbertoCliente() {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where status = 'Aberto' AND p.id = o.pessoa_id AND o.veiculo_id = v.id order by p.nome";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrcamentoGenerico> buscarOrcamentoAbertoChassis() {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where status = 'Aberto' AND p.id = o.pessoa_id AND o.veiculo_id = v.id order by v.chassis";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrcamentoGenerico> buscarOrcamentoAbertoResponsavel() {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where status = 'Aberto' AND p.id = o.pessoa_id AND o.veiculo_id = v.id order by o.responsavel";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrcamentoGenerico> buscarOrcamentoAbertoServico() {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where status = 'Aberto' AND p.id = o.pessoa_id AND o.veiculo_id = v.id order by o.servico";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrcamentoGenerico> buscarOrcamentoAbertoNumero(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where o.id like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Aberto'";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrcamentoGenerico> buscarOrcamentoAbertoPlaca(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where v.placa like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Aberto'";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrcamentoGenerico> buscarOrcamentoAbertoCliente(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where p.nome like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Aberto'";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrcamentoGenerico> buscarOrcamentoAbertoChassis(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where v.chassis like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Aberto'";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrcamentoGenerico> buscarOrcamentoAbertoResponsavel(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where o.responsavel like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Aberto'";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrcamentoGenerico> buscarOrcamentoAbertoServico(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where o.servico like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Aberto'";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrcamentoGenerico> buscarOrcamentoAprovadoNumero(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where o.id like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Aprovado'";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrcamentoGenerico> buscarOrcamentoAprovadoPlaca(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where v.placa like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Aprovado'";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrcamentoGenerico> buscarOrcamentoAprovadoCliente(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where p.nome like'"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Aprovado'";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrcamentoGenerico> buscarOrcamentoAprovadoChassis(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where v.chassis like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Aprovado'";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrcamentoGenerico> buscarOrcamentoAprovadoresponsavel(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where o.responsavel like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Aprovado'";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrcamentoGenerico> buscarOrcamentoAprovadoServico(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where o.servico like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Aprovado'";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrcamentoGenerico> buscarOrcamentoCanceladoNumero(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where o.id like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Cancelado'";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrcamentoGenerico> buscarOrcamentoCanceladoPlaca(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where v.plava like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Cancelado'";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrcamentoGenerico> buscarOrcamentoCanceladoCliente(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where p.nome like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Cancelado'";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrcamentoGenerico> buscarOrcamentoCanceladoChassis(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where v.chassis like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Cancelado'";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrcamentoGenerico> buscarOrcamentoCanceladoResponsavel(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where o.responsavel like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Cancelado'";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrcamentoGenerico> buscarOrcamentoCanceladoServico(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where o.servico like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Cancelado'";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrcamentoGenerico> buscarOsAbertaNumero() {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where status = 'Aberta' AND p.id = o.pessoa_id AND o.veiculo_id = v.id order by o.id";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrcamentoGenerico> buscarOsAbertaPlaca() {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where status = 'Aberta' AND p.id = o.pessoa_id AND o.veiculo_id = v.id order by v.placa";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrcamentoGenerico> buscarOsAbertaCliente() {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where status = 'Aberta' AND p.id = o.pessoa_id AND o.veiculo_id = v.id order by p.nome";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrcamentoGenerico> buscarOsAbertaChassis() {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where status = 'Aberta' AND p.id = o.pessoa_id AND o.veiculo_id = v.id order by v.chassis";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrcamentoGenerico> buscarOsAbertaResponsavel() {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where status = 'Aberta' AND p.id = o.pessoa_id AND o.veiculo_id = v.id order by o.responsavel";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrcamentoGenerico> buscarOsAbertaServico() {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where status = 'Aberta' AND p.id = o.pessoa_id AND o.veiculo_id = v.id order by o.servico";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrcamentoGenerico> buscarOsAbertaNumero(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where o.id like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Aberta'";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrcamentoGenerico> buscarOsAbertaPlaca(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where v.placa like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Aberta'";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrcamentoGenerico> buscarOsAbertaCliente(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where p.nome like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Aberta'";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrcamentoGenerico> buscarOsAbertaChassis(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where v.chassis like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Aberta'";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrcamentoGenerico> buscarOsAbertaResponsavel(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where o.responsavel = '"
				+ campo + "' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Aberta'";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrcamentoGenerico> buscarOsAbertaServico(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where o.servico like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Aberta'";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrcamentoGenerico> buscarOsFechadaNumero(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where o.id like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Fechada'";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrcamentoGenerico> buscarOsFechadaPlaca(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where v.placa like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Fechada'";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrcamentoGenerico> buscarOsFechadaCliente(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where p.nome like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Fechada'";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrcamentoGenerico> buscarOsFechadaChassis(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where v.chassis like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Fechada'";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrcamentoGenerico> buscarOsFechadaResponsavel(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where o.responsavel = '"
				+ campo + "' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Fechada'";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrcamentoGenerico> buscarOsFechadaServico(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where o.servico like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Fechada'";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrcamentoGenerico> buscarOsCanceladaNumero(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where o.id like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Cancelada'";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrcamentoGenerico> buscarOsCanceladaPlaca(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where v.placa like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Cancelada'";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrcamentoGenerico> buscarOsCanceladaCliente(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where p.nome like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Cancelada'";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrcamentoGenerico> buscarOsCanceladaChassis(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where v.chassis like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Cancelada'";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrcamentoGenerico> buscarOsCanceladaResponsavel(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where o.responsavel = '"
				+ campo + "' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Cancelada'";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrcamentoGenerico> buscarOsCanceladaServico(String campo) {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM ordem_servico AS o, pessoa AS p, veiculo AS v where o.servico like '"
				+ campo + "%' AND p.id = o.pessoa_id AND o.veiculo_id = v.id AND status = 'Cancelada'";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<OrcamentoGenerico> buscarIdVeiculo(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrcamentoGenerico> buscarIdServico(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean atualizarAprovado(OrcamentoGenerico novo) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean atualizarCancelado(OrcamentoGenerico novo) {
		// TODO Auto-generated method stub
		return false;
	}

	public List<OrcamentoGenerico> listarTodosCancelado() {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where status = 'Cancelado' AND p.id = o.pessoa_id AND o.veiculo_id = v.id order by o.id";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	public List<OrcamentoGenerico> listarTodosAprovado() {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where status = 'Aprovado' AND p.id = o.pessoa_id AND o.veiculo_id = v.id order by o.id";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	public List<OrcamentoGenerico> buscarOrcamentoAprovadoNumero() {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where status = 'Aprovado' AND p.id = o.pessoa_id AND o.veiculo_id = v.id order by o.id";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	public List<OrcamentoGenerico> buscarOrcamentoAprovadoPlaca() {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where status = 'Aprovado' AND p.id = o.pessoa_id AND o.veiculo_id = v.id order by v.placa";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	public List<OrcamentoGenerico> buscarOrcamentoAprovadoCliente() {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where status = 'Aprovado' AND p.id = o.pessoa_id AND o.veiculo_id = v.id order by p.nome";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	public List<OrcamentoGenerico> buscarOrcamentoAprovadoChassis() {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where status = 'Aprovado' AND p.id = o.pessoa_id AND o.veiculo_id = v.id order by v.chassis";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	public List<OrcamentoGenerico> buscarOrcamentoAprovadoResponsavel() {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where status = 'Aprovado' AND p.id = o.pessoa_id AND o.veiculo_id = v.id order by o.responsavel";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	public List<OrcamentoGenerico> buscarOrcamentoAprovadoServico() {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where status = 'Aprovado' AND p.id = o.pessoa_id AND o.veiculo_id = v.id order by o.servico";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	public List<OrcamentoGenerico> buscarOrcamentoCanceladoNumero() {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where status = 'Cancelado' AND p.id = o.pessoa_id AND o.veiculo_id = v.id order by o.id";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	public List<OrcamentoGenerico> buscarOrcamentoCanceladoPlaca() {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where status = 'Cancelado' AND p.id = o.pessoa_id AND o.veiculo_id = v.id order by v.placa";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	public List<OrcamentoGenerico> buscarOrcamentoCanceladoCliente() {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where status = 'Cancelado' AND p.id = o.pessoa_id AND o.veiculo_id = v.id order by p.nome";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	public List<OrcamentoGenerico> buscarOrcamentoCanceladoChassis() {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where status = 'Cancelado' AND p.id = o.pessoa_id AND o.veiculo_id = v.id order by v.chassis";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	public List<OrcamentoGenerico> buscarOrcamentoCanceladoResponsavel() {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where status = 'Cancelado' AND p.id = o.pessoa_id AND o.veiculo_id = v.id order by o.responsavel";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	public List<OrcamentoGenerico> buscarOrcamentoCanceladoServico() {
		String sql = "SELECT o.id, p.id, p.nome, o.servico, o.veiculo_id, o.pessoa_id,v.id, v.modelo, v.chassis, v.placa, o.km,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o, pessoa AS p, veiculo AS v where status = 'Cancelado' AND p.id = o.pessoa_id AND o.veiculo_id = v.id order by o.servico";
		List<OrcamentoGenerico> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		OrcamentoGenerico orcamento_os = new OrcamentoGenerico();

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

				orcamento_os = new OrcamentoGenerico(ids, pessoa, veiculo, servico, km, entrada, prometida);
				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}
}
