package br.com.sistema.model.dao;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import br.com.sistema.conexao.AbstractGenericDAO;
import br.com.sistema.conexao.ConexaoLocal;
import br.com.sistema.model.Orcamento;
import br.com.sistema.model.Pessoa;
import br.com.sistema.model.Veiculo;

public class OrcamentoDAO extends AbstractGenericDAO<Orcamento> {

	public OrcamentoDAO(ConexaoLocal conexao) {
		super(conexao);
		// TODO Auto-generated constructor stub
	}

	@Override
	public boolean inserir(Orcamento pojo) {
		String sql = "INSERT INTO orcamento(servico, km, data_entrada, data_prometida, status, pessoa_id, veiculo_id, ordem_servico_id, observacao) VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?)";
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			cmd.setString(1, "Mecanica");
			cmd.setString(2, pojo.getKm());
			cmd.setDate(3, (Date) pojo.getData_entrada());
			cmd.setDate(4, (Date) pojo.getData_saida());
			cmd.setString(5, pojo.getStatus());
			cmd.setInt(6, pojo.getPessoa_id().getId());
			cmd.setInt(7, pojo.getVeiculo_id().getId());
			cmd.setString(8, pojo.getOrdem_servico_id());
			cmd.setString(9, pojo.getObservacao());
			int retorno = cmd.executeUpdate();
			if (retorno > 0) {
				// salva o id gerado pelo banco no próprio objeto
				pojo.setId(ultimoID("orcamento"));
			}
			cmd.close();

			return retorno > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean inserirItem(Orcamento pojo) {
		String sql = "INSERT INTO orcamento(servico, data_entrada, data_prometida, status, pessoa_id, ordem_servico_id, observacao) VALUES(?, ?, ?, ?, ?, ?, ?)";
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			cmd.setString(1, "Mecanica");
			cmd.setDate(2, (Date) pojo.getData_entrada());
			cmd.setDate(3, (Date) pojo.getData_saida());
			cmd.setString(4, pojo.getStatus());
			cmd.setInt(5, pojo.getPessoa_id().getId());
			cmd.setString(6, pojo.getOrdem_servico_id());
			cmd.setString(7, pojo.getObservacao());
			int retorno = cmd.executeUpdate();
			if (retorno > 0) {
				// salva o id gerado pelo banco no próprio objeto
				pojo.setId(ultimoID("orcamento"));
			}
			cmd.close();

			return retorno > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public boolean apagar(Orcamento pojo) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean atualizar(Orcamento novo) {
		String sql = "UPDATE orcamento SET km = ?, data_entrada = ?, data_prometida = ?, observacao = ? WHERE id = ?";
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);

			cmd.setString(1, novo.getKm());
			cmd.setDate(2, (Date) novo.getData_entrada());
			cmd.setDate(3, (Date) novo.getData_saida());
			cmd.setString(4, novo.getObservacao());
			cmd.setInt(5, novo.getId());

			int retorno = cmd.executeUpdate();
			cmd.close();

			return retorno > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public Orcamento buscar(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Orcamento buscar(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Orcamento> listarTodos() {
		String sql = "SELECT o.id, p.nome, o.servico, v.modelo, v.chassis, v.placa, o.responsavel,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o INNER JOIN pessoa AS p INNER JOIN veiculo AS v ON o.pessoa_id = p.id AND o.veiculo_id = v.id order by o.id";
		List<Orcamento> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		Orcamento orcamento_os = new Orcamento();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				pessoa.setNome(rs.getString("p.nome"));
				orcamento_os.setId(rs.getInt("o.id"));
				orcamento_os.setPessoa_id(pessoa);
				orcamento_os.setServico(rs.getString("o.servico"));
				orcamento_os.setResponsavel(rs.getString("o.responsavel"));
				orcamento_os.setData_entrada(rs.getDate(String.valueOf("DATE_FORMAT(o.data_entrada, '%d/%m/%Y')")));
				orcamento_os.setData_saida(rs.getDate(String.valueOf("DATE_FORMAT(o.data_prometida, '%d/%m/%Y')")));
				veiculo.setModelo(rs.getString("v.modelo"));
				veiculo.setChassis(rs.getString("v.chassis"));
				veiculo.setPlaca(rs.getString("v.placa"));
				orcamento_os.setVeiculo_id(veiculo);

				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<Orcamento> buscarNome(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Orcamento> buscarCpfCnpj(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Orcamento> buscarNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Orcamento> buscarOrcamentoAbertoNumero() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Orcamento> buscarOrcamentoAbertoPlaca() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Orcamento> buscarOrcamentoAbertoCliente() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Orcamento> buscarOrcamentoAbertoChassis() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Orcamento> buscarOrcamentoAbertoResponsavel() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Orcamento> buscarOrcamentoAbertoServico() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Orcamento> buscarOrcamentoAbertoNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Orcamento> buscarOrcamentoAbertoPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Orcamento> buscarOrcamentoAbertoCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Orcamento> buscarOrcamentoAbertoChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Orcamento> buscarOrcamentoAbertoResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Orcamento> buscarOrcamentoAbertoServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Orcamento> buscarOrcamentoAprovadoNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Orcamento> buscarOrcamentoAprovadoPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Orcamento> buscarOrcamentoAprovadoCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Orcamento> buscarOrcamentoAprovadoChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Orcamento> buscarOrcamentoAprovadoresponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Orcamento> buscarOrcamentoAprovadoServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Orcamento> buscarOrcamentoCanceladoNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Orcamento> buscarOrcamentoCanceladoPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Orcamento> buscarOrcamentoCanceladoCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Orcamento> buscarOrcamentoCanceladoChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Orcamento> buscarOrcamentoCanceladoResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Orcamento> buscarOrcamentoCanceladoServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Orcamento> buscarOsAbertaNumero() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Orcamento> buscarOsAbertaPlaca() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Orcamento> buscarOsAbertaCliente() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Orcamento> buscarOsAbertaChassis() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Orcamento> buscarOsAbertaResponsavel() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Orcamento> buscarOsAbertaServico() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Orcamento> buscarOsAbertaNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Orcamento> buscarOsAbertaPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Orcamento> buscarOsAbertaCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Orcamento> buscarOsAbertaChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Orcamento> buscarOsAbertaResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Orcamento> buscarOsAbertaServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Orcamento> buscarOsFechadaNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Orcamento> buscarOsFechadaPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Orcamento> buscarOsFechadaCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Orcamento> buscarOsFechadaChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Orcamento> buscarOsFechadaResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Orcamento> buscarOsFechadaServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Orcamento> buscarOsCanceladaNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Orcamento> buscarOsCanceladaPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Orcamento> buscarOsCanceladaCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Orcamento> buscarOsCanceladaChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Orcamento> buscarOsCanceladaResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Orcamento> buscarOsCanceladaServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Orcamento> buscarIdVeiculo(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Orcamento> buscarIdServico(Integer id) {
		return null;
	}

	@Override
	public boolean atualizarAprovado(Orcamento novo) {
		String sql = "UPDATE orcamento SET status = ?, data_prometida = ? , ordem_servico_id = ? WHERE id = ?";
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);

			cmd.setString(1, novo.getStatus());
			cmd.setDate(2, (Date) novo.getData_saida());
			cmd.setString(3, novo.getOrdem_servico_id());
			cmd.setInt(4, novo.getId());

			int retorno = cmd.executeUpdate();
			cmd.close();
			if (retorno > 0) {
				// salva o id gerado pelo banco no próprio objeto
				novo.setId(ultimoID("orcamento"));
			}

			return retorno > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public boolean atualizarCancelado(Orcamento novo) {
		String sql = "UPDATE orcamento SET status = ? WHERE id = ?";
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);

			cmd.setString(1, novo.getStatus());
			cmd.setInt(2, novo.getId());

			int retorno = cmd.executeUpdate();
			cmd.close();
			if (retorno > 0) {
				// salva o id gerado pelo banco no próprio objeto
				novo.setId(ultimoID("orcamento"));
			}

			return retorno > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public List<Orcamento> buscarIdOrcamento(Integer id) {
		String sql = "SELECT * FROM orcamento WHERE id = " + id + " ";
		Pessoa pessoa = null;
		Veiculo veiculo = null;
		List<Orcamento> lista = new ArrayList<>();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			while (rs.next()) {
				int id1 = rs.getInt("id");
				String servico = rs.getString("servico");
				String km = rs.getString("km");
				Date dataEntrada = rs.getDate("data_entrada");
				Date dataPrometida = rs.getDate("data_prometida");
				String status = rs.getString("status");
				Integer pessoaId = rs.getInt("pessoa_id");
				Integer veiculoId = rs.getInt("veiculo_id");
				pessoa = new Pessoa();
				pessoa.setId(pessoaId);
				veiculo = new Veiculo();
				veiculo.setId(veiculoId);
				String orcamentoId = rs.getString("ordem_servico_id");

				Orcamento orcamento = new Orcamento(id1, servico, null, status, dataEntrada, dataPrometida, pessoa,
						veiculo, orcamentoId, km);
				lista.add(orcamento);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return lista;
	}

	public List<Orcamento> numeroOrcamentoAprovado(Integer id) {
		String numero = null;
		Orcamento or = null;
		ArrayList<Orcamento> lista = new ArrayList<>();
		String sql = "SELECT * FROM orcamento WHERE id = " + id + "";
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			while (rs.next()) {
				numero = rs.getString("ordem_servico_id");
				System.out.println("ordem_servico_id tabela orcamento : " + numero);
				or = new Orcamento(null, null, null, null, null, null, null, null, numero, null);
				lista.add(or);
			}

		} catch (Exception e) {
			// TODO: handle exception
		}
		return lista;
	}

	public List<Orcamento> listarTodosId(Integer id) {
		String sql = "SELECT o.id, p.nome, o.servico, v.modelo, v.chassis, v.placa, o.responsavel,DATE_FORMAT(o.data_entrada, '%d/%m/%Y'), DATE_FORMAT(o.data_prometida, '%d/%m/%Y') FROM orcamento AS o INNER JOIN pessoa AS p INNER JOIN veiculo AS v ON o.pessoa_id = p.id AND o.veiculo_id = v.id where o.id = '"
				+ id + "'";
		List<Orcamento> lista = new ArrayList<>();
		Pessoa pessoa = new Pessoa();
		Veiculo veiculo = new Veiculo();
		Orcamento orcamento_os = new Orcamento();

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			while (rs.next()) {
				pessoa.setNome(rs.getString("p.nome"));
				orcamento_os.setId(rs.getInt("o.id"));
				orcamento_os.setPessoa_id(pessoa);
				orcamento_os.setServico(rs.getString("o.servico"));
				orcamento_os.setResponsavel(rs.getString("o.responsavel"));
				// orcamento_os.setData_entrada(rs.getDate(String.valueOf("DATE_FORMAT(o.data_entrada,
				// '%d/%m/%Y')")));
				// orcamento_os.setData_saida(rs.getDate(String.valueOf("DATE_FORMAT(o.data_prometida,
				// '%d/%m/%Y')")));
				veiculo.setModelo(rs.getString("v.modelo"));
				veiculo.setChassis(rs.getString("v.chassis"));
				veiculo.setPlaca(rs.getString("v.placa"));
				orcamento_os.setVeiculo_id(veiculo);

				lista.add(orcamento_os);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lista;
	}

	public List<Orcamento> listarDadosPorId(Integer id) {
		ArrayList<Orcamento> lista = new ArrayList<>();
		String sql = "SELECT o.id, o.servico, o.km, o.data_entrada, o.data_prometida, o.status, o.pessoa_id, o.veiculo_id, o.observacao, v.id, v.modelo, p.id, p.nome FROM orcamento AS o, veiculo AS v, pessoa AS p WHERE o.id = "
				+ id + " AND p.id = o.pessoa_id AND v.id = o.veiculo_id";
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			while (rs.next()) {
				Integer ids = rs.getInt("o.id");
				Integer pessoaId = rs.getInt("o.pessoa_id");
				String nomePessoa = rs.getString("p.nome");
				String nomeVeiculo = rs.getString("v.modelo");
				Integer veiculosId = rs.getInt("o.veiculo_id");
				Pessoa pessoa = new Pessoa(pessoaId, nomePessoa, null, null, null, null, null, null, null, null);
				Veiculo veiculo = new Veiculo(veiculosId, nomeVeiculo, nomeVeiculo, null, null, null, null, null, null,
						null, null);
				String km = rs.getString("o.km");
				String observacao = rs.getString("o.observacao");
				Date dataEntrada = rs.getDate("o.data_entrada");
				Date dataPrometida = rs.getDate("o.data_prometida");
				Orcamento orcamento = new Orcamento(ids, null, null, null, dataEntrada, dataPrometida, pessoa, veiculo,
						null, km);
				orcamento.setObservacao(observacao);
				lista.add(orcamento);
			}

		} catch (Exception e) {
			// TODO: handle exception
		}
		return lista;
	}

	public Date getDataOrcamentoPorId(String campo, Integer id) {
		String sql = "SELECT * FROM orcamento WHERE id = " + id + "";
		Date valor = null;
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			if (rs.next()) {
				valor = rs.getDate(campo);
			}
		} catch (Exception e) {
		}
		return valor;
	}

	public String getKmOrcamento(Integer id) {
		String total = null;
		String sql = "SELECT COALESCE(MAX(km),0) FROM orcamento WHERE id = " + id + "";

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			if (rs.next()) {
				total = rs.getString("COALESCE(MAX(km),0)");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return total;
	}

	public String getKmVeiculo(Integer veiculo_id) {
		String total = null;
		String sql = "SELECT COALESCE(MAX(km),0) FROM ordem_servico WHERE veiculo_id = " + veiculo_id + "";

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			if (rs.next()) {
				total = rs.getString("COALESCE(MAX(km),0)");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return total;
	}

	public String getObservacao(String tabela, Integer id) {
		String total = null;
		String sql = "SELECT * FROM " + tabela + " WHERE id = " + id + "";

		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			if (rs.next()) {
				total = rs.getString("observacao");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return total;
	}

	public boolean permissaoUsuario(String campo) throws SQLException {
		boolean result = false;

		String sql = "SELECT * FROM usuario WHERE nome = ? AND permissao = 'ADMINISTRADOR' ";

		PreparedStatement cmd = dbConnection.prepareStatement(sql);
		cmd.setString(1, campo);
		ResultSet rs = cmd.executeQuery();
		if (rs.next()) {
			result = true;
		}

		return result;
	}

}
