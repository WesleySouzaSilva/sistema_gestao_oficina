package br.com.sistema.controll;

import br.com.sistema.conexao.ConfigBanco;
import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

import br.com.sistema.conexao.Conexao;
import br.com.sistema.conexao.ConexaoLocal;
import br.com.sistema.filtros.FiltroFlutuante;
import br.com.sistema.filtros.FiltroInteiro;
import br.com.sistema.listeners.ListenerParaMaiusculas;
import br.com.sistema.listeners.ListenerValorMinMax;
import br.com.sistema.model.Orcamento;
import br.com.sistema.model.OrdemServico;
import br.com.sistema.model.Pecas;
import br.com.sistema.model.PecasGenericas;
import br.com.sistema.model.dao.PecasGenericasOrcamentoDAO;
import br.com.sistema.model.dao.PecasGenericasOsDAO;
import br.com.sistema.model.dao.PecasOrcamentoDAO;
import br.com.sistema.model.dao.PecasOsDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;

public class TelaPecas {

	@FXML
	private TextField txtProduto;

	@FXML
	private TextField txtValorUnitario;

	@FXML
	private TableView<PecasGenericas> tbPecas;

	@FXML
	private TableColumn<PecasGenericas, Integer> clnNumero;

	@FXML
	private TableColumn<PecasGenericas, String> clnProduto;

	@FXML
	private TableColumn<PecasGenericas, Integer> clnQuantidade;

	@FXML
	private TableColumn<PecasGenericas, BigDecimal> clnvalorUnitario;

	@FXML
	private TableColumn<PecasGenericas, BigDecimal> clnValorTotal;

	@FXML
	private Button btnAdicionar;

	@FXML
	private Button btnExcluir;

	@FXML
	private Button btnConfirmar;

	@FXML
	private Button btnCancelar;

	@FXML
	private TextField txtQuantidade;

	@FXML
	private TextField txtNumero;

	private ConexaoLocal conexaoLocal = Principal.getConexaoLocal();
	private PecasOrcamentoDAO pecasOrcamentoDAO = null;
	private PecasOsDAO pecasOsDAO = null;
	private PecasGenericasOrcamentoDAO pecasGenericasOrcamentoDAO = null;
	private PecasGenericasOsDAO pecasGenericasOsDAO = null;
	private Stage stage;
	private TelaHome telaHome = null;
	private static Integer pecas_id;
	private static BigDecimal valorTotalDouble;
	private Integer quantidade = null;
	private BigDecimal valorUnitario;
	private BigDecimal valorTotal;
	private String valorTxt = null;
	private static String peca = null;

