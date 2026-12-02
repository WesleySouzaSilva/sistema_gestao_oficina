package br.com.sistema.conexao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

// Representa um CRUD genérico  (Create Read Update Delete)
// Um DAO precisa, pelo menos, fazer as operações de CRUD 
abstract public class AbstractGenericDAO<G> {

	final protected Connection dbConnection;

	// construtor
	public AbstractGenericDAO(ConexaoLocal conexao) {
		this.dbConnection = conexao.getConexao();
	}

	abstract public boolean inserir(G pojo);

	abstract public boolean apagar(G pojo);

	abstract public boolean atualizar(G novo);

	abstract public boolean atualizarAprovado(G novo);

	abstract public boolean atualizarCancelado(G novo);

	abstract public G buscar(Integer id);

	abstract public G buscar(String campo);

	abstract public List<G> listarTodos();

	abstract public List<G> buscarNome(String campo);

	abstract public List<G> buscarCpfCnpj(String campo);

	abstract public List<G> buscarNumero(String campo);

	abstract public List<G> buscarOrcamentoAbertoNumero();

	abstract public List<G> buscarOrcamentoAbertoPlaca();

	abstract public List<G> buscarOrcamentoAbertoCliente();

	abstract public List<G> buscarOrcamentoAbertoChassis();

	abstract public List<G> buscarOrcamentoAbertoResponsavel();

	abstract public List<G> buscarOrcamentoAbertoServico();

	abstract public List<G> buscarOrcamentoAbertoNumero(String campo);

	abstract public List<G> buscarOrcamentoAbertoPlaca(String campo);

	abstract public List<G> buscarOrcamentoAbertoCliente(String campo);

	abstract public List<G> buscarOrcamentoAbertoChassis(String campo);

	abstract public List<G> buscarOrcamentoAbertoResponsavel(String campo);

	abstract public List<G> buscarOrcamentoAbertoServico(String campo);

	abstract public List<G> buscarOrcamentoAprovadoNumero(String campo);

	abstract public List<G> buscarOrcamentoAprovadoPlaca(String campo);

	abstract public List<G> buscarOrcamentoAprovadoCliente(String campo);

	abstract public List<G> buscarOrcamentoAprovadoChassis(String campo);

	abstract public List<G> buscarOrcamentoAprovadoresponsavel(String campo);

	abstract public List<G> buscarOrcamentoAprovadoServico(String campo);

	abstract public List<G> buscarOrcamentoCanceladoNumero(String campo);

	abstract public List<G> buscarOrcamentoCanceladoPlaca(String campo);

	abstract public List<G> buscarOrcamentoCanceladoCliente(String campo);

	abstract public List<G> buscarOrcamentoCanceladoChassis(String campo);

	abstract public List<G> buscarOrcamentoCanceladoResponsavel(String campo);

	abstract public List<G> buscarOrcamentoCanceladoServico(String campo);

	abstract public List<G> buscarOsAbertaNumero();

	abstract public List<G> buscarOsAbertaPlaca();

	abstract public List<G> buscarOsAbertaCliente();

	abstract public List<G> buscarOsAbertaChassis();

	abstract public List<G> buscarOsAbertaResponsavel();

	abstract public List<G> buscarOsAbertaServico();

	abstract public List<G> buscarOsAbertaNumero(String campo);

	abstract public List<G> buscarOsAbertaPlaca(String campo);

	abstract public List<G> buscarOsAbertaCliente(String campo);

	abstract public List<G> buscarOsAbertaChassis(String campo);

	abstract public List<G> buscarOsAbertaResponsavel(String campo);

	abstract public List<G> buscarOsAbertaServico(String campo);

	abstract public List<G> buscarOsFechadaNumero(String campo);

	abstract public List<G> buscarOsFechadaPlaca(String campo);

	abstract public List<G> buscarOsFechadaCliente(String campo);

	abstract public List<G> buscarOsFechadaChassis(String campo);

	abstract public List<G> buscarOsFechadaResponsavel(String campo);

	abstract public List<G> buscarOsFechadaServico(String campo);

	abstract public List<G> buscarOsCanceladaNumero(String campo);

	abstract public List<G> buscarOsCanceladaPlaca(String campo);

	abstract public List<G> buscarOsCanceladaCliente(String campo);

	abstract public List<G> buscarOsCanceladaChassis(String campo);

	abstract public List<G> buscarOsCanceladaResponsavel(String campo);

	abstract public List<G> buscarOsCanceladaServico(String campo);

	abstract public List<G> buscarIdVeiculo(Integer id);

	abstract public List<G> buscarIdServico(Integer id);

	public Integer ultimoID(String tabela) {
		try {
			ResultSet rs = dbConnection.createStatement().executeQuery("SELECT MAX(id) as id FROM " + tabela);
			if (rs.next())
				return rs.getInt("id");
			else
				return null;
		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		}
	}
}
