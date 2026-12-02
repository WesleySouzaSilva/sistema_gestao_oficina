package br.com.sistema.model.dao;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.com.sistema.conexao.AbstractGenericDAO;
import br.com.sistema.conexao.ConexaoLocal;
import br.com.sistema.model.OrdemServico;
import br.com.sistema.model.Pessoa;
import br.com.sistema.model.Veiculo;

public class OrdemServicoDAO extends AbstractGenericDAO<OrdemServico> {

	public OrdemServicoDAO(ConexaoLocal conexao) {
		super(conexao);
		// TODO Auto-generated constructor stub
	}

	@Override
	public boolean inserir(OrdemServico pojo) {
		String sql = "INSERT INTO ordem_servico(servico, km, data_entrada, data_prometida, status, pessoa_id, veiculo_id, orcamento_id, observacao) VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?)";
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			cmd.setString(1, "Mecanica");
			cmd.setString(2, pojo.getKm());
			cmd.setDate(3, (Date) pojo.getData_entrada());
			cmd.setDate(4, (Date) pojo.getData_saida());
			cmd.setString(5, pojo.getStatus());
			cmd.setInt(6, pojo.getPessoa_id().getId());
			cmd.setInt(7, pojo.getVeiculo_id().getId());
			cmd.setString(8, pojo.getOrcamento_id());
			cmd.setString(9, pojo.getObservacao());
			int retorno = cmd.executeUpdate();
			if (retorno > 0) {
				// salva o id gerado pelo banco no próprio objeto
				pojo.setId(ultimoID("ordem_Servico"));
			}
			cmd.close();

			return retorno > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public boolean apagar(OrdemServico pojo) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean atualizar(OrdemServico novo) {
		String sql = "UPDATE ordem_servico SET km = ?, data_entrada = ?, data_prometida = ?, observacao = ? WHERE id = ?";
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			cmd.setString(1, novo.getKm());
			cmd.setDate(2, (Date) novo.getData_entrada());
			cmd.setDate(3, (Date) novo.getData_saida());
			cmd.setString(4, novo.getObservacao());
			cmd.setInt(5, novo.getId());
			int retorno = cmd.executeUpdate();
			if (retorno > 0) {
				// salva o id gerado pelo banco no próprio objeto
				novo.setId(ultimoID("ordem_Servico"));
			}
			cmd.close();

			return retorno > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public OrdemServico buscar(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public OrdemServico buscar(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServico> listarTodos() {

		return null;
	}

	@Override
	public List<OrdemServico> buscarNome(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServico> buscarCpfCnpj(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServico> buscarNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServico> buscarOrcamentoAbertoNumero() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServico> buscarOrcamentoAbertoPlaca() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServico> buscarOrcamentoAbertoCliente() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServico> buscarOrcamentoAbertoChassis() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServico> buscarOrcamentoAbertoResponsavel() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServico> buscarOrcamentoAbertoServico() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServico> buscarOrcamentoAbertoNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServico> buscarOrcamentoAbertoPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServico> buscarOrcamentoAbertoCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServico> buscarOrcamentoAbertoChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServico> buscarOrcamentoAbertoResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServico> buscarOrcamentoAbertoServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServico> buscarOrcamentoAprovadoNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServico> buscarOrcamentoAprovadoPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServico> buscarOrcamentoAprovadoCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServico> buscarOrcamentoAprovadoChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServico> buscarOrcamentoAprovadoresponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServico> buscarOrcamentoAprovadoServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServico> buscarOrcamentoCanceladoNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServico> buscarOrcamentoCanceladoPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServico> buscarOrcamentoCanceladoCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServico> buscarOrcamentoCanceladoChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServico> buscarOrcamentoCanceladoResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServico> buscarOrcamentoCanceladoServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServico> buscarOsAbertaNumero() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServico> buscarOsAbertaPlaca() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServico> buscarOsAbertaCliente() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServico> buscarOsAbertaChassis() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServico> buscarOsAbertaResponsavel() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServico> buscarOsAbertaServico() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServico> buscarOsAbertaNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServico> buscarOsAbertaPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServico> buscarOsAbertaCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServico> buscarOsAbertaChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServico> buscarOsAbertaResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServico> buscarOsAbertaServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServico> buscarOsFechadaNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServico> buscarOsFechadaPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServico> buscarOsFechadaCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServico> buscarOsFechadaChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServico> buscarOsFechadaResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServico> buscarOsFechadaServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServico> buscarOsCanceladaNumero(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServico> buscarOsCanceladaPlaca(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServico> buscarOsCanceladaCliente(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServico> buscarOsCanceladaChassis(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServico> buscarOsCanceladaResponsavel(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServico> buscarOsCanceladaServico(String campo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServico> buscarIdVeiculo(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OrdemServico> buscarIdServico(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean atualizarAprovado(OrdemServico novo) {
		String sql = "UPDATE ordem_servico SET status = ?, data_prometida = ? WHERE id = ?";
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);

			cmd.setString(1, novo.getStatus());
			cmd.setDate(2, (Date) novo.getData_saida());
			cmd.setInt(3, novo.getId());

			int retorno = cmd.executeUpdate();
			cmd.close();
			if (retorno > 0) {
				// salva o id gerado pelo banco no próprio objeto
				novo.setId(ultimoID("ordem_servico"));
			}

			return retorno > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public boolean atualizarCancelado(OrdemServico novo) {
		String sql = "UPDATE ordem_servico SET status = ? WHERE id = ?";
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);

			cmd.setString(1, novo.getStatus());
			cmd.setInt(2, novo.getId());

			int retorno = cmd.executeUpdate();
			cmd.close();
			if (retorno > 0) {
				// salva o id gerado pelo banco no próprio objeto
				novo.setId(ultimoID("ordem_servico"));
			}

			return retorno > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public List<OrdemServico> numeroOrcamentoAprovado(Integer id) {
		String numero = null;
		OrdemServico os = null;
		ArrayList<OrdemServico> lista = new ArrayList<>();
		String sql = "SELECT * FROM ordem_servico WHERE id = " + id + "";
		try {
			PreparedStatement cmd = dbConnection.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			while (rs.next()) {
				numero = rs.getString("orcamento_id");
				System.out.println("orcamento_id tabela ordem_servico : " + numero);
				os = new OrdemServico(null, null, null, null, null, null, null, null, numero, null, null);
				lista.add(os);
			}

		} catch (Exception e) {
			// TODO: handle exception
		}
		return lista;
	}

	public List<OrdemServico> listarDadosPorId(Integer id) {
		ArrayList<OrdemServico> lista = new ArrayList<>();
		String sql = "SELECT o.id, o.servico, o.km, o.data_entrada, o.data_prometida, o.status, o.pessoa_id, o.veiculo_id, o.observacao, v.id, v.modelo, p.id, p.nome FROM ordem_servico AS o, veiculo AS v, pessoa AS p WHERE o.id = "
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
				Veiculo veiculo = new Veiculo(veiculosId, nomeVeiculo, nomeVeiculo, null, null, null, null, null, null, null,
						null);
				String km = rs.getString("o.km");
				String observacao = rs.getString("o.observacao");
				Date dataEntrada = rs.getDate("o.data_entrada");
				Date dataPrometida = rs.getDate("o.data_prometida");
				OrdemServico os = new OrdemServico(ids, null, null, null, dataEntrada, dataPrometida, pessoa, veiculo,
						null, km, observacao);
				lista.add(os);
			}

		} catch (Exception e) {
			// TODO: handle exception
		}
		return lista;
	}

	public String getKmVeiculo(Integer id, String campo) {
		String total = null;
		String sql = "SELECT COALESCE(MAX(km),0) FROM ordem_servico WHERE " + campo + " = " + id + "";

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
	
	public Integer buscarUltimoId() {
	    Integer ultimoId = null;
	    String sql = "SELECT COALESCE(MAX(id), 0) AS ultimo_id FROM ordem_servico";

	    try (PreparedStatement cmd = dbConnection.prepareStatement(sql);
	         ResultSet rs = cmd.executeQuery()) {

	        if (rs.next()) {
	            ultimoId = rs.getInt("ultimo_id") + 1;
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return ultimoId;
	}

	public Date getDataOsPorId(String campo, Integer id) {
		String sql = "SELECT * FROM ordem_servico WHERE id = " + id + "";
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

}