	public void initialize() {
		telaHome = new TelaHome();

		txtNumero.setEditable(false);
		txtNumero.setText(telaHome.tblListaId().toString());

		txtProduto.textProperty().addListener(new ListenerParaMaiusculas(txtProduto));

		txtValorUnitario.addEventFilter(KeyEvent.KEY_TYPED, new FiltroFlutuante(7, false));
		txtValorUnitario.focusedProperty().addListener(new ListenerValorMinMax(txtValorUnitario, 0, 100000));

		txtQuantidade.addEventFilter(KeyEvent.KEY_TYPED, new FiltroInteiro(5));

		tbPecas.getSelectionModel().selectedItemProperty()
				.addListener((observable, oldValue, newValue) -> selecionarPeca((PecasGenericas) newValue));

		btnAdicionar.setOnAction(e -> {
			try {
				adicionar();
			} catch (SQLException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		});

		btnExcluir.setOnAction(e -> {
			excluir();
			telaHome = new TelaHome();
			telaHome.tabInicial();
		});

		btnConfirmar.setOnAction(e -> {
			confirmar();
			telaHome = new TelaHome();
			telaHome.tabInicial();
		});

		btnCancelar.setOnAction(e -> {
			cancelar();
			telaHome = new TelaHome();
			telaHome.tabInicial();
		});

		txtProduto.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					txtQuantidade.requestFocus();
				}

			}
		});

		txtQuantidade.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					txtValorUnitario.requestFocus();
				}

			}
		});

		txtValorUnitario.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					try {
						adicionar();
					} catch (SQLException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}

				}

			}
		});

	}

	public void adicionar() throws SQLException {
		String produto = null;
		boolean valida = true;
		TelaHome tela = new TelaHome();
		String cmb = tela.ComboBox();

		if (txtProduto.getText() == null || txtProduto.getText().isEmpty()) {
			ValidationFields.checkEmptyFields(txtProduto);
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Preencha o campo com o nome do produto !!!");
			txtProduto.requestFocus();
			dlg.showAndWait();
			return;
		} else {

			peca = txtProduto.getText();
			switch (cmb) {
			case "Aberta":
				if (valida == verificaPecaGenericaOs(peca, tela.tblListaId())) {
					Alert dlg = new Alert(AlertType.WARNING);
					dlg.setContentText("O item " + peca + " j� esta inserido!");
					dlg.showAndWait();
					txtProduto.requestFocus();
					return;
				} else {
					produto = txtProduto.getText();
				}

				if (valida == verificaPecasOs(peca, tela.tblListaId())) {
					Alert dlg = new Alert(AlertType.WARNING);
					dlg.setContentText("O item " + peca + " j� esta inserido!");
					dlg.showAndWait();
					txtProduto.requestFocus();
					return;
				} else {
					produto = txtProduto.getText();
				}
				break;

			case "Aberto":
				if (valida == verificaPecaGenericaOrcamento(peca, tela.tblListaId())) {
					Alert dlg = new Alert(AlertType.WARNING);
					dlg.setContentText("O item " + peca + " j� esta inserido!");
					dlg.showAndWait();
					txtProduto.requestFocus();
					return;
				} else {
					produto = txtProduto.getText();
				}

				if (valida == verificaPecasOrcamento(peca, tela.tblListaId())) {
					Alert dlg = new Alert(AlertType.WARNING);
					dlg.setContentText("O item " + peca + " j� esta inserido!");
					dlg.showAndWait();
					txtProduto.requestFocus();
					return;
				} else {
					produto = txtProduto.getText();
				}
				break;
			default:
				break;

			}
		}

		if (txtQuantidade.getText() == null || txtQuantidade.getText().isEmpty()) {
			ValidationFields.checkEmptyFields(txtQuantidade);
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Preencha com a quantidade !!!");
			dlg.showAndWait();
			txtQuantidade.requestFocus();
			return;
		} else {

			int quant = 0;
			quantidade = Integer.parseInt(txtQuantidade.getText());
			if (quantidade <= quant) {
				ValidationFields.checkEmptyFields(txtQuantidade);
				Alert dlg = new Alert(AlertType.ERROR);
				dlg.setContentText("Preencha com a quantidade valida !!!");
				dlg.setHeaderText("Quantidade tem que ser maior que 0 !");
				dlg.showAndWait();
				txtQuantidade.requestFocus();
				return;
			}
			quantidade = Integer.parseInt(txtQuantidade.getText());
		}

		if (txtValorUnitario.getText() == null || txtValorUnitario.getText().isEmpty()) {
			ValidationFields.checkEmptyFields(txtValorUnitario);
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Preencha com o valor unitario do produto!!!");
			dlg.showAndWait();
			txtValorUnitario.requestFocus();
			return;
		} else {
			valorTxt = txtValorUnitario.getText();
			valorUnitario = new BigDecimal(valorTxt.replace(",", "."));

		}

		BigDecimal bigQuantidade = new BigDecimal(quantidade);
		valorTotalDouble = valorUnitario.multiply(bigQuantidade);
		valorTotal = valorTotalDouble;

		Orcamento orcamento = new Orcamento(telaHome.tblListaId(), null, null, null, null, null, null, null, null, null);
		OrdemServico os = new OrdemServico(telaHome.tblListaId(), null, null, null, null, null, null, null, null, null, null);

		PecasGenericas pecasOrcamento = new PecasGenericas(pecas_id, produto, quantidade, valorUnitario, valorTotal,
				null, orcamento);
		PecasGenericas pecasOs = new PecasGenericas(pecas_id, produto, quantidade, valorUnitario, valorTotal, os, null);

		if (txtProduto.getText() != null && txtQuantidade.getText() != null && txtValorUnitario.getText() != null) {

			boolean sucesso = true;

			if (sucesso) {
				this.pecasGenericasOrcamentoDAO = new PecasGenericasOrcamentoDAO(conexaoLocal);
				TelaHome telaHome = new TelaHome();
				String aberto = new String("Aberto");
				telaHome = new TelaHome();
				String telas = telaHome.ComboBox();
				System.out.println("telaHome : " + tela);
				if (telas.equalsIgnoreCase(aberto)) {
					boolean suces = pecasGenericasOrcamentoDAO.inserir(pecasOrcamento);
					System.out.println("inserir pecas orçamento :" + suces);
					
					atualizaTabelaOrcamento();
					limparCampos();
					txtProduto.requestFocus();
				} else {
					this.pecasGenericasOsDAO = new PecasGenericasOsDAO(conexaoLocal);
					boolean suces = pecasGenericasOsDAO.inserir(pecasOs);
					System.out.println("inserir pecas os :" + suces);
					
					atualizarTabelaOs();
					limparCampos();
					txtProduto.requestFocus();
				}
			}
		}
	}

	public void excluir() {
		Orcamento orcamento = new Orcamento(telaHome.tblListaId(), null, null, null, null, null, null, null, null, null);
		OrdemServico os = new OrdemServico(telaHome.tblListaId(), null, null, null, null, null, null, null, null, null, null);
		PecasGenericas pecasOrcamento = new PecasGenericas(pecas_id, null, null, null, null, null, orcamento);
		PecasGenericas pecasOs = new PecasGenericas(pecas_id, null, null, null, null, os, null);
		if (tbPecas.getSelectionModel().getSelectedItem() != null) {
			Alert alerta = new Alert(AlertType.CONFIRMATION);
			alerta.setTitle("Confirmação de EXCLUSÃO");
			alerta.setHeaderText("Voc� quer mesmo EXCLUIR o item selecionado ? ");
			Optional<ButtonType> escolha = alerta.showAndWait();

			if (escolha.get() == ButtonType.OK) {
				TelaHome telaHome = new TelaHome();
				String aberto = new String("Aberto");
				telaHome = new TelaHome();
				String tela = telaHome.ComboBox();
				System.out.println("telaHome : " + tela);
				if (tela.equalsIgnoreCase(aberto)) {
					this.pecasGenericasOrcamentoDAO = new PecasGenericasOrcamentoDAO(conexaoLocal);
					boolean sucesso = pecasGenericasOrcamentoDAO.apagarSelecionado(pecasOrcamento);
					System.out.println("sucesso excluir peca = " + sucesso);
					atualizaTabelaOrcamento();
					
				} else {
					this.pecasGenericasOsDAO = new PecasGenericasOsDAO(conexaoLocal);
					boolean sucesso = pecasGenericasOsDAO.apagarSelecionado(pecasOs);
					System.out.println("sucesso excluir peca = " + sucesso);
					atualizarTabelaOs();
					
				}

			} else {

			}
		} else {
			Alert alerta = new Alert(AlertType.CONFIRMATION);
			alerta.setTitle("Confirmação de EXCLUSÃO");
			alerta.setHeaderText("Selecione o item que deseja EXCLUIR ! ");
			alerta.showAndWait();
		}

	}

	public void confirmar() {
		Alert alerta = new Alert(AlertType.CONFIRMATION);
		alerta.setTitle("Confirmação de Inclusão");
		alerta.setHeaderText("Voc� quer mesmo Salvar ? ");
		alerta.setContentText("Todos os dados preenchidos serão Salvos \nVoc� tem certeza?");
		Optional<ButtonType> escolha = alerta.showAndWait();

		if (escolha.get() == ButtonType.OK) {
			String aberto = new String("Aberto");
			telaHome = new TelaHome();
			String tela = telaHome.ComboBox();
			System.out.println("telaHome : " + tela);
			Orcamento orcamento = new Orcamento(telaHome.tblListaId(), null, null, null, null, null, null, null, null, null);
			OrdemServico os = new OrdemServico(telaHome.tblListaId(), null, null, null, null, null, null, null, null, null, null);
			if (tela.equalsIgnoreCase(aberto)) {
				ListarPecasOrcamento();
				this.pecasGenericasOrcamentoDAO = new PecasGenericasOrcamentoDAO(conexaoLocal);
				PecasGenericas peca = new PecasGenericas(null, null, null, null, null, null, orcamento);
				boolean suce = pecasGenericasOrcamentoDAO.apagar(peca);
				System.out.println("excluindo itens da tabela temporaria de peças : " + suce);
				
				
			} else {
				ListarPecasOs();
				this.pecasGenericasOsDAO = new PecasGenericasOsDAO(conexaoLocal);
				PecasGenericas peca = new PecasGenericas(null, null, null, null, null, os, null);
				boolean suce = pecasGenericasOsDAO.apagar(peca);
				System.out.println("excluindo itens da tabela temporaria de peças : " + suce);
				
			}
			stage = (Stage) btnConfirmar.getScene().getWindow();
			stage.close();
		}

	}

	public void cancelar() {
		Alert alerta = new Alert(AlertType.CONFIRMATION);
		alerta.setTitle("Confirmacao de Cancelamento!");
		alerta.setHeaderText("Voce quer mesmo Cancelar ? ");
		alerta.setContentText("Todos os dados preenchidos serao perdidos \nVoce tem certeza?");
		Optional<ButtonType> escolha = alerta.showAndWait();
		if (escolha.get() == ButtonType.OK) {
			String aberto = new String("Aberto");
			telaHome = new TelaHome();
			String tela = telaHome.ComboBox();
			System.out.println("telaHome : " + tela);
			Orcamento orcamento = new Orcamento(telaHome.tblListaId(), null, null, null, null, null, null, null, null, null);
			OrdemServico os = new OrdemServico(telaHome.tblListaId(), null, null, null, null, null, null, null, null, null, null);
			if (tela.equalsIgnoreCase(aberto)) {
				this.pecasGenericasOrcamentoDAO = new PecasGenericasOrcamentoDAO(conexaoLocal);
				PecasGenericas peca = new PecasGenericas(null, null, null, null, null, null, orcamento);
				boolean suce = pecasGenericasOrcamentoDAO.apagarTodos(peca);
				System.out.println("excluindi itens da tabela temporaria de peças : " + suce);
				

			} else {
				this.pecasGenericasOsDAO = new PecasGenericasOsDAO(conexaoLocal);
				PecasGenericas peca = new PecasGenericas(null, null, null, null, null, os, null);
				boolean suce = pecasGenericasOsDAO.apagarTodos(peca);
				System.out.println("excluindo itens da tabela temporaria de peças : " + suce);
				
			}

			stage = (Stage) btnCancelar.getScene().getWindow();
			stage.close();
		}

	}

	public void voltarTela() {
		stage = (Stage) btnCancelar.getScene().getWindow();
		stage.close();
	}

	public void selecionarPeca(PecasGenericas pecas) {
		if (pecas != null) {
			pecas_id = Integer.valueOf(pecas.getId());
			System.out.println("pecas_id : " + pecas_id);
		}
	}

	public void atualizaTabelaOrcamento() {
		telaHome = new TelaHome();
		this.pecasOrcamentoDAO = new PecasOrcamentoDAO(conexaoLocal);
		clnNumero.setCellValueFactory(new PropertyValueFactory<>("id"));
		clnProduto.setCellValueFactory(new PropertyValueFactory<>("produto"));
		clnQuantidade.setCellValueFactory(new PropertyValueFactory<>("quantidade"));
		clnValorTotal.setCellValueFactory(new PropertyValueFactory<>("valorTotal"));
		clnvalorUnitario.setCellValueFactory(new PropertyValueFactory<>("valorUnitario"));
		ObservableList<PecasGenericas> observa = FXCollections
				.observableArrayList(pecasGenericasOrcamentoDAO.buscarIdPecas(telaHome.tblListaId()));
		tbPecas.setItems(observa);
		
	}

	public void atualizarTabelaOs() {
		telaHome = new TelaHome();
		this.pecasGenericasOsDAO = new PecasGenericasOsDAO(conexaoLocal);
		clnNumero.setCellValueFactory(new PropertyValueFactory<>("id"));
		clnProduto.setCellValueFactory(new PropertyValueFactory<>("produto"));
		clnQuantidade.setCellValueFactory(new PropertyValueFactory<>("quantidade"));
		clnValorTotal.setCellValueFactory(new PropertyValueFactory<>("valorTotal"));
		clnvalorUnitario.setCellValueFactory(new PropertyValueFactory<>("valorUnitario"));
		ObservableList<PecasGenericas> observa = FXCollections
				.observableArrayList(pecasGenericasOsDAO.buscarIdPecas(telaHome.tblListaId()));
		tbPecas.setItems(observa);
		
	}

	public void limparCampos() {
		txtProduto.setText("");
		txtQuantidade.setText("");
		txtValorUnitario.setText("");
	}

	public void ListarPecasOrcamento() {
		Alert dlg;
		this.pecasGenericasOrcamentoDAO = new PecasGenericasOrcamentoDAO(conexaoLocal);
		dlg = new Alert(AlertType.INFORMATION);
		dlg.setContentText("Aguarde enquanto adiciona as peças ao ORÇAMENTO !");
		dlg.showAndWait();
		telaHome = new TelaHome();
		Integer id = telaHome.tblListaId();
		for (PecasGenericas pecas : pecasGenericasOrcamentoDAO.buscarIdPecas(id)) {
			String nome = pecas.getProduto();
			Integer quantidade = pecas.getQuantidade();
			BigDecimal valor_unitario = pecas.getValorUnitario();
			BigDecimal valor_total = pecas.getValorTotal();
			Orcamento orcamento = new Orcamento(id, null, null, null, null, null, null, null, null, null);

			Pecas pecasOrcamento = new Pecas(null, nome, quantidade, valor_unitario, valor_total, null, orcamento);
			boolean sucesso = true;
			this.pecasOrcamentoDAO = new PecasOrcamentoDAO(conexaoLocal);
			if (sucesso)
				pecasOrcamentoDAO.inserir(pecasOrcamento);
			System.out.println("produto :" + nome);
			System.out.println("quantidade: " + quantidade);

		}
		dlg = new Alert(AlertType.INFORMATION);
		dlg.setContentText("Peças adicionadas com sucesso !");
		dlg.showAndWait();
		
		
	}

	public void ListarPecasOs() {
		Alert dlg;
		this.pecasGenericasOsDAO =new PecasGenericasOsDAO(conexaoLocal);
		dlg = new Alert(AlertType.INFORMATION);
		dlg.setContentText("Aguarde enquanto adiciona as peças a ORDEM DE SERVIÇO !");
		dlg.showAndWait();
		telaHome = new TelaHome();
		Integer id = telaHome.tblListaId();
		for (PecasGenericas pecas : pecasGenericasOsDAO.buscarIdPecas(id)) {
			String nome = pecas.getProduto();
			Integer quantidade = pecas.getQuantidade();
			BigDecimal valor_unitario = pecas.getValorUnitario();
			BigDecimal valor_total = pecas.getValorTotal();
			OrdemServico os = new OrdemServico(id, null, null, null, null, null, null, null, null, null, null);

			Pecas pecasOs = new Pecas(null, nome, quantidade, valor_unitario, valor_total, os, null);
			boolean sucesso = true;
			this.pecasOsDAO = new PecasOsDAO(conexaoLocal);
			if (sucesso)
				pecasOsDAO.inserir(pecasOs);
			System.out.println("produto :" + nome);
			System.out.println("quantidade: " + quantidade);

		}
		dlg = new Alert(AlertType.INFORMATION);
		dlg.setContentText("Peças adicionadas com sucesso !");
		dlg.showAndWait();
		
		
	}

	public boolean verificaPecasOs(String campo, Integer id) {
		Conexao conexao = ConfigBanco.novaConexao();
		boolean result = false;
		String sql = "SELECT COUNT(*) AS quant FROM pecas WHERE upper(nome)=? AND ordem_servico_id= " + id + "";
		try {
			PreparedStatement cmd = conexao.getConexao().prepareStatement(sql);
			cmd.setString(1, campo);
			ResultSet rs = cmd.executeQuery();

			if (rs.next() && rs.getInt("quant") > 0) {
				result = true;
			}

			cmd.close();

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return result;
	}

	public boolean verificaPecasOrcamento(String campo, Integer id) {
		Conexao conexao = ConfigBanco.novaConexao();
		boolean result = false;

		String sql = "SELECT COUNT(*) AS quant FROM pecas WHERE upper(nome)=? AND orcamento_id= " + id + "";
		try {
			PreparedStatement cmd = conexao.getConexao().prepareStatement(sql);
			cmd.setString(1, campo);
			ResultSet rs = cmd.executeQuery();

			if (rs.next() && rs.getInt("quant") > 0) {
				result = true;
			}

			cmd.close();

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return result;
	}

	public boolean verificaPecaGenericaOs(String campo, Integer id) throws SQLException {
		Conexao conexao = ConfigBanco.novaConexao();
		boolean result = false;

		String sql = "SELECT COUNT(*) AS quant FROM pecas_genericas WHERE upper(nome)=? AND ordem_servico_id= " + id
				+ "";
		try {
			PreparedStatement cmd = conexao.getConexao().prepareStatement(sql);
			cmd.setString(1, campo);
			ResultSet rs = cmd.executeQuery();

			if (rs.next() && rs.getInt("quant") > 0) {
				result = true;
			}

			cmd.close();

		} catch (SQLException e) {
			e.printStackTrace();
		}
		

		return result;
	}

	public boolean verificaPecaGenericaOrcamento(String campo, Integer id) throws SQLException {
		boolean result = false;

		String sql = "SELECT * FROM pecas_genericas WHERE nome = ? AND orcamento_id = " + id + "";

		PreparedStatement cmd = conexaoLocal.getConexao().prepareStatement(sql);
		cmd.setString(1, campo);
		ResultSet rs = cmd.executeQuery();
		if (rs.next()) {
			result = true;
		}

		
		return result;
	}
}
