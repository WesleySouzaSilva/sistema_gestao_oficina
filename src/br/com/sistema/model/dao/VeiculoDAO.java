package br.com.sistema.model.dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.com.sistema.conexao.AbstractGenericDAO;
import br.com.sistema.conexao.ConexaoLocal;
import br.com.sistema.model.Veiculo;

public class VeiculoDAO extends AbstractGenericDAO<Veiculo> {

	public VeiculoDAO(ConexaoLocal conexao) {
		super(conexao);
		// TODO Auto-generated constructor stub
	}

	@Override
	public boolean inserir(Veiculo pojo) {
		String sql = "INSERT INTO veiculo(marca, modelo, cor, placa, ano, chassis, combustivel, pessoa_id, ativo) VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?)";
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			cmd.setString(1, pojo.getMarca());
			cmd.setString(2, pojo.getModelo());
			cmd.setString(3, pojo.getCor());
			cmd.setString(4, pojo.getPlaca());
			cmd.setString(5, pojo.getAno());
			cmd.setString(6, pojo.getChassis());
			cmd.setString(7, pojo.getCombustivel());
			cmd.setInt(8, pojo.getPessoa().getId());
			cmd.setString(9, pojo.getAtivo());

			int retorno = cmd.executeUpdate();
			if (retorno > 0) {
				// salva o id gerado pelo banco no próprio objeto
				pojo.setId(ultimoID("veiculo"));
			}
			cmd.close();

			return retorno > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean inserirItem(Veiculo pojo) {
		String sql = "INSERT INTO veiculo(modelo, pessoa_id, ativo) VALUES(?, ?, ?)";
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			cmd.setString(1, pojo.getModelo());
			cmd.setInt(2, pojo.getPessoa().getId());
			cmd.setString(3, pojo.getAtivo());

			int retorno = cmd.executeUpdate();
			if (retorno > 0) {
				// salva o id gerado pelo banco no próprio objeto
				pojo.setId(ultimoID("veiculo"));
			}
			cmd.close();

			return retorno > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public boolean apagar(Veiculo pojo) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean atualizar(Veiculo novo) {
		String sql = "UPDATE veiculo SET modelo = ?, marca = ?, ano = ?, chassis = ?, combustivel = ?, placa = ? WHERE id = ?";
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			cmd.setString(1, novo.getModelo());
			cmd.setString(2, novo.getMarca());
			cmd.setString(3, novo.getAno());
			cmd.setString(4, novo.getChassis());
			cmd.setString(5, novo.getCombustivel());
			cmd.setString(6, novo.getPlaca());
			cmd.setInt(7, novo.getId());

			int retorno = cmd.executeUpdate();
			if (retorno > 0) {
				// salva o id gerado pelo banco no próprio objeto
				novo.setId(ultimoID("veiculo"));
			}
			cmd.close();

			return retorno > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public Veiculo buscar(Integer id) {
		String sql = "SELECT * FROM veiculos WHERE pessoa_id = ? ";

		Veiculo veiculo = null;
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			cmd.setInt(1, id);
			ResultSet rs = cmd.executeQuery();
			if (rs.next()) {
				String marca = rs.getString("marca");
				String modelo = rs.getString("modelo");
				String cor = rs.getString("cor");
				String placa = rs.getString("placa");
				String ano = rs.getString("ano");
				String chassis = rs.getString("chassis");
				String combustivel = rs.getString("combustivel");

				veiculo = new Veiculo(null, marca, modelo, cor, placa, ano, chassis, null, combustivel, null, null);

			}
			cmd.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return veiculo;
	}

	@Override
	public Veiculo buscar(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Veiculo> listarTodos() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Veiculo> buscarNome(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Veiculo> buscarCpfCnpj(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Veiculo> buscarNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Veiculo> buscarOrcamentoAbertoNumero() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Veiculo> buscarOrcamentoAbertoPlaca() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Veiculo> buscarOrcamentoAbertoCliente() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Veiculo> buscarOrcamentoAbertoChassis() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Veiculo> buscarOrcamentoAbertoResponsavel() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Veiculo> buscarOrcamentoAbertoServico() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Veiculo> buscarOrcamentoAbertoNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Veiculo> buscarOrcamentoAbertoPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Veiculo> buscarOrcamentoAbertoCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Veiculo> buscarOrcamentoAbertoChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Veiculo> buscarOrcamentoAbertoResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Veiculo> buscarOrcamentoAbertoServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Veiculo> buscarOrcamentoAprovadoNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Veiculo> buscarOrcamentoAprovadoPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Veiculo> buscarOrcamentoAprovadoCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Veiculo> buscarOrcamentoAprovadoChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Veiculo> buscarOrcamentoAprovadoresponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Veiculo> buscarOrcamentoAprovadoServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Veiculo> buscarOrcamentoCanceladoNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Veiculo> buscarOrcamentoCanceladoPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Veiculo> buscarOrcamentoCanceladoCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Veiculo> buscarOrcamentoCanceladoChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Veiculo> buscarOrcamentoCanceladoResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Veiculo> buscarOrcamentoCanceladoServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Veiculo> buscarOsAbertaNumero() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Veiculo> buscarOsAbertaPlaca() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Veiculo> buscarOsAbertaCliente() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Veiculo> buscarOsAbertaChassis() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Veiculo> buscarOsAbertaResponsavel() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Veiculo> buscarOsAbertaServico() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Veiculo> buscarOsAbertaNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Veiculo> buscarOsAbertaPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Veiculo> buscarOsAbertaCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Veiculo> buscarOsAbertaChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Veiculo> buscarOsAbertaResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Veiculo> buscarOsAbertaServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Veiculo> buscarOsFechadaNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Veiculo> buscarOsFechadaPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Veiculo> buscarOsFechadaCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Veiculo> buscarOsFechadaChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Veiculo> buscarOsFechadaResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Veiculo> buscarOsFechadaServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Veiculo> buscarOsCanceladaNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Veiculo> buscarOsCanceladaPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Veiculo> buscarOsCanceladaCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Veiculo> buscarOsCanceladaChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Veiculo> buscarOsCanceladaResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Veiculo> buscarOsCanceladaServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Veiculo> buscarIdVeiculo(Integer id) {
		String sql = "SELECT * FROM veiculo WHERE pessoa_id = " + id + " AND ativo = 'SIM'";

		List<Veiculo> lista = new ArrayList<>();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			while (rs.next()) {
				int id1 = rs.getInt("id");
				String marca = rs.getString("marca");
				String modelo = rs.getString("modelo");
				String cor = rs.getString("cor");
				String placa = rs.getString("placa");
				String ano = rs.getString("ano");
				String chassis = rs.getString("chassis");
				String combustivel = rs.getString("combustivel");

				Veiculo veiculo = new Veiculo(id1, marca, modelo, cor, placa, ano, null, chassis, combustivel, null,
						null);
				lista.add(veiculo);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return lista;
	}

	@Override
	public List<Veiculo> buscarIdServico(Integer id) {
		String sql = "SELECT * FROM veiculo WHERE id = " + id + " ";

		List<Veiculo> lista = new ArrayList<>();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			while (rs.next()) {
				int id1 = rs.getInt("id");
				String marca = rs.getString("marca");
				String modelo = rs.getString("modelo");
				String cor = rs.getString("cor");
				String placa = rs.getString("placa");
				String ano = rs.getString("ano");
				String chassis = rs.getString("chassis");
				String combustivel = rs.getString("combustivel");

				Veiculo veiculo = new Veiculo(id1, marca, modelo, cor, placa, ano, null, chassis, combustivel, null,
						null);
				lista.add(veiculo);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return lista;
	}

	@Override
	public boolean atualizarAprovado(Veiculo novo) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean atualizarCancelado(Veiculo novo) {
		// TODO Auto-generated method stub
		return false;
	}

	public List<Veiculo> buscarPlaca(String placas) {
		String sql = "SELECT * FROM veiculo WHERE placa like '" + placas + "%' AND ativo = 'SIM'";

		List<Veiculo> lista = new ArrayList<>();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			while (rs.next()) {
				int id1 = rs.getInt("id");
				String marca = rs.getString("marca");
				String modelo = rs.getString("modelo");
				String cor = rs.getString("cor");
				String placa = rs.getString("placa");
				String ano = rs.getString("ano");
				String chassis = rs.getString("chassis");
				String combustivel = rs.getString("combustivel");

				Veiculo veiculo = new Veiculo(id1, marca, modelo, cor, placa, ano, null, chassis, combustivel, null,
						null);
				lista.add(veiculo);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return lista;
	}

	public List<Veiculo> buscarChassis(String chassiss) {
		String sql = "SELECT * FROM veiculo WHERE chassis = '" + chassiss + "' ";

		List<Veiculo> lista = new ArrayList<>();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			while (rs.next()) {
				int id1 = rs.getInt("id");
				String marca = rs.getString("marca");
				String modelo = rs.getString("modelo");
				String cor = rs.getString("cor");
				String placa = rs.getString("placa");
				String ano = rs.getString("ano");
				String chassis = rs.getString("chassis");
				String combustivel = rs.getString("combustivel");

				Veiculo veiculo = new Veiculo(id1, marca, modelo, cor, placa, ano, null, chassis, combustivel, null,
						null);
				lista.add(veiculo);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return lista;
	}

	public boolean atualizarNovoDono(Veiculo novo) {
		String sql = "UPDATE veiculo SET ativo = ? WHERE id = ?";
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);

			cmd.setString(1, novo.getAtivo());
			cmd.setInt(2, novo.getId());

			int retorno = cmd.executeUpdate();
			cmd.close();
			if (retorno > 0) {
				// salva o id gerado pelo banco no próprio objeto
				novo.setId(ultimoID("veiculo"));
			}

			return retorno > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean atualizarDonoAntigo(Veiculo novo) {
		String sql = "UPDATE veiculo SET ativo = ? WHERE id = ?";
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);

			cmd.setString(1, novo.getAtivo());
			cmd.setInt(2, novo.getId());

			int retorno = cmd.executeUpdate();
			cmd.close();
			if (retorno > 0) {
				// salva o id gerado pelo banco no próprio objeto
				novo.setId(ultimoID("veiculo"));
			}

			return retorno > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public String getKmOrcamento(Integer idVeiculo) {
		String total = null;
		String sql = "SELECT * FROM orcamento WHERE id ='" + idVeiculo + "'";

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			if (rs.next()) {
				total = rs.getString("km");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return total;
	}

	public String getKmOs(Integer idVeiculo) {
		String total = null;
		String sql = "SELECT * FROM ordem_servico WHERE id = '" + idVeiculo + "'";

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			if (rs.next()) {
				total = rs.getString("km");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return total;
	}

	public List<Veiculo> buscarPorVeiculo(String campo) {
		String sql = "SELECT v.id, v.modelo, v.marca, v.cor, v.placa, v.ano, v.chassis, v.combustivel, v.pessoa_id, p.nome FROM veiculo AS v, pessoa AS p WHERE p.id = v.pessoa_id ORDER BY "
				+ campo + " ";

		List<Veiculo> lista = new ArrayList<>();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			while (rs.next()) {
				int id1 = rs.getInt("v.id");
				String marca = rs.getString("v.marca");
				String modelo = rs.getString("v.modelo");
				String cor = rs.getString("v.cor");
				String placa = rs.getString("v.placa");
				String ano = rs.getString("v.ano");
				String chassis = rs.getString("v.chassis");
				String combustivel = rs.getString("v.combustivel");
				String nomeCliente = rs.getString("p.nome");

				Veiculo veiculo = new Veiculo(id1, marca, modelo, cor, placa, ano, null, chassis, combustivel, null,
						null, nomeCliente);
				lista.add(veiculo);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return lista;
	}

	public List<Veiculo> buscarPorVeiculo(String campo, String pesquisa) {
		String sql = "SELECT v.id, v.modelo, v.marca, v.cor, v.placa, v.ano, v.chassis, v.combustivel, v.pessoa_id, p.nome FROM veiculo AS v, pessoa AS p WHERE "
				+ campo + " like '" + pesquisa + "%' AND p.id = v.pessoa_id ORDER BY " + campo + " ";

		List<Veiculo> lista = new ArrayList<>();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			while (rs.next()) {
				int id1 = rs.getInt("v.id");
				String marca = rs.getString("v.marca");
				String modelo = rs.getString("v.modelo");
				String cor = rs.getString("v.cor");
				String placa = rs.getString("v.placa");
				String ano = rs.getString("v.ano");
				String chassis = rs.getString("v.chassis");
				String combustivel = rs.getString("v.combustivel");
				String nomeCliente = rs.getString("p.nome");

				Veiculo veiculo = new Veiculo(id1, marca, modelo, cor, placa, ano, null, chassis, combustivel, null,
						null, nomeCliente);
				lista.add(veiculo);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return lista;
	}

	public List<Veiculo> buscarPorid(Integer id) {
		String sql = "SELECT v.id, v.modelo, v.marca, v.cor, v.placa, v.ano, v.chassis, v.combustivel, v.pessoa_id, p.nome FROM veiculo AS v, pessoa AS p WHERE v.id = "
				+ id + " AND p.id = v.pessoa_id ";

		List<Veiculo> lista = new ArrayList<>();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			while (rs.next()) {
				int id1 = rs.getInt("v.id");
				String marca = rs.getString("v.marca");
				String modelo = rs.getString("v.modelo");
				String cor = rs.getString("v.cor");
				String placa = rs.getString("v.placa");
				String ano = rs.getString("v.ano");
				String chassis = rs.getString("v.chassis");
				String combustivel = rs.getString("v.combustivel");
				String nomeCliente = rs.getString("p.nome");

				Veiculo veiculo = new Veiculo(id1, marca, modelo, cor, placa, ano, null, chassis, combustivel, null,
						null, nomeCliente);
				lista.add(veiculo);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return lista;
	}

}
