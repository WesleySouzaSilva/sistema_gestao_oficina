package br.com.sistema.controll;

import java.io.IOException;
import java.math.BigDecimal;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;

import br.com.sistema.conexao.ConexaoLocal;
import br.com.sistema.listeners.ListenerParaMaiusculas;
import br.com.sistema.model.Orcamento;
import br.com.sistema.model.OrdemServico;
import br.com.sistema.model.Pagamento;
import br.com.sistema.model.Pecas;
import br.com.sistema.model.Pessoa;
import br.com.sistema.model.PessoaProperty;
import br.com.sistema.model.Relatorio;
import br.com.sistema.model.RelatorioOrcamento;
import br.com.sistema.model.RelatorioOs;
import br.com.sistema.model.Servico;
import br.com.sistema.model.TableViewProperty;
import br.com.sistema.model.Veiculo;
import br.com.sistema.model.dao.OrcamentoDAO;
import br.com.sistema.model.dao.OrcamentoGenericoDAO;
import br.com.sistema.model.dao.OrdemServicoDAO;
import br.com.sistema.model.dao.OrdemServicoGenericaDAO;
import br.com.sistema.model.dao.PagamentoDAO;
import br.com.sistema.model.dao.PecasOrcamentoDAO;
import br.com.sistema.model.dao.PecasOsDAO;
import br.com.sistema.model.dao.PessoaDAO;
import br.com.sistema.model.dao.PessoaPropertyDAO;
import br.com.sistema.model.dao.RelatorioOrcamentoDAO;
import br.com.sistema.model.dao.RelatorioOsDAO;
import br.com.sistema.model.dao.ServicoOrcamentoDAO;
import br.com.sistema.model.dao.ServicoOsDAO;
import br.com.sistema.model.dao.VeiculoDAO;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuItem;
import javafx.scene.control.Tab;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.Duration;
import net.sf.jasperreports.engine.JRException;

public class TelaHome {

	@FXML
	public Tab tabLista;

	@FXML
	private TableView<TableViewProperty> tblLista;

	@FXML
	private TableColumn<TableViewProperty, Integer> clnNumero;

	@FXML
	private TableColumn<TableViewProperty, Pessoa> clnCliente;

	@FXML
	private TableColumn<TableViewProperty, String> clnServico;

	@FXML
	private TableColumn<TableViewProperty, String> clnVeiculo;

	@FXML
	private TableColumn<TableViewProperty, String> clnChassis;

	@FXML
	private TableColumn<TableViewProperty, String> clnPlaca;

	@FXML
	private TableColumn<TableViewProperty, String> clnDataEntrada;

	@FXML
	private TableColumn<TableViewProperty, String> clnDataPrometida;

	@FXML
	private TableView<Servico> tblServico;

	@FXML
	private TableColumn<Servico, String> clnServicoTelaServico;

	@FXML
	private TableColumn<Servico, String> clnFuncionarioTelaServico;

	@FXML
	private TableColumn<Servico, String> clnDescricaoTelaServico;

	@FXML
	private TableColumn<Servico, Float> clnValorTelaServico;

	@FXML
	private Label lblValorTotalServico;

	@FXML
	private Label lblValorTotalPecas;

	@FXML
	private Label lblNome;

	@FXML
	private Label lblCpfCnpj;

	@FXML
	private Label lblRg;

	@FXML
	private Label lblDataNascimento;

	@FXML
	private Label lblSexo;

	@FXML
	private Label lblRua;

	@FXML
	private Label lblNumero;

	@FXML
	private Label lblBairro;

	@FXML
	private Label lblCep;

	@FXML
	private Label lblCidade;

	@FXML
	private Label lblEstado;

	@FXML
	private Label lblTelComercial;

	@FXML
	private Label lblTelCelular;

	@FXML
	private Label lblTelResidencial;

	@FXML
	private Label lblTelWhatsapp;

	@FXML
	private Label lblEmail;

	@FXML
	private Label lblEmailNfs;

	@FXML
	private Label lblMarca;

	@FXML
	private Label lblModelo;

	@FXML
	private Label lblCor;

	@FXML
	private Label lblPlaca;

	@FXML
	private Label lblAno;

	@FXML
	private Label lblChassis;

	@FXML
	private Label lblCombustivel;

	@FXML
	private Label lblKm;

	@FXML
	private TextField txtValorTotalPecasServico;

	@FXML
	private TableView<Pecas> tblPecas;

	@FXML
	private TableColumn<Pecas, Integer> clnCodigoTelaPecas;

	@FXML
	private TableColumn<Pecas, String> clnProdutoTelaPecas;

	@FXML
	private TableColumn<Pecas, Integer> clnQtdeTelaPecas;

	@FXML
	private TableColumn<Pecas, BigDecimal> clnValorUniTelaPecas;

	@FXML
	private TableColumn<Pecas, BigDecimal> clnValorTotalTelaPecas;

	@FXML
	private Button btnEditarPeca;

	@FXML
	private Button btnExcluirPeca;

	@FXML
	private Button btnEditarServico;

	@FXML
	private Button btnExcluirServico;

	@FXML
	private MenuItem menuEmpresa;

	@FXML
	private MenuItem menuFuncionario;

	@FXML
	private MenuItem menuUsuario;

	@FXML
	private MenuItem menuEditarDadosVeiculo;

	@FXML
	private MenuItem menuVoltarOs;

	@FXML
	private MenuItem menuEditarOs;

	@FXML
	private MenuItem menuClientes;

	@FXML
	private MenuItem menuAdicionarPeca;

	@FXML
	private MenuItem menuRemoverPeca;

	@FXML
	private MenuItem menuCancelarOs;

	@FXML
	private MenuItem menuNovoVeiculo;

	@FXML
	private MenuItem menuEditarVeiculo;

	@FXML
	private MenuItem menuNovoOrcamento;

	@FXML
	private MenuItem menuAprovarOrcamento;

	@FXML
	private MenuItem menuEditarOrcamento;

	@FXML
	private MenuItem menuCancelarOrcamento;

	@FXML
	private MenuItem menuNovaOs;

	@FXML
	private MenuItem menuAprovarOs;

	@FXML
	private MenuItem menuAdicionarServico;

	@FXML
	private MenuItem menuExcluirServico;

	@FXML
	private MenuItem menuAgenda;

	@FXML
	private MenuItem menuRelatorioServico;

	@FXML
	private MenuItem menuRelatorioPagamento;

	@FXML
	private MenuItem menuImprimir;

	@FXML
	private MenuItem menuRelatorioDespesas;

	@FXML
	private MenuItem menuRelatorioPecas;

	@FXML
	private MenuItem menuEditarItem;

	@FXML
	private MenuItem menuNovoItem;

	@FXML
	private TextField txtBuscar;

	@FXML
	private TextField txtObservacao;

	@FXML
	private Button btnPesquisar;

	@FXML
	private ComboBox<String> cmbOrcamentoOS;

	@FXML
	private ComboBox<String> cmbAbertoFechado;

	@FXML
	private ComboBox<String> cmbBuscar;

	@FXML
	private Label lblUsuario;

	@FXML
	private Label lblData;

	@FXML
	private Label lblHora;

	@FXML
	private Menu menuItens;

	private List<String> buscar = new ArrayList<>();
	private ObservableList<String> observaBusca;
	private static Integer orcamento_id_static;
	private static Integer pessoa_id;
	private VeiculoDAO veiculoDAO = null;
	private OrcamentoGenericoDAO orcamentoGenericoDAO = null;
	private OrcamentoDAO orcamentoDAO = null;
	private OrdemServicoDAO ordemServicoDAO = null;
	private OrdemServicoGenericaDAO ordemServicoGenericaDAO = null;
	private static Integer idOrcamento;
	private static Integer pessoa_buscar_id;
	private static Integer veiculo_buscar_id;
	private static Integer servico_id;
	private static Integer pecas_id;
	private PessoaPropertyDAO pessoaPropertyDAO = null;
	private ServicoOrcamentoDAO servicoOrcamentoDAO = null;
	private ServicoOsDAO servicoOsDAO = null;
	private PecasOrcamentoDAO pecasOrcamentoDAO = null;
	private RelatorioOrcamentoDAO relatorioOrcamentoDAO = null;
	private RelatorioOsDAO relatorioOsDAO = null;
	private PecasOsDAO pecasOsDAO = null;
	private String cmb;
	private static String cmb_static;
	private static Integer idOs;
	private TelaLogin telaLogin = null;
	private SimpleDateFormat formatador = new SimpleDateFormat("HH:mm:ss a");
	private Timeline timeline = null;
	Connection con = null;
	private BigDecimal somaPecas = null;
	private BigDecimal somaServico = null;
	private PagamentoDAO pagamentoDAO = null;
	private static BigDecimal valorTotal = null;

	private ConexaoLocal conexaoLocal = null;

	public void initialize() {

		conexaoLocal = Principal.getConexaoLocal();
		// ─── Responsividade: tblLista ────────────────────────────────────────────────
		configurarColunasTblLista();

		// ─── Responsividade: tblPecas e tblServico ──────────────────────────────────
		configurarColunasTblPecas();
		configurarColunasTblServico();

		cmb = new String();

		txtBuscar.textProperty().addListener(new ListenerParaMaiusculas(txtBuscar));
		telaLogin = new TelaLogin();
		lblUsuario.setText(telaLogin.permissaoUsuario());

		txtValorTotalPecasServico.setEditable(false);
		lblValorTotalPecas.setText("0.0");
		lblValorTotalServico.setText("0.0");

		textFieldInicial(txtBuscar);
		menuItens.setVisible(false);

		carregarCombobox(cmbOrcamentoOS, cmbAbertoFechado);
		comboBoxBuscar();

		menuNovoVeiculo.setOnAction(e -> {
			try {
				telaCadastroVeiculo();

			} catch (IOException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}

			tabInicial();
		});

		menuFuncionario.setOnAction(e -> {
			try {
				telaCadastroFuncionario();
			} catch (IOException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		});

		menuEmpresa.setOnAction(e -> {
			try {
				telaCadastroEmpresa();
			} catch (IOException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		});

		menuUsuario.setOnAction(e -> {
			try {
				telaCadastroUsuario();
			} catch (IOException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		});

		menuClientes.setOnAction(e -> {
			try {
				telaClientes();
			} catch (IOException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		});

		menuEditarDadosVeiculo.setOnAction(e -> {
			try {
				chamarTela("TelaEditarDadosVeiculo");
			} catch (IOException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		});

		menuAgenda.setOnAction(e -> {
			try {
				telaAgenda();
			} catch (IOException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}

			tabInicial();
		});

		menuRelatorioServico.setOnAction(e -> {
			try {

				telaRelatorioServico();

			} catch (IOException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}

			tabInicial();
		});

		menuRelatorioPagamento.setOnAction(e -> {
			try {

				telaRelatorioPagamento();

			} catch (IOException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}

			tabInicial();
		});

		menuRelatorioDespesas.setOnAction(e -> {
			try {

				telaRelatorioDespesa();

			} catch (IOException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}

			tabInicial();
		});

		menuRelatorioPecas.setOnAction(e -> {

			this.orcamentoDAO = new OrcamentoDAO(conexaoLocal);
			try {
				if (orcamentoDAO.permissaoUsuario(lblUsuario.getText())) {
					chamarTela("TelaRelatorioPecas");
				} else {
					Alert alert = new Alert(AlertType.WARNING);
					alert.setTitle("Permissão do Usuario ");
					alert.setContentText("Acesso negado !\nVoc� não tem permissao para acessar os Relatorios !");
					alert.showAndWait();
				}
			} catch (SQLException | IOException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}

		});

		menuNovaOs.setOnAction(e -> {
			try {
				telaOrdemServico();
			} catch (IOException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			tabInicial();
		});
		menuNovoOrcamento.setOnAction(e -> {
			try {
				telaOrcamento();
			} catch (IOException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			tabInicial();
		});

		menuCancelarOrcamento.setOnAction(e -> {
			acaoOrcamentoCancelar();
			tabInicial();

		});

		menuCancelarOs.setOnAction(e -> {
			acaoOsCancelar();
			tabInicial();

		});

		menuAprovarOrcamento.setOnAction(e -> {
			try {
				acaoOrcamentoAprovar();

			} catch (SQLException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			tabInicial();
		});

		menuAprovarOs.setOnAction(e -> {
			try {
				acaoOsAprovar();

			} catch (IOException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			tabInicial();
		});

		menuAdicionarServico.setOnAction(e -> {
			try {
				if (idOrcamento != null) {
					telaServico();
				} else {
					Alert alert = new Alert(AlertType.ERROR);
					alert.setTitle("Inclusão de Serviço");
					alert.setContentText("Selecione um Orçamento/Ordem Serviço, para adicionar serviço");
					alert.showAndWait();
				}
			} catch (IOException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}

			tabInicial();

		});

		menuNovoItem.setOnAction(e -> {
			try {
				telaCadastroItem();

			} catch (IOException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			tabInicial();
		});

		menuImprimir.setOnAction(e -> {

			if (tblLista.getSelectionModel().getSelectedItem() != null) {
				String cmbOs = cmbOrcamentoOS.getValue().toString();
				switch (cmbOs) {
				case "Orcamento":

					try {
						imprimirOrcamento();
						tabInicial();
					} catch (JRException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					} catch (SQLException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}

					break;

				case "Ordem Servico":
					try {
						imprimirOs();
						tabInicial();
					} catch (JRException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					} catch (SQLException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}
					break;

				default:
					break;
				}
			} else {
				Alert alert = new Alert(AlertType.ERROR);
				alert.setTitle("Confirmação de Impressão");
				alert.setContentText("Selecione um item da tabela para Imprimir");
				alert.showAndWait();
			}
		});

		btnPesquisar.setOnAction(e -> {
			tabInicial();
			preencherTabela();

		});

		txtBuscar.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					preencherTabela();

				}

			}
		});

		tblLista.getSelectionModel().selectedItemProperty()
				.addListener((observable, oldValue, newValue) -> selecionarPessoa((TableViewProperty) newValue));

		tblServico.getSelectionModel().selectedItemProperty()
				.addListener((observable, oldValue, newValue) -> selecionarServico((Servico) newValue));

		tblPecas.getSelectionModel().selectedItemProperty()
				.addListener((observable, oldValue, newValue) -> selecionarPeca((Pecas) newValue));

		tblLista.setOnMouseClicked(e -> {
			if (tblLista.getSelectionModel().getSelectedItem() != null) {
				String cmb = cmbOrcamentoOS.getValue().toString();
				System.out.println("cmb buscar : " + cmb);

				switch (cmb) {
				case "Orcamento":
					buscarIdVeiculoOrcamento();
					buscarIdPessoaOrcamento();
					this.orcamentoDAO = new OrcamentoDAO(conexaoLocal);
					txtObservacao.setText(orcamentoDAO.getObservacao("orcamento", idOrcamento));
					break;

				case "Ordem Servico":
					buscarIdVeiculoOs();
					buscarIdPessoaOs();
					this.orcamentoDAO = new OrcamentoDAO(conexaoLocal);
					txtObservacao.setText(orcamentoDAO.getObservacao("ordem_servico", idOrcamento));
					break;
				default:
					break;
				}

				acaoPreencherLabelsPessoa();
				buscarVeiculo();
				listarServico();
				listarPecas();
				if (lblValorTotalPecas.getText().isEmpty() || lblValorTotalPecas.getText() == null
						|| lblValorTotalPecas.getText().equalsIgnoreCase("null")) {
					somaPecas = new BigDecimal("0.0");
					lblValorTotalPecas.setText(String.valueOf(somaPecas));
					txtValorTotalPecasServico.setText(String.valueOf(somaServico));

				} else {
					somaPecas = new BigDecimal(lblValorTotalPecas.getText());
				}

				if (lblValorTotalServico.getText().isEmpty() || lblValorTotalServico.getText() == null
						|| lblValorTotalServico.getText().equalsIgnoreCase("null")) {
					somaServico = new BigDecimal("0.0");
					lblValorTotalServico.setText(String.valueOf(somaServico));
					txtValorTotalPecasServico.setText(String.valueOf(somaServico));
				} else {
					somaServico = new BigDecimal(lblValorTotalServico.getText());
				}
				txtValorTotalPecasServico.setText(String.valueOf(somaPecas.add(somaServico)));
				valorTotal = somaPecas.add(somaServico);
			} else {
				Alert dlg = new Alert(AlertType.INFORMATION);
				ValidationFields.checkEmptyFields(tblLista);
				dlg.setContentText("selecione um item da tabela!!!");
				dlg.showAndWait();
				tblLista.requestFocus();
			}

		});

		btnEditarServico.setOnAction(e -> {
			if (tblServico.getSelectionModel().getSelectedItem() != null) {
				try {
					chamarTelaComAtualizacao("TelaEditarServico", controlador -> {
						((TelaEditarServico) controlador).setCallback(this::listarServico);
					});
				} catch (IOException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}

			} else {
				Alert dlg = new Alert(AlertType.WARNING);
				ValidationFields.checkEmptyFields(tblServico);
				dlg.setContentText("selecione o servico que deseja excluir!!!");
				dlg.showAndWait();
				btnEditarServico.requestFocus();
				return;
			}
		});

		btnEditarPeca.setOnAction(e -> {
			if (tblPecas.getSelectionModel().getSelectedItem() != null) {
				try {
					chamarTelaComAtualizacao("TelaEditarPecas", controlador -> {
						((TelaEditarPecas) controlador).setCallback(this::listarPecas);
					});
				} catch (IOException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}

			} else {
				Alert dlg = new Alert(AlertType.WARNING);
				ValidationFields.checkEmptyFields(tblServico);
				dlg.setContentText("selecione a peca que deseja editar!!!");
				dlg.showAndWait();
				btnEditarPeca.requestFocus();
				return;
			}
		});

		btnExcluirServico.setOnAction(e -> {
			if (tblServico.getSelectionModel().getSelectedItem() != null) {
				excluirServico();

			} else {
				Alert dlg = new Alert(AlertType.INFORMATION);
				ValidationFields.checkEmptyFields(tblServico);
				dlg.setContentText("selecione o servico que deseja excluir!!!");
				dlg.showAndWait();
			}

		});

		btnExcluirPeca.setOnAction(e -> {
			if (tblPecas.getSelectionModel().getSelectedItem() != null) {
				excluirPeca();

			} else {
				Alert dlg = new Alert(AlertType.INFORMATION);
				ValidationFields.checkEmptyFields(tblPecas);
				dlg.setContentText("selecione a peca que deseja excluir!!!");
				dlg.showAndWait();
			}
		});

		menuEditarVeiculo.setOnAction(e -> {
			try {
				telaEditarVeiculo();
			} catch (IOException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		});

		menuAdicionarPeca.setOnAction(e -> {
			try {
				if (idOrcamento != null) {
					telaPecas();
				} else {
					Alert alert = new Alert(AlertType.ERROR);
					alert.setTitle("Inclusão de Peças");
					alert.setContentText("Selecione um Orçamento/Ordem Serviço, para adicionar peças");
					alert.showAndWait();
				}
			} catch (IOException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}

		});
		Date data = new Date();
		SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy");
		String dataRecebida = format.format(data);
		lblData.setText(dataRecebida);

		KeyFrame frame = new KeyFrame(Duration.millis(1000), e -> atualizaHoras());
		timeline = new Timeline(frame);
		timeline.setCycleCount(Timeline.INDEFINITE);
		timeline.play();

		cmbOrcamentoOS.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					cmbAbertoFechado.requestFocus();
					return;
				}

			}
		});

		cmbAbertoFechado.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					cmbBuscar.requestFocus();
					return;
				}

			}
		});

		cmbBuscar.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					txtBuscar.requestFocus();
					return;
				}

			}
		});

		txtBuscar.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					preencherTabela();

				}

			}
		});

		menuVoltarOs.setOnAction(e -> {
			voltarOs();
		});

		menuEditarOrcamento.setOnAction(e -> {
			if (cmbAbertoFechado.getValue() != null) {
				if (cmbAbertoFechado.getValue().equals("Aberto")) {
					try {
						editarOrcamentoOs(cmbOrcamentoOS.getValue().toString());
					} catch (IOException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}
				} else {
					Alert dlg = new Alert(AlertType.WARNING);
					dlg.setContentText("So � possivel EDITAR Orçamento ABERTO!");
					dlg.showAndWait();
					return;
				}
			} else {
				Alert dlg = new Alert(AlertType.WARNING);
				dlg.setContentText("Selecione o Orçamento que deseja EDITAR!");
				dlg.showAndWait();
				return;
			}

		});

		menuEditarOs.setOnAction(e -> {
			if (cmbAbertoFechado.getValue() != null) {
				if (cmbAbertoFechado.getValue().toString().equalsIgnoreCase("Aberta")) {
					try {
						editarOrcamentoOs(cmbOrcamentoOS.getValue().toString());
					} catch (IOException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}
				} else {
					Alert dlg = new Alert(AlertType.WARNING);
					dlg.setContentText("So � possivel EDITAR Ordem Serviço ABERTO!");
					dlg.showAndWait();
					return;
				}

			} else {
				Alert dlg = new Alert(AlertType.WARNING);
				dlg.setContentText("Selecione a Ordem de Serviço que deseja EDITAR!");
				dlg.showAndWait();
				return;
			}

		});
	}

	private void carregarCombobox(ComboBox<String> comboTipo, ComboBox<String> comboSituacao) {
		// Lista de tipos
		Map<Integer, String> tipos = new HashMap<>();
		tipos.put(1, "Orcamento");
		tipos.put(2, "Ordem Servico");

		// Lista de situações agrupadas por tipo_id
		Map<Integer, List<String>> situacoes = new HashMap<>();
		situacoes.put(1, Arrays.asList("Aberto", "Aprovado", "Cancelado"));
		situacoes.put(2, Arrays.asList("Aberta", "Fechada", "Cancelada"));

		// Preenche o primeiro combobox com os tipos
		ObservableList<String> listaTipos = FXCollections.observableArrayList(tipos.values());
		comboTipo.setItems(listaTipos);

		// Listener para atualizar o segundo combobox conforme seleção
		comboTipo.setOnAction(event -> {
			String tipoSelecionado = comboTipo.getSelectionModel().getSelectedItem();
			Integer tipoId = tipos.entrySet().stream().filter(entry -> entry.getValue().equals(tipoSelecionado))
					.map(Map.Entry::getKey).findFirst().orElse(null);

			if (tipoId != null) {
				List<String> lista = situacoes.get(tipoId);
				comboSituacao.setItems(FXCollections.observableArrayList(lista));
				// Situação automática: "Aberto" para Orcamento e "Aberta" para Ordem Servico
				comboSituacao.getSelectionModel().selectFirst();
				// Facilidade: ao escolher o Tipo, dispara a pesquisa automaticamente
				pesquisaAutomaticaPorTipo();
			}
		});
	}

	/**
	 * Facilidade de uso: como Situação e Buscar já recebem valor automático, ao escolher o
	 * Tipo a pesquisa é disparada sozinha. Nunca exibe erro/mensagem: se algum dos combos
	 * ainda não estiver preenchido, simplesmente não faz nada (não atrapalha o usuário que
	 * selecionar os campos em outra ordem).
	 */
	private void pesquisaAutomaticaPorTipo() {
		if (cmbOrcamentoOS.getValue() == null || cmbAbertoFechado.getValue() == null
				|| cmbBuscar.getValue() == null) {
			return;
		}
		tabInicial();
		preencherTabela();
	}

	public String comboBoxOrtcamentoOs() {
		return cmbOrcamentoOS.getValue().toString();
	}

	public void voltarOs() {
		if (tblLista.getSelectionModel().getSelectedItem() == null) {
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Selecione a O.S. que deseja voltar!");
			dlg.showAndWait();
			tblLista.requestFocus();
			return;
		} else {
			String aberta = new String("Aberta");
			OrdemServico os = new OrdemServico(orcamento_id_static, null, null, aberta, null, null, null, null, null,
					null, null);
			Pagamento pagamento = new Pagamento();
			pagamento.setOs(os);

			boolean sucess1 = true;
			if (sucess1) {
				Alert alerta = new Alert(AlertType.CONFIRMATION);
				alerta.setTitle("Confirmação de INCLUSÃO");
				alerta.setHeaderText("Voc� quer mesmo voltar a Ordem Serviço Selecionada ? ");
				alerta.setContentText(
						"A Ordem de Serviço " + orcamento_id_static + " ser� atualizada!" + "\nVoc� tem certeza?");
				Optional<ButtonType> escolha = alerta.showAndWait();

				if (escolha.get() == ButtonType.OK) {
					this.ordemServicoDAO = new OrdemServicoDAO(conexaoLocal);
					this.pagamentoDAO = new PagamentoDAO(conexaoLocal);
					boolean suce = pagamentoDAO.apagar(pagamento);
					boolean sucesso = ordemServicoDAO.atualizarCancelado(os);
					System.out.println("sucesso voltar os : " + sucesso);
					System.out.println("sucesso apagar pagamento : " + suce);

					preencherTabela();

				}

			} else {
				Alert alert = new Alert(AlertType.ERROR);
				alert.setTitle("Confirmação de INCLUSÃO");
				alert.setHeaderText("Erro ao cadastrar um novo cliente! ");
			}

		}
	}

	public void comboBoxBuscar() {
		String numero = new String("Numero");
		String placa = new String("Placa");
		String chassis = new String("Chassis");
		String cliente = new String("Cliente");
		String servico = new String("Servico");

		buscar.add(numero);
		buscar.add(placa);
		buscar.add(cliente);
		buscar.add(chassis);
		buscar.add(servico);

		observaBusca = FXCollections.observableArrayList(buscar);
		cmbBuscar.setItems(observaBusca);
		// Busca automática: "Numero"
		cmbBuscar.getSelectionModel().selectFirst();

	}

	public void telaCadastroItem() throws IOException {
		Stage stage = new Stage();
		Image image = new Image("/br/com/sistema/icones/W3.png");

		stage.setTitle("Sistema Cadastro Empresa");
		stage.getIcons().add(image);
		URL FXML = this.getClass().getResource("/br/com/sistema/view/TelaCadastroItens.fxml");

		Parent painel = (Parent) FXMLLoader.load(FXML);
		stage.setScene(new Scene(painel));
		stage.initModality(Modality.APPLICATION_MODAL);
		stage.show();
		stage.setResizable(false);
	}

	public void telaCadastroEmpresa() throws IOException {
		Stage stage = new Stage();
		Image image = new Image("/br/com/sistema/icones/W3.png");

		stage.setTitle("Sistema Cadastro Empresa");
		stage.getIcons().add(image);
		URL FXML = this.getClass().getResource("/br/com/sistema/view/TelaPrincipalEmpresa.fxml");

		Parent painel = (Parent) FXMLLoader.load(FXML);
		stage.setScene(new Scene(painel));
		stage.initModality(Modality.APPLICATION_MODAL);
		stage.show();
		stage.setResizable(false);
	}

	public void chamarTela(String tela) throws IOException {
		Stage stage = new Stage();
		Image image = new Image("/br/com/sistema/icones/W3.png");

		stage.setTitle("Sistema Cadastro Empresa");
		stage.getIcons().add(image);
		URL FXML = this.getClass().getResource("/br/com/sistema/view/" + tela + ".fxml");

		Parent painel = (Parent) FXMLLoader.load(FXML);
		stage.setScene(new Scene(painel));
		stage.initModality(Modality.APPLICATION_MODAL);
		stage.show();
		stage.setResizable(false);
	}

	public void telaCadastroUsuario() throws IOException {
		Stage stage = new Stage();
		Image image = new Image("/br/com/sistema/icones/W3.png");

		stage.setTitle("Sistema Cadastro de Usuario");
		stage.getIcons().add(image);
		URL FXML = this.getClass().getResource("/br/com/sistema/view/TelaUsuarioPrincipal.fxml");

		Parent painel = (Parent) FXMLLoader.load(FXML);
		stage.setScene(new Scene(painel));
		stage.initModality(Modality.APPLICATION_MODAL);
		stage.show();
		stage.setResizable(false);
	}

	public void telaCadastroFuncionario() throws IOException {
		Stage stage = new Stage();
		Image image = new Image("/br/com/sistema/icones/W3.png");

		stage.setTitle("Sistema Ordem de Serviço");
		stage.getIcons().add(image);
		URL FXML = this.getClass().getResource("/br/com/sistema/view/TelaFuncionarioPrincipal.fxml");

		Parent painel = (Parent) FXMLLoader.load(FXML);
		stage.setScene(new Scene(painel));
		stage.initModality(Modality.APPLICATION_MODAL);
		stage.show();
		stage.setResizable(false);
	}

	public void telaClientes() throws IOException {
		Stage stage = new Stage();
		Image image = new Image("/br/com/sistema/icones/W3.png");

		stage.setTitle("Sistema Cadastro de Clientes");
		stage.getIcons().add(image);
		URL FXML = this.getClass().getResource("/br/com/sistema/view/TelaPrincipalClientes.fxml");

		Parent painel = (Parent) FXMLLoader.load(FXML);
		stage.setScene(new Scene(painel));
		stage.initModality(Modality.APPLICATION_MODAL);
		stage.show();
		stage.setResizable(false);
	}

	public void telaCadastroVeiculo() throws IOException {
		Stage stage = new Stage();
		Image image = new Image("/br/com/sistema/icones/W3.png");

		stage.setTitle("Sistema Ordem de Serviço");
		stage.getIcons().add(image);
		URL FXML = this.getClass().getResource("/br/com/sistema/view/TelaCadastroVeiculo.fxml");

		Parent painel = (Parent) FXMLLoader.load(FXML);
		stage.setScene(new Scene(painel));
		stage.initModality(Modality.APPLICATION_MODAL);
		stage.show();
		stage.setResizable(false);
	}

	public void telaEditarVeiculo() throws IOException {
		Stage stage = new Stage();
		Image image = new Image("/br/com/sistema/icones/W3.png");

		stage.setTitle("Sistema Ordem de Serviço");
		stage.getIcons().add(image);
		URL FXML = this.getClass().getResource("/br/com/sistema/view/TelaEditarVeiculo.fxml");

		Parent painel = (Parent) FXMLLoader.load(FXML);
		stage.setScene(new Scene(painel));
		stage.initModality(Modality.APPLICATION_MODAL);
		stage.show();
		stage.setResizable(false);
	}

	public void telaOrcamento() throws IOException {
		Stage stage = new Stage();
		Image image = new Image("/br/com/sistema/icones/W3.png");

		stage.setTitle("Sistema Ordem de Serviço");
		stage.getIcons().add(image);
		URL FXML = this.getClass().getResource("/br/com/sistema/view/TelaOrcamento.fxml");

		Parent painel = (Parent) FXMLLoader.load(FXML);
		stage.setScene(new Scene(painel));
		stage.initModality(Modality.APPLICATION_MODAL);
		stage.show();
		stage.setResizable(false);
	}

	public void telaOrdemServico() throws IOException {
		Stage stage = new Stage();
		Image image = new Image("/br/com/sistema/icones/W3.png");

		stage.setTitle("Sistema Ordem de Serviço");
		stage.getIcons().add(image);
		URL FXML = this.getClass().getResource("/br/com/sistema/view/TelaOrdemServico.fxml");

		Parent painel = (Parent) FXMLLoader.load(FXML);
		stage.setScene(new Scene(painel));
		stage.initModality(Modality.APPLICATION_MODAL);
		stage.show();
		stage.setResizable(false);
	}

	public void telaServico() throws IOException {
		Stage stage = new Stage();
		Image image = new Image("/br/com/sistema/icones/W3.png");

		stage.setTitle("Sistema Ordem de Serviço");
		stage.getIcons().add(image);
		URL FXML = this.getClass().getResource("/br/com/sistema/view/TelaServico.fxml");

		Parent painel = (Parent) FXMLLoader.load(FXML);
		stage.setScene(new Scene(painel));
		stage.initModality(Modality.APPLICATION_MODAL);
		stage.show();
		stage.setResizable(false);
	}

	public void telaComissoes() throws IOException {
		Stage stage = new Stage();
		Image image = new Image("/br/com/sistema/icones/W3.png");

		stage.setTitle("Sistema Ordem de Serviço");
		stage.getIcons().add(image);
		URL FXML = this.getClass().getResource("/br/com/sistema/view/TelaRelatorioComissoes.fxml");

		Parent painel = (Parent) FXMLLoader.load(FXML);
		stage.setScene(new Scene(painel));
		stage.initModality(Modality.APPLICATION_MODAL);
		stage.show();
		stage.setResizable(false);
	}

	public void telaAgenda() throws IOException {
		Stage stage = new Stage();
		Image image = new Image("/br/com/sistema/icones/W3.png");

		stage.setTitle("Sistema Ordem de Serviço");
		stage.getIcons().add(image);
		URL FXML = this.getClass().getResource("/br/com/sistema/view/TelaAgenda.fxml");

		Parent painel = (Parent) FXMLLoader.load(FXML);
		stage.setScene(new Scene(painel));
		stage.initModality(Modality.APPLICATION_MODAL);
		stage.show();
		stage.setResizable(false);
	}

	public void telaRelatorioPagamento() throws IOException {
		Stage stage = new Stage();
		Image image = new Image("/br/com/sistema/icones/W3.png");

		stage.setTitle("Sistema Ordem de Serviço");
		stage.getIcons().add(image);
		URL FXML = this.getClass().getResource("/br/com/sistema/view/TelaRelatorioPagamento.fxml");

		Parent painel = (Parent) FXMLLoader.load(FXML);
		stage.setScene(new Scene(painel));
		stage.initModality(Modality.APPLICATION_MODAL);
		stage.show();
		stage.setResizable(true);
		stage.setMaximized(true);
	}

	public void telaRelatorioDespesa() throws IOException {
		Stage stage = new Stage();
		Image image = new Image("/br/com/sistema/icones/W3.png");

		stage.setTitle("Sistema Ordem de Serviço");
		stage.getIcons().add(image);
		URL FXML = this.getClass().getResource("/br/com/sistema/view/TelaRelatorioDespesas.fxml");

		Parent painel = (Parent) FXMLLoader.load(FXML);
		stage.setScene(new Scene(painel));
		stage.initModality(Modality.APPLICATION_MODAL);
		stage.show();
		stage.setResizable(false);
	}

	public void telaRelatorioServico() throws IOException {
		Stage stage = new Stage();
		Image image = new Image("/br/com/sistema/icones/W3.png");

		stage.setTitle("Sistema Ordem de Serviço");
		stage.getIcons().add(image);
		URL FXML = this.getClass().getResource("/br/com/sistema/view/TelaRelatorioServico.fxml");

		Parent painel = (Parent) FXMLLoader.load(FXML);
		stage.setScene(new Scene(painel));
		stage.initModality(Modality.APPLICATION_MODAL);
		stage.show();
		stage.setResizable(false);
	}

	public void telaRelatorioCaixa() throws IOException {
		Stage stage = new Stage();
		Image image = new Image("/br/com/sistema/icones/W3.png");

		stage.setTitle("Sistema Ordem de Serviço");
		stage.getIcons().add(image);
		URL FXML = this.getClass().getResource("/br/com/sistema/view/TelaRelatorioCaixa.fxml");

		Parent painel = (Parent) FXMLLoader.load(FXML);
		stage.setScene(new Scene(painel));
		stage.initModality(Modality.APPLICATION_MODAL);
		stage.show();
		stage.setResizable(false);
	}

	public void telaPecas() throws IOException {
		Stage stage = new Stage();
		Image image = new Image("/br/com/sistema/icones/W3.png");

		stage.setTitle("Sistema Ordem de Serviço");
		stage.getIcons().add(image);
		URL FXML = this.getClass().getResource("/br/com/sistema/view/TelaPecas.fxml");

		Parent painel = (Parent) FXMLLoader.load(FXML);
		stage.setScene(new Scene(painel));
		stage.initModality(Modality.APPLICATION_MODAL);
		stage.show();
		stage.setResizable(false);
	}

	public void acaoBuscarCliente() {
		PessoaDAO pessoaDAO = new PessoaDAO(conexaoLocal);
		for (Pessoa pessoa : pessoaDAO.buscarIdServico(pessoa_id)) {
			lblNome.setText(pessoa.getNome());
			lblCpfCnpj.setText(pessoa.getCpfcnpj());
			SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
			if (pessoa.getDataNascimento() == null) {
				lblData.setText("");
			} else {
				String dataFormatada = formatter.format(pessoa.getDataNascimento());
				lblData.setText(dataFormatada);
			}
			lblBairro.setText(pessoa.getEndereco().getBairro());
			lblCep.setText(pessoa.getEndereco().getCep());
			lblCidade.setText(pessoa.getEndereco().getCidade());
			lblEmail.setText(pessoa.getEmail().getEmail());
			lblEmailNfs.setText(pessoa.getEmail().getEmailNFS());
			lblRua.setText(pessoa.getEndereco().getRua());
			lblEstado.setText(pessoa.getEndereco().getUf());
			lblNumero.setText(pessoa.getEndereco().getNumero());
			lblSexo.setText(pessoa.getSexo());
			lblTelCelular.setText(pessoa.getTelefone().getTelCelular());
			lblTelComercial.setText(pessoa.getTelefone().getTelComercial());
			lblTelResidencial.setText(pessoa.getTelefone().getTelResidencial());
			lblTelWhatsapp.setText(pessoa.getTelefone().getTelWhatsapp());
			lblRg.setText(pessoa.getRg());
		}

	}

	public Integer pessoaId() {
		return pessoa_id;
	}

	public Integer tabelaId() {
		return orcamento_id_static;
	}

	public void limparCampos() {
		lblBairro.setText("");
		lblCep.setText("");
		lblCidade.setText("");
		lblCpfCnpj.setText("");
		lblData.setText("");
		lblEmail.setText("");
		lblEmailNfs.setText("");
		lblEstado.setText("");
		lblNome.setText("");
		lblNumero.setText("");
		lblRg.setText("");
		lblRua.setText("");
		lblSexo.setText("");
		lblTelCelular.setText("");
		lblTelComercial.setText("");
		lblTelResidencial.setText("");
		lblTelWhatsapp.setText("");
		tblServico.getItems().clear();
		lblValorTotalServico.setText("");

	}

	public void preencherTabela() {
		String cmbBusca = null;
		if (cmbOrcamentoOS.getValue() == null) {
			Alert dlg = new Alert(AlertType.INFORMATION);
			ValidationFields.checkEmptyFields(cmbOrcamentoOS);
			dlg.setContentText("selecione o campo TIPO!!!");
			dlg.showAndWait();
			cmbOrcamentoOS.requestFocus();
			return;
		} else {

		}
		if (cmbAbertoFechado.getValue() == null) {
			Alert dlg = new Alert(AlertType.INFORMATION);
			ValidationFields.checkEmptyFields(cmbAbertoFechado);
			dlg.setContentText("selecione o campo SITUAÇÃO!!!");
			dlg.showAndWait();
			cmbAbertoFechado.requestFocus();

			return;

		} else {
			cmb = cmbAbertoFechado.getValue().toString();
		}

		if (cmbBuscar.getValue() == null) {
			Alert dlg = new Alert(AlertType.INFORMATION);
			ValidationFields.checkEmptyFields(cmbBuscar);
			dlg.setContentText("selecione o campo Buscar!!!");
			dlg.showAndWait();
			cmbBuscar.requestFocus();
			return;

		} else {
			this.orcamentoGenericoDAO = new OrcamentoGenericoDAO(conexaoLocal);
			this.ordemServicoGenericaDAO = new OrdemServicoGenericaDAO(conexaoLocal);
			clnNumero.setCellValueFactory(new PropertyValueFactory<TableViewProperty, Integer>("id"));
			clnCliente.setCellValueFactory(new PropertyValueFactory<TableViewProperty, Pessoa>("cliente"));
			clnServico.setCellValueFactory(new PropertyValueFactory<TableViewProperty, String>("servico"));
			clnVeiculo.setCellValueFactory(new PropertyValueFactory<TableViewProperty, String>("veiculo"));
			clnChassis.setCellValueFactory(new PropertyValueFactory<TableViewProperty, String>("chassis"));
			clnPlaca.setCellValueFactory(new PropertyValueFactory<TableViewProperty, String>("placa"));
			clnDataEntrada.setCellValueFactory(new PropertyValueFactory<TableViewProperty, String>("data_entrada"));
			clnDataPrometida.setCellValueFactory(new PropertyValueFactory<TableViewProperty, String>("data_prometida"));
			cmbBusca = cmbBuscar.getValue();
			switch (cmb) {
			case "Aberto":
				tblLista.getItems().clear();
				System.out.println("switch : Aberto");

				menuAprovarOs.setDisable(true);
				menuCancelarOs.setDisable(true);
				menuAprovarOrcamento.setDisable(false);
				menuCancelarOrcamento.setDisable(false);
				menuExcluirServico.setDisable(false);
				menuAdicionarServico.setDisable(false);
				menuAdicionarPeca.setDisable(false);
				menuRemoverPeca.setDisable(false);
				switch (cmbBusca) {
				case "Numero":
					if (txtBuscar.getText() == null || txtBuscar.getText().isEmpty()) {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(buscarOrcamentoAbertoNumero());
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					} else {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(buscarOrcamentoAbertoNumero(txtBuscar));
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					}
					break;

				case "Placa":
					if (txtBuscar.getText() == null || txtBuscar.getText().isEmpty()) {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(buscarOrcamentoAbertoPlaca());
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					} else {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(buscarOrcamentoAbertoPlaca(txtBuscar));
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					}
					break;

				case "Cliente":
					if (txtBuscar.getText() == null || txtBuscar.getText().isEmpty()) {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(buscarOrcamentoAbertoCliente());
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					} else {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(buscarOrcamentoAbertoCliente(txtBuscar));
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					}
					break;

				case "Chassis":
					if (txtBuscar.getText() == null || txtBuscar.getText().isEmpty()) {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(buscarOrcamentoAbertoChassis());
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					} else {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(buscarOrcamentoAbertoChassis(txtBuscar));
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					}
					break;

				case "Serviço":

					if (txtBuscar.getText() == null || txtBuscar.getText().isEmpty()) {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(buscarOrcamentoAbertoServico());
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					} else {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(buscarOrcamentoAbertoServico(txtBuscar));
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					}
					break;

				default:
					break;
				}
				break;

			case "Aprovado":
				tblLista.getItems().clear();
				System.out.println("switch : Aprovado");
				menuAprovarOs.setDisable(true);
				menuCancelarOs.setDisable(true);
				menuAprovarOrcamento.setDisable(true);
				menuCancelarOrcamento.setDisable(true);
				menuAdicionarServico.setDisable(true);
				menuExcluirServico.setDisable(true);
				menuAdicionarPeca.setDisable(true);
				menuRemoverPeca.setDisable(true);

				switch (cmbBusca) {
				case "Numero":
					if (txtBuscar.getText() == null || txtBuscar.getText().isEmpty()) {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(buscarOrcamentoAprovadoNumero());
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					} else {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(buscarOrcamentoAprovadoNumero(txtBuscar));
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					}
					break;

				case "Placa":
					if (txtBuscar.getText() == null || txtBuscar.getText().isEmpty()) {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(buscarOrcamentoAprovadoPlaca());
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					} else {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(buscarOrcamentoAprovadoPlaca(txtBuscar));
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					}
					break;

				case "Cliente":
					if (txtBuscar.getText() == null || txtBuscar.getText().isEmpty()) {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(buscarOrcamentoAprovadoCliente());
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					} else {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(buscarOrcamentoAprovadoCliente(txtBuscar));
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					}
					break;

				case "Chassis":
					if (txtBuscar.getText() == null || txtBuscar.getText().isEmpty()) {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(buscarOrcamentoAprovadoChassis());
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					} else {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(buscarOrcamentoAprovadoChassis(txtBuscar));
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					}
					break;

				case "Serviço":

					if (txtBuscar.getText() == null || txtBuscar.getText().isEmpty()) {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(buscarOrcamentoAprovadoServico());
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					} else {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(buscarOrcamentoAprovadoServico(txtBuscar));
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					}
					break;

				default:
					break;
				}
				break;

			case "Cancelado":
				tblLista.getItems().clear();
				System.out.println("switch : Cancelado");
				menuAprovarOs.setDisable(true);
				menuCancelarOs.setDisable(true);
				menuAprovarOrcamento.setDisable(true);
				menuCancelarOrcamento.setDisable(true);
				menuAdicionarServico.setDisable(true);
				menuExcluirServico.setDisable(true);
				menuAdicionarPeca.setDisable(true);
				menuRemoverPeca.setDisable(true);
				switch (cmbBusca) {
				case "Numero":
					if (txtBuscar.getText() == null || txtBuscar.getText().isEmpty()) {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(buscarOrcamentoCanceladoNumero());
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					} else {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(buscarOrcamentoCanceladoNumero(txtBuscar));
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					}
					break;

				case "Placa":
					if (txtBuscar.getText() == null || txtBuscar.getText().isEmpty()) {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(buscarOrcamentoCanceladoPlaca());
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					} else {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(buscarOrcamentoCanceladoPlaca(txtBuscar));
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					}
					break;

				case "Cliente":
					if (txtBuscar.getText() == null || txtBuscar.getText().isEmpty()) {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(buscarOrcamentoCanceladoCliente());
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					} else {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(buscarOrcamentoCanceladoCliente(txtBuscar));
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					}
					break;

				case "Chassis":
					if (txtBuscar.getText() == null || txtBuscar.getText().isEmpty()) {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(buscarOrcamentoCanceladoChassis());
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					} else {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(buscarOrcamentoCanceladoChassis(txtBuscar));
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					}
					break;

				case "Serviço":

					if (txtBuscar.getText() == null || txtBuscar.getText().isEmpty()) {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(buscarOrcamentoCanceladoServico());
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					} else {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(buscarOrcamentoCanceladoServico(txtBuscar));
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					}
					break;

				default:
					break;
				}
				break;

			case "Aberta":
				tblLista.getItems().clear();
				System.out.println("switch : Aberta");
				menuCancelarOrcamento.setDisable(true);
				menuAprovarOrcamento.setDisable(true);
				menuAprovarOs.setDisable(false);
				menuCancelarOs.setDisable(false);
				menuAdicionarServico.setDisable(false);
				menuExcluirServico.setDisable(false);
				menuVoltarOs.setDisable(true);
				menuAdicionarPeca.setDisable(false);
				menuRemoverPeca.setDisable(false);
				switch (cmbBusca) {
				case "Numero":
					if (txtBuscar.getText() == null || txtBuscar.getText().isEmpty()) {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(listaTodosOsAberta());
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					} else {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(listaTodosOsAbertaNumero(txtBuscar));
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					}
					break;

				case "Placa":
					if (txtBuscar.getText() == null || txtBuscar.getText().isEmpty()) {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(listaTodosOsAbertaPlaca());
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					} else {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(listaTodosOsAbertaPlaca(txtBuscar));
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					}
					break;

				case "Cliente":
					if (txtBuscar.getText() == null || txtBuscar.getText().isEmpty()) {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(listaTodosOsAbertaCliente());
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					} else {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(listaTodosOsAbertaCliente(txtBuscar));
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					}
					break;

				case "Chassis":
					if (txtBuscar.getText() == null || txtBuscar.getText().isEmpty()) {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(listaTodosOsAbertaChassis());
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					} else {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(listaTodosOsAbertaChassis(txtBuscar));
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					}
					break;

				case "Serviço":

					if (txtBuscar.getText() == null || txtBuscar.getText().isEmpty()) {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(listaTodosOsAbertaServico());
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					} else {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(listaTodosOsAbertaServico(txtBuscar));
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					}
					break;

				default:
					break;
				}
				break;

			case "Fechada":
				tblLista.getItems().clear();
				System.out.println("switch : Fechada");
				menuCancelarOrcamento.setDisable(true);
				menuAprovarOrcamento.setDisable(true);
				menuAprovarOs.setDisable(true);
				menuCancelarOs.setDisable(true);
				menuAdicionarServico.setDisable(true);
				menuExcluirServico.setDisable(true);
				menuAdicionarPeca.setDisable(true);
				menuRemoverPeca.setDisable(true);
				menuVoltarOs.setDisable(false);
				switch (cmbBusca) {
				case "Numero":
					if (txtBuscar.getText() == null || txtBuscar.getText().isEmpty()) {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(listaTodosOsFechada());
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					} else {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(listaTodosOsFechadaNumero(txtBuscar));
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					}
					break;

				case "Placa":
					if (txtBuscar.getText() == null || txtBuscar.getText().isEmpty()) {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(listaTodosOsFechadaPlaca());
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					} else {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(listaTodosOsFechadaPlaca(txtBuscar));
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					}
					break;

				case "Cliente":
					if (txtBuscar.getText() == null || txtBuscar.getText().isEmpty()) {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(listaTodosOsFechadaCliente());
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					} else {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(listaTodosOsFechadaCliente(txtBuscar));
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					}
					break;

				case "Chassis":
					if (txtBuscar.getText() == null || txtBuscar.getText().isEmpty()) {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(listaTodosOsFechadaChassis());
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					} else {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(listaTodosOsFechadaChassis(txtBuscar));
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					}
					break;

				case "Serviço":

					if (txtBuscar.getText() == null || txtBuscar.getText().isEmpty()) {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(listaTodosOsFechadaServico());
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					} else {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(listaTodosOsFechadaServico(txtBuscar));
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					}
					break;

				default:
					break;
				}
				break;

			case "Cancelada":
				tblLista.getItems().clear();
				System.out.println("switch : Cancelada");
				menuAprovarOs.setDisable(true);
				menuCancelarOs.setDisable(true);
				menuCancelarOrcamento.setDisable(true);
				menuAprovarOrcamento.setDisable(true);
				menuAdicionarServico.setDisable(true);
				menuExcluirServico.setDisable(true);
				menuAdicionarPeca.setDisable(true);
				menuRemoverPeca.setDisable(true);
				menuVoltarOs.setDisable(true);
				switch (cmbBusca) {
				case "Numero":
					if (txtBuscar.getText() == null || txtBuscar.getText().isEmpty()) {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(listaTodosOsCancelada());
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					} else {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(listaTodosOsCanceladaNumero(txtBuscar));
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					}
					break;

				case "Placa":
					if (txtBuscar.getText() == null || txtBuscar.getText().isEmpty()) {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(listaTodosOsCanceladaPlaca());
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					} else {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(listaTodosOsCanceladaPlaca(txtBuscar));
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					}
					break;

				case "Cliente":
					if (txtBuscar.getText() == null || txtBuscar.getText().isEmpty()) {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(listaTodosOsCanceladaCliente());
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					} else {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(listaTodosOsCanceladaCliente(txtBuscar));
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					}
					break;

				case "Chassis":
					if (txtBuscar.getText() == null || txtBuscar.getText().isEmpty()) {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(listaTodosOsCanceladaChassis());
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					} else {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(listaTodosOsCanceladaChassis(txtBuscar));
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					}
					break;

				case "Serviço":

					if (txtBuscar.getText() == null || txtBuscar.getText().isEmpty()) {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(listaTodosOsCanceladaServico());
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					} else {
						ObservableList<TableViewProperty> listaAberto = FXCollections
								.observableArrayList(listaTodosOsCanceladaServico(txtBuscar));
						tblLista.setItems(listaAberto);
						tblLista.getSelectionModel().selectFirst();

					}
					break;

				default:
					break;
				}
				break;
			default:
				break;
			}

			cmb_static = cmb;
		}
	}

	public List<TableViewProperty> listaTodosOrcamentoAberto() {
		ArrayList<TableViewProperty> lista = new ArrayList<>();
		orcamentoGenericoDAO.listarTodos().forEach(orcamentoGenerico -> {
			lista.add(new TableViewProperty(orcamentoGenerico));
		});
		return lista;

	}

	public List<TableViewProperty> buscarOrcamentoAbertoNumero() {
		ArrayList<TableViewProperty> lista = new ArrayList<>();
		orcamentoGenericoDAO.buscarOrcamentoAbertoNumero().forEach(orcamentoGenerico -> {
			lista.add(new TableViewProperty(orcamentoGenerico));
		});
		return lista;
	}

	public List<TableViewProperty> buscarOrcamentoAbertoNumero(TextField tf) {
		String texto = tf.getText();
		ArrayList<TableViewProperty> lista = new ArrayList<>();
		orcamentoGenericoDAO.buscarOrcamentoAbertoNumero(texto).forEach(orcamentoGenerico -> {
			lista.add(new TableViewProperty(orcamentoGenerico));
		});
		return lista;
	}

	public List<TableViewProperty> buscarOrcamentoAbertoPlaca() {
		ArrayList<TableViewProperty> lista = new ArrayList<>();
		orcamentoGenericoDAO.buscarOrcamentoAbertoPlaca().forEach(orcamentoGenerico -> {
			lista.add(new TableViewProperty(orcamentoGenerico));
		});
		return lista;
	}

	public List<TableViewProperty> buscarOrcamentoAbertoPlaca(TextField tf) {
		String texto = tf.getText();
		ArrayList<TableViewProperty> lista = new ArrayList<>();
		orcamentoGenericoDAO.buscarOrcamentoAbertoPlaca(texto).forEach(orcamentoGenerico -> {
			lista.add(new TableViewProperty(orcamentoGenerico));
		});
		return lista;
	}

	public List<TableViewProperty> buscarOrcamentoAbertoCliente() {
		ArrayList<TableViewProperty> lista = new ArrayList<>();
		orcamentoGenericoDAO.buscarOrcamentoAbertoCliente().forEach(orcamentoGenerico -> {
			lista.add(new TableViewProperty(orcamentoGenerico));
		});
		return lista;
	}

	public List<TableViewProperty> buscarOrcamentoAbertoCliente(TextField tf) {
		String texto = tf.getText();
		ArrayList<TableViewProperty> lista = new ArrayList<>();
		orcamentoGenericoDAO.buscarOrcamentoAbertoCliente(texto).forEach(orcamentoGenerico -> {
			lista.add(new TableViewProperty(orcamentoGenerico));
		});
		return lista;
	}

	public List<TableViewProperty> buscarOrcamentoAbertoChassis() {
		ArrayList<TableViewProperty> lista = new ArrayList<>();
		orcamentoGenericoDAO.buscarOrcamentoAbertoChassis().forEach(orcamentoGenerico -> {
			lista.add(new TableViewProperty(orcamentoGenerico));
		});
		return lista;
	}

	public List<TableViewProperty> buscarOrcamentoAbertoChassis(TextField tf) {
		String texto = tf.getText();
		ArrayList<TableViewProperty> lista = new ArrayList<>();
		orcamentoGenericoDAO.buscarOrcamentoAbertoChassis(texto).forEach(orcamentoGenerico -> {
			lista.add(new TableViewProperty(orcamentoGenerico));
		});
		return lista;
	}

	public List<TableViewProperty> buscarOrcamentoAbertoResponsavel() {
		ArrayList<TableViewProperty> lista = new ArrayList<>();
		orcamentoGenericoDAO.buscarOrcamentoAbertoResponsavel().forEach(orcamentoGenerico -> {
			lista.add(new TableViewProperty(orcamentoGenerico));
		});
		return lista;
	}

	public List<TableViewProperty> buscarOrcamentoAbertoResponsavel(TextField tf) {
		String texto = tf.getText();
		ArrayList<TableViewProperty> lista = new ArrayList<>();
		orcamentoGenericoDAO.buscarOrcamentoAbertoResponsavel(texto).forEach(orcamentoGenerico -> {
			lista.add(new TableViewProperty(orcamentoGenerico));
		});
		return lista;
	}

	public List<TableViewProperty> buscarOrcamentoAbertoServico() {
		ArrayList<TableViewProperty> lista = new ArrayList<>();
		orcamentoGenericoDAO.buscarOrcamentoAbertoPlaca().forEach(orcamentoGenerico -> {
			lista.add(new TableViewProperty(orcamentoGenerico));
		});
		return lista;
	}

	public List<TableViewProperty> buscarOrcamentoAbertoServico(TextField tf) {
		String texto = tf.getText();
		ArrayList<TableViewProperty> lista = new ArrayList<>();
		orcamentoGenericoDAO.buscarOrcamentoAbertoServico(texto).forEach(orcamentoGenerico -> {
			lista.add(new TableViewProperty(orcamentoGenerico));
		});
		return lista;
	}

	public List<TableViewProperty> listaTodosOrcamentoAprovado() {
		ArrayList<TableViewProperty> lista = new ArrayList<>();
		orcamentoGenericoDAO.listarTodosAprovado().forEach(orcamentoGenerico -> {
			lista.add(new TableViewProperty(orcamentoGenerico));
		});
		return lista;
	}

	public List<TableViewProperty> buscarOrcamentoAprovadoNumero() {
		ArrayList<TableViewProperty> lista = new ArrayList<>();
		orcamentoGenericoDAO.buscarOrcamentoAprovadoNumero().forEach(orcamentoGenerico -> {
			lista.add(new TableViewProperty(orcamentoGenerico));
		});
		return lista;
	}

	public List<TableViewProperty> buscarOrcamentoAprovadoNumero(TextField tf) {
		String texto = tf.getText();
		ArrayList<TableViewProperty> lista = new ArrayList<>();
		orcamentoGenericoDAO.buscarOrcamentoAprovadoNumero(texto).forEach(orcamentoGenerico -> {
			lista.add(new TableViewProperty(orcamentoGenerico));
		});
		return lista;
	}

	public List<TableViewProperty> buscarOrcamentoAprovadoPlaca() {
		ArrayList<TableViewProperty> lista = new ArrayList<>();
		orcamentoGenericoDAO.buscarOrcamentoAprovadoPlaca().forEach(orcamentoGenerico -> {
			lista.add(new TableViewProperty(orcamentoGenerico));
		});
		return lista;
	}

	public List<TableViewProperty> buscarOrcamentoAprovadoPlaca(TextField tf) {
		String texto = tf.getText();
		ArrayList<TableViewProperty> lista = new ArrayList<>();
		orcamentoGenericoDAO.buscarOrcamentoAprovadoPlaca(texto).forEach(orcamentoGenerico -> {
			lista.add(new TableViewProperty(orcamentoGenerico));
		});
		return lista;
	}

	public List<TableViewProperty> buscarOrcamentoAprovadoCliente() {
		ArrayList<TableViewProperty> lista = new ArrayList<>();
		orcamentoGenericoDAO.buscarOrcamentoAprovadoCliente().forEach(orcamentoGenerico -> {
			lista.add(new TableViewProperty(orcamentoGenerico));
		});
		return lista;
	}

	public List<TableViewProperty> buscarOrcamentoAprovadoCliente(TextField tf) {
		String texto = tf.getText();
		ArrayList<TableViewProperty> lista = new ArrayList<>();
		orcamentoGenericoDAO.buscarOrcamentoAprovadoCliente(texto).forEach(orcamentoGenerico -> {
			lista.add(new TableViewProperty(orcamentoGenerico));
		});
		return lista;
	}

	public List<TableViewProperty> buscarOrcamentoAprovadoChassis() {
		ArrayList<TableViewProperty> lista = new ArrayList<>();
		orcamentoGenericoDAO.buscarOrcamentoAprovadoChassis().forEach(orcamentoGenerico -> {
			lista.add(new TableViewProperty(orcamentoGenerico));
		});
		return lista;
	}

	public List<TableViewProperty> buscarOrcamentoAprovadoChassis(TextField tf) {
		String texto = tf.getText();
		ArrayList<TableViewProperty> lista = new ArrayList<>();
		orcamentoGenericoDAO.buscarOrcamentoAprovadoChassis(texto).forEach(orcamentoGenerico -> {
			lista.add(new TableViewProperty(orcamentoGenerico));
		});
		return lista;
	}

	public List<TableViewProperty> buscarOrcamentoAprovadoResponsavel() {
		ArrayList<TableViewProperty> lista = new ArrayList<>();
		orcamentoGenericoDAO.buscarOrcamentoAprovadoResponsavel().forEach(orcamentoGenerico -> {
			lista.add(new TableViewProperty(orcamentoGenerico));
		});
		return lista;
	}

	public List<TableViewProperty> buscarOrcamentoAprovadoResponsavel(TextField tf) {
		String texto = tf.getText();
		ArrayList<TableViewProperty> lista = new ArrayList<>();
		orcamentoGenericoDAO.buscarOrcamentoAprovadoresponsavel(texto).forEach(orcamentoGenerico -> {
			lista.add(new TableViewProperty(orcamentoGenerico));
		});
		return lista;
	}

	public List<TableViewProperty> buscarOrcamentoAprovadoServico() {
		ArrayList<TableViewProperty> lista = new ArrayList<>();
		orcamentoGenericoDAO.buscarOrcamentoAprovadoResponsavel().forEach(orcamentoGenerico -> {
			lista.add(new TableViewProperty(orcamentoGenerico));
		});
		return lista;
	}

	public List<TableViewProperty> buscarOrcamentoAprovadoServico(TextField tf) {
		String texto = tf.getText();
		ArrayList<TableViewProperty> lista = new ArrayList<>();
		orcamentoGenericoDAO.buscarOrcamentoAprovadoServico(texto).forEach(orcamentoGenerico -> {
			lista.add(new TableViewProperty(orcamentoGenerico));
		});
		return lista;
	}

	public List<TableViewProperty> listaTodosOrcamentoCancelado() {
		ArrayList<TableViewProperty> lista = new ArrayList<>();
		orcamentoGenericoDAO.listarTodosCancelado().forEach(orcamentoGenerico -> {
			lista.add(new TableViewProperty(orcamentoGenerico));
		});
		return lista;
	}

	public List<TableViewProperty> buscarOrcamentoCanceladoNumero() {
		ArrayList<TableViewProperty> lista = new ArrayList<>();
		orcamentoGenericoDAO.buscarOrcamentoCanceladoNumero().forEach(orcamentoGenerico -> {
			lista.add(new TableViewProperty(orcamentoGenerico));
		});
		return lista;
	}

	public List<TableViewProperty> buscarOrcamentoCanceladoNumero(TextField tf) {
		String texto = tf.getText();
		ArrayList<TableViewProperty> lista = new ArrayList<>();
		orcamentoGenericoDAO.buscarOrcamentoCanceladoNumero(texto).forEach(orcamentoGenerico -> {
			lista.add(new TableViewProperty(orcamentoGenerico));
		});
		return lista;
	}

	public List<TableViewProperty> buscarOrcamentoCanceladoPlaca() {
		ArrayList<TableViewProperty> lista = new ArrayList<>();
		orcamentoGenericoDAO.buscarOrcamentoCanceladoPlaca().forEach(orcamentoGenerico -> {
			lista.add(new TableViewProperty(orcamentoGenerico));
		});
		return lista;
	}

	public List<TableViewProperty> buscarOrcamentoCanceladoPlaca(TextField tf) {
		String texto = tf.getText();
		ArrayList<TableViewProperty> lista = new ArrayList<>();
		orcamentoGenericoDAO.buscarOrcamentoCanceladoPlaca(texto).forEach(orcamentoGenerico -> {
			lista.add(new TableViewProperty(orcamentoGenerico));
		});
		return lista;
	}

	public List<TableViewProperty> buscarOrcamentoCanceladoCliente() {
		ArrayList<TableViewProperty> lista = new ArrayList<>();
		orcamentoGenericoDAO.buscarOrcamentoCanceladoCliente().forEach(orcamentoGenerico -> {
			lista.add(new TableViewProperty(orcamentoGenerico));
		});
		return lista;
	}

	public List<TableViewProperty> buscarOrcamentoCanceladoCliente(TextField tf) {
		String texto = tf.getText();
		ArrayList<TableViewProperty> lista = new ArrayList<>();
		orcamentoGenericoDAO.buscarOrcamentoCanceladoCliente(texto).forEach(orcamentoGenerico -> {
			lista.add(new TableViewProperty(orcamentoGenerico));
		});
		return lista;
	}

	public List<TableViewProperty> buscarOrcamentoCanceladoChassis() {
		ArrayList<TableViewProperty> lista = new ArrayList<>();
		orcamentoGenericoDAO.buscarOrcamentoCanceladoChassis().forEach(orcamentoGenerico -> {
			lista.add(new TableViewProperty(orcamentoGenerico));
		});
		return lista;
	}

	public List<TableViewProperty> buscarOrcamentoCanceladoChassis(TextField tf) {
		String texto = tf.getText();
		ArrayList<TableViewProperty> lista = new ArrayList<>();
		orcamentoGenericoDAO.buscarOrcamentoCanceladoChassis(texto).forEach(orcamentoGenerico -> {
			lista.add(new TableViewProperty(orcamentoGenerico));
		});
		return lista;
	}

	public List<TableViewProperty> buscarOrcamentoCanceladoResponsavel() {
		ArrayList<TableViewProperty> lista = new ArrayList<>();
		orcamentoGenericoDAO.buscarOrcamentoCanceladoResponsavel().forEach(orcamentoGenerico -> {
			lista.add(new TableViewProperty(orcamentoGenerico));
		});
		return lista;
	}

	public List<TableViewProperty> buscarOrcamentoCanceladoResponsavel(TextField tf) {
		String texto = tf.getText();
		ArrayList<TableViewProperty> lista = new ArrayList<>();
		orcamentoGenericoDAO.buscarOrcamentoCanceladoResponsavel(texto).forEach(orcamentoGenerico -> {
			lista.add(new TableViewProperty(orcamentoGenerico));
		});
		return lista;
	}

	public List<TableViewProperty> buscarOrcamentoCanceladoServico() {
		ArrayList<TableViewProperty> lista = new ArrayList<>();
		orcamentoGenericoDAO.buscarOrcamentoCanceladoServico().forEach(orcamentoGenerico -> {
			lista.add(new TableViewProperty(orcamentoGenerico));
		});
		return lista;
	}

	public List<TableViewProperty> buscarOrcamentoCanceladoServico(TextField tf) {
		String texto = tf.getText();
		ArrayList<TableViewProperty> lista = new ArrayList<>();
		orcamentoGenericoDAO.buscarOrcamentoCanceladoServico(texto).forEach(orcamentoGenerico -> {
			lista.add(new TableViewProperty(orcamentoGenerico));
		});
		return lista;
	}

	public List<TableViewProperty> listaTodosOsAberta() {
		ArrayList<TableViewProperty> listas = new ArrayList<>();
		ordemServicoGenericaDAO.listarTodos().forEach(ordemServicoGenerica -> {
			listas.add(new TableViewProperty(ordemServicoGenerica));
		});
		return listas;
	}

	public List<TableViewProperty> listaTodosOsAbertaNumero() {
		ArrayList<TableViewProperty> listas = new ArrayList<>();
		ordemServicoGenericaDAO.buscarOsAbertaNumero().forEach(ordemServicoGenerica -> {
			listas.add(new TableViewProperty(ordemServicoGenerica));
		});
		return listas;
	}

	public List<TableViewProperty> listaTodosOsAbertaNumero(TextField tf) {
		String texto = tf.getText();
		ArrayList<TableViewProperty> listas = new ArrayList<>();
		ordemServicoGenericaDAO.buscarOsAbertaNumero(texto).forEach(ordemServicoGenerica -> {
			listas.add(new TableViewProperty(ordemServicoGenerica));
		});
		return listas;
	}

	public List<TableViewProperty> listaTodosOsAbertaPlaca() {
		ArrayList<TableViewProperty> listas = new ArrayList<>();
		ordemServicoGenericaDAO.buscarOsAbertaPlaca().forEach(ordemServicoGenerica -> {
			listas.add(new TableViewProperty(ordemServicoGenerica));
		});
		return listas;
	}

	public List<TableViewProperty> listaTodosOsAbertaPlaca(TextField tf) {
		String texto = tf.getText();
		ArrayList<TableViewProperty> listas = new ArrayList<>();
		ordemServicoGenericaDAO.buscarOsAbertaPlaca(texto).forEach(ordemServicoGenerica -> {
			listas.add(new TableViewProperty(ordemServicoGenerica));
		});
		return listas;
	}

	public List<TableViewProperty> listaTodosOsAbertaCliente() {
		ArrayList<TableViewProperty> listas = new ArrayList<>();
		ordemServicoGenericaDAO.buscarOsAbertaCliente().forEach(ordemServicoGenerica -> {
			listas.add(new TableViewProperty(ordemServicoGenerica));
		});
		return listas;
	}

	public List<TableViewProperty> listaTodosOsAbertaCliente(TextField tf) {
		String texto = tf.getText();
		ArrayList<TableViewProperty> listas = new ArrayList<>();
		ordemServicoGenericaDAO.buscarOsAbertaCliente(texto).forEach(ordemServicoGenerica -> {
			listas.add(new TableViewProperty(ordemServicoGenerica));
		});
		return listas;
	}

	public List<TableViewProperty> listaTodosOsAbertaChassis() {
		ArrayList<TableViewProperty> listas = new ArrayList<>();
		ordemServicoGenericaDAO.buscarOsAbertaChassis().forEach(ordemServicoGenerica -> {
			listas.add(new TableViewProperty(ordemServicoGenerica));
		});
		return listas;
	}

	public List<TableViewProperty> listaTodosOsAbertaChassis(TextField tf) {
		String texto = tf.getText();
		ArrayList<TableViewProperty> listas = new ArrayList<>();
		ordemServicoGenericaDAO.buscarOsAbertaChassis(texto).forEach(ordemServicoGenerica -> {
			listas.add(new TableViewProperty(ordemServicoGenerica));
		});
		return listas;
	}

	public List<TableViewProperty> listaTodosOsAbertaResponsavel() {
		ArrayList<TableViewProperty> listas = new ArrayList<>();
		ordemServicoGenericaDAO.buscarOsAbertaResponsavel().forEach(ordemServicoGenerica -> {
			listas.add(new TableViewProperty(ordemServicoGenerica));
		});
		return listas;
	}

	public List<TableViewProperty> listaTodosOsAbertaResponsavel(TextField tf) {
		String texto = tf.getText();
		ArrayList<TableViewProperty> listas = new ArrayList<>();
		ordemServicoGenericaDAO.buscarOsAbertaResponsavel(texto).forEach(ordemServicoGenerica -> {
			listas.add(new TableViewProperty(ordemServicoGenerica));
		});
		return listas;
	}

	public List<TableViewProperty> listaTodosOsAbertaServico() {
		ArrayList<TableViewProperty> listas = new ArrayList<>();
		ordemServicoGenericaDAO.buscarOsAbertaServico().forEach(ordemServicoGenerica -> {
			listas.add(new TableViewProperty(ordemServicoGenerica));
		});
		return listas;
	}

	public List<TableViewProperty> listaTodosOsAbertaServico(TextField tf) {
		String texto = tf.getText();
		ArrayList<TableViewProperty> listas = new ArrayList<>();
		ordemServicoGenericaDAO.buscarOsAbertaServico(texto).forEach(ordemServicoGenerica -> {
			listas.add(new TableViewProperty(ordemServicoGenerica));
		});
		return listas;
	}

	public List<TableViewProperty> listaTodosOsFechada() {
		ArrayList<TableViewProperty> lista = new ArrayList<>();
		ordemServicoGenericaDAO.listarTodosFechada().forEach(ordemServicoGenerica -> {
			lista.add(new TableViewProperty(ordemServicoGenerica));
		});
		return lista;
	}

	public List<TableViewProperty> listaTodosOsFechadaNumero(TextField tf) {
		String texto = tf.getText();
		ArrayList<TableViewProperty> listas = new ArrayList<>();
		ordemServicoGenericaDAO.buscarOsFechadaNumero(texto).forEach(ordemServicoGenerica -> {
			listas.add(new TableViewProperty(ordemServicoGenerica));
		});
		return listas;
	}

	public List<TableViewProperty> listaTodosOsFechadaPlaca() {
		ArrayList<TableViewProperty> listas = new ArrayList<>();
		ordemServicoGenericaDAO.buscarOsFechadaPlaca().forEach(ordemServicoGenerica -> {
			listas.add(new TableViewProperty(ordemServicoGenerica));
		});
		return listas;
	}

	public List<TableViewProperty> listaTodosOsFechadaPlaca(TextField tf) {
		String texto = tf.getText();
		ArrayList<TableViewProperty> listas = new ArrayList<>();
		ordemServicoGenericaDAO.buscarOsFechadaPlaca(texto).forEach(ordemServicoGenerica -> {
			listas.add(new TableViewProperty(ordemServicoGenerica));
		});
		return listas;
	}

	public List<TableViewProperty> listaTodosOsFechadaCliente() {
		ArrayList<TableViewProperty> listas = new ArrayList<>();
		ordemServicoGenericaDAO.buscarOsFechadaCliente().forEach(ordemServicoGenerica -> {
			listas.add(new TableViewProperty(ordemServicoGenerica));
		});
		return listas;
	}

	public List<TableViewProperty> listaTodosOsFechadaCliente(TextField tf) {
		String texto = tf.getText();
		ArrayList<TableViewProperty> listas = new ArrayList<>();
		ordemServicoGenericaDAO.buscarOsFechadaCliente(texto).forEach(ordemServicoGenerica -> {
			listas.add(new TableViewProperty(ordemServicoGenerica));
		});
		return listas;
	}

	public List<TableViewProperty> listaTodosOsFechadaChassis() {
		ArrayList<TableViewProperty> listas = new ArrayList<>();
		ordemServicoGenericaDAO.buscarOsFechadaChassis().forEach(ordemServicoGenerica -> {
			listas.add(new TableViewProperty(ordemServicoGenerica));
		});
		return listas;
	}

	public List<TableViewProperty> listaTodosOsFechadaChassis(TextField tf) {
		String texto = tf.getText();
		ArrayList<TableViewProperty> listas = new ArrayList<>();
		ordemServicoGenericaDAO.buscarOsFechadaChassis(texto).forEach(ordemServicoGenerica -> {
			listas.add(new TableViewProperty(ordemServicoGenerica));
		});
		return listas;
	}

	public List<TableViewProperty> listaTodosOsFechadaResponsavel() {
		ArrayList<TableViewProperty> listas = new ArrayList<>();
		ordemServicoGenericaDAO.buscarOsFechadaResponsavel().forEach(ordemServicoGenerica -> {
			listas.add(new TableViewProperty(ordemServicoGenerica));
		});
		return listas;
	}

	public List<TableViewProperty> listaTodosOsFechadaResponsavel(TextField tf) {
		String texto = tf.getText();
		ArrayList<TableViewProperty> listas = new ArrayList<>();
		ordemServicoGenericaDAO.buscarOsFechadaResponsavel(texto).forEach(ordemServicoGenerica -> {
			listas.add(new TableViewProperty(ordemServicoGenerica));
		});
		return listas;
	}

	public List<TableViewProperty> listaTodosOsFechadaServico() {
		ArrayList<TableViewProperty> listas = new ArrayList<>();
		ordemServicoGenericaDAO.buscarOsFechadaServico().forEach(ordemServicoGenerica -> {
			listas.add(new TableViewProperty(ordemServicoGenerica));
		});
		return listas;
	}

	public List<TableViewProperty> listaTodosOsFechadaServico(TextField tf) {
		String texto = tf.getText();
		ArrayList<TableViewProperty> listas = new ArrayList<>();
		ordemServicoGenericaDAO.buscarOsFechadaServico(texto).forEach(ordemServicoGenerica -> {
			listas.add(new TableViewProperty(ordemServicoGenerica));
		});
		return listas;
	}

	public List<TableViewProperty> listaTodosOsCancelada() {
		ArrayList<TableViewProperty> lista = new ArrayList<>();
		ordemServicoGenericaDAO.listarTodosCancelada().forEach(ordemServicoGenerica -> {
			lista.add(new TableViewProperty(ordemServicoGenerica));
		});
		return lista;
	}

	public List<TableViewProperty> listaTodosOsCanceladaNumero(TextField tf) {
		String texto = tf.getText();
		ArrayList<TableViewProperty> listas = new ArrayList<>();
		ordemServicoGenericaDAO.buscarOsCanceladaNumero(texto).forEach(ordemServicoGenerica -> {
			listas.add(new TableViewProperty(ordemServicoGenerica));
		});
		return listas;
	}

	public List<TableViewProperty> listaTodosOsCanceladaPlaca() {
		ArrayList<TableViewProperty> listas = new ArrayList<>();
		ordemServicoGenericaDAO.buscarOsCanceladaPlaca().forEach(ordemServicoGenerica -> {
			listas.add(new TableViewProperty(ordemServicoGenerica));
		});
		return listas;
	}

	public List<TableViewProperty> listaTodosOsCanceladaPlaca(TextField tf) {
		String texto = tf.getText();
		ArrayList<TableViewProperty> listas = new ArrayList<>();
		ordemServicoGenericaDAO.buscarOsCanceladaPlaca(texto).forEach(ordemServicoGenerica -> {
			listas.add(new TableViewProperty(ordemServicoGenerica));
		});
		return listas;
	}

	public List<TableViewProperty> listaTodosOsCanceladaCliente() {
		ArrayList<TableViewProperty> listas = new ArrayList<>();
		ordemServicoGenericaDAO.buscarOsCanceladaCliente().forEach(ordemServicoGenerica -> {
			listas.add(new TableViewProperty(ordemServicoGenerica));
		});
		return listas;
	}

	public List<TableViewProperty> listaTodosOsCanceladaCliente(TextField tf) {
		String texto = tf.getText();
		ArrayList<TableViewProperty> listas = new ArrayList<>();
		ordemServicoGenericaDAO.buscarOsCanceladaCliente(texto).forEach(ordemServicoGenerica -> {
			listas.add(new TableViewProperty(ordemServicoGenerica));
		});
		return listas;
	}

	public List<TableViewProperty> listaTodosOsCanceladaChassis() {
		ArrayList<TableViewProperty> listas = new ArrayList<>();
		ordemServicoGenericaDAO.buscarOsCanceladaChassis().forEach(ordemServicoGenerica -> {
			listas.add(new TableViewProperty(ordemServicoGenerica));
		});
		return listas;
	}

	public List<TableViewProperty> listaTodosOsCanceladaChassis(TextField tf) {
		String texto = tf.getText();
		ArrayList<TableViewProperty> listas = new ArrayList<>();
		ordemServicoGenericaDAO.buscarOsCanceladaChassis(texto).forEach(ordemServicoGenerica -> {
			listas.add(new TableViewProperty(ordemServicoGenerica));
		});
		return listas;
	}

	public List<TableViewProperty> listaTodosOsCanceladaResponsavel() {
		ArrayList<TableViewProperty> listas = new ArrayList<>();
		ordemServicoGenericaDAO.buscarOsCanceladaResponsavel().forEach(ordemServicoGenerica -> {
			listas.add(new TableViewProperty(ordemServicoGenerica));
		});
		return listas;
	}

	public List<TableViewProperty> listaTodosOsCanceladaResponsavel(TextField tf) {
		String texto = tf.getText();
		ArrayList<TableViewProperty> listas = new ArrayList<>();
		ordemServicoGenericaDAO.buscarOsCanceladaResponsavel(texto).forEach(ordemServicoGenerica -> {
			listas.add(new TableViewProperty(ordemServicoGenerica));
		});
		return listas;
	}

	public List<TableViewProperty> listaTodosOsCanceladaServico() {
		ArrayList<TableViewProperty> listas = new ArrayList<>();
		ordemServicoGenericaDAO.buscarOsCanceladaServico().forEach(ordemServicoGenerica -> {
			listas.add(new TableViewProperty(ordemServicoGenerica));
		});
		return listas;
	}

	public List<TableViewProperty> listaTodosOsCanceladaServico(TextField tf) {
		String texto = tf.getText();
		ArrayList<TableViewProperty> listas = new ArrayList<>();
		ordemServicoGenericaDAO.buscarOsCanceladaServico(texto).forEach(ordemServicoGenerica -> {
			listas.add(new TableViewProperty(ordemServicoGenerica));
		});
		return listas;
	}

	public void selecionarPessoa(TableViewProperty pessoa) {
		if (pessoa != null) {
			idOrcamento = Integer.valueOf(pessoa.getId());
			System.out.println("id orçamento :" + idOrcamento);
		}
	}

	public Pessoa buscarIdPessoaOrcamento() {
		ConexaoLocal conexao = Principal.getConexaoLocal();
		String sql = "SELECT * FROM orcamento where id = ? ";
		Pessoa pessoa = null;
		try {
			PreparedStatement cmd = conexao.getConexao().prepareStatement(sql);
			cmd.setInt(1, idOrcamento);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			if (rs.next()) {
				pessoa_buscar_id = rs.getInt("pessoa_id");
				System.out.println("pessoa_buscar_id : " + pessoa_buscar_id);
				pessoa = new Pessoa(pessoa_buscar_id, null, null, null, null, null, null, null, null, null);
			}
			cmd.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return pessoa;

	}

	public Pessoa buscarIdPessoaOs() {
		ConexaoLocal conexao = Principal.getConexaoLocal();
		String sql = "SELECT * FROM ordem_servico where id = ? ";
		Pessoa pessoa = null;
		try {
			PreparedStatement cmd = conexao.getConexao().prepareStatement(sql);
			cmd.setInt(1, idOrcamento);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			if (rs.next()) {
				pessoa_buscar_id = rs.getInt("pessoa_id");
				System.out.println("pessoa_buscar_id : " + pessoa_buscar_id);

				pessoa = new Pessoa();
			}
			cmd.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return pessoa;

	}

	public Veiculo buscarIdVeiculoOrcamento() {
		ConexaoLocal conexao = Principal.getConexaoLocal();
		String sql = "SELECT * FROM orcamento where id = ? ";
		Veiculo veiculo = null;
		try {
			PreparedStatement cmd = conexao.getConexao().prepareStatement(sql);
			cmd.setInt(1, idOrcamento);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			if (rs.next()) {
				veiculo_buscar_id = rs.getInt("veiculo_id");
				System.out.println("veiculo_buscar_id :" + veiculo_buscar_id);

				veiculo = new Veiculo();
			}
			cmd.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return veiculo;
	}

	public Veiculo buscarIdVeiculoOs() {
		ConexaoLocal conexao = Principal.getConexaoLocal();
		String sql = "SELECT * FROM ordem_servico where id = ? ";
		Veiculo veiculo = null;
		try {
			PreparedStatement cmd = conexao.getConexao().prepareStatement(sql);
			cmd.setInt(1, idOrcamento);
			ResultSet rs = cmd.executeQuery();
			// enquanto houver um próximo registro, leia-os
			if (rs.next()) {
				veiculo_buscar_id = rs.getInt("veiculo_id");
				System.out.println("veiculo_buscar_id :" + veiculo_buscar_id);

				veiculo = new Veiculo();
			}
			cmd.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return veiculo;
	}

	public void acaoPreencherLabelsPessoa() {
		this.pessoaPropertyDAO = new PessoaPropertyDAO(conexaoLocal);
		System.out.println("verificando id pessoa label : " + pessoa_buscar_id);
		for (PessoaProperty pessoa : pessoaPropertyDAO.buscarIdServico(pessoa_buscar_id)) {
			lblNome.setText(pessoa.getNome());
			lblCpfCnpj.setText(pessoa.getCpfcnpj());
			lblDataNascimento.setText(pessoa.getDataNascimento());
			lblBairro.setText(pessoa.getEndereco().getBairro());
			lblCep.setText(pessoa.getEndereco().getCep());
			lblCidade.setText(pessoa.getEndereco().getCidade());
			lblEmail.setText(pessoa.getEmail().getEmail());
			lblEmailNfs.setText(pessoa.getEmail().getEmailNFS());
			lblRua.setText(pessoa.getEndereco().getRua());
			lblEstado.setText(pessoa.getEndereco().getUf());
			lblNumero.setText(pessoa.getEndereco().getNumero());
			lblSexo.setText(pessoa.getSexo());
			lblTelCelular.setText(pessoa.getTelefone().getTelCelular());
			lblTelComercial.setText(pessoa.getTelefone().getTelComercial());
			lblTelResidencial.setText(pessoa.getTelefone().getTelResidencial());
			lblTelWhatsapp.setText(pessoa.getTelefone().getTelWhatsapp());
			lblRg.setText(pessoa.getRg());
		}

	}

	public void buscarVeiculo() {
		this.veiculoDAO = new VeiculoDAO(conexaoLocal);
		String cmb = cmbOrcamentoOS.getValue().toString();
		switch (cmb) {
		case "Orcamento":
			System.out.println("Selecioneou orcamento para buscar veiculo : " + cmb);
			for (Veiculo veiculo : veiculoDAO.buscarIdServico(veiculo_buscar_id)) {
				lblAno.setText(veiculo.getAno());
				lblChassis.setText(veiculo.getChassis());
				lblCombustivel.setText(veiculo.getCombustivel());
				lblCor.setText(veiculo.getCor());
				lblMarca.setText(veiculo.getMarca());
				lblModelo.setText(veiculo.getModelo());
				lblPlaca.setText(veiculo.getPlaca());
			}

			System.out.println("buscar veiculo id : " + orcamento_id_static);
			lblKm.setText(veiculoDAO.getKmOrcamento(tblListaId()));

			break;

		case "Ordem Servico":
			for (Veiculo veiculo : veiculoDAO.buscarIdServico(veiculo_buscar_id)) {
				lblAno.setText(veiculo.getAno());
				lblChassis.setText(veiculo.getChassis());
				lblCombustivel.setText(veiculo.getCombustivel());
				lblCor.setText(veiculo.getCor());
				lblMarca.setText(veiculo.getMarca());
				lblModelo.setText(veiculo.getModelo());
				lblPlaca.setText(veiculo.getPlaca());
			}

			System.out.println("buscar veiculo id : " + orcamento_id_static);
			lblKm.setText(veiculoDAO.getKmOs(tblListaId()));

			break;

		default:
			break;
		}

		for (Veiculo veiculo : veiculoDAO.buscarIdServico(veiculo_buscar_id)) {
			lblAno.setText(veiculo.getAno());
			lblChassis.setText(veiculo.getChassis());
			lblCombustivel.setText(veiculo.getCombustivel());
			lblCor.setText(veiculo.getCor());
			lblMarca.setText(veiculo.getMarca());
			lblModelo.setText(veiculo.getModelo());
			lblPlaca.setText(veiculo.getPlaca());
		}

	}

	public Integer tblListaId() {
		orcamento_id_static = idOrcamento;
		System.out.println("orcamento id static : " + orcamento_id_static);
		return orcamento_id_static;
	}

	public Integer tbServicoId() {
		return servico_id;

	}

	public void listarServico() {
		String cm = cmbOrcamentoOS.getValue().toString();
		if (cm.equals("Orcamento")) {
			this.servicoOrcamentoDAO = new ServicoOrcamentoDAO(conexaoLocal);
			clnDescricaoTelaServico.setCellValueFactory(new PropertyValueFactory<>("descricao"));
			clnFuncionarioTelaServico.setCellValueFactory(new PropertyValueFactory<>("funcionario"));
			clnValorTelaServico.setCellValueFactory(new PropertyValueFactory<>("valor"));
			ObservableList<Servico> servico = FXCollections
					.observableArrayList(servicoOrcamentoDAO.buscarIdServico(tblListaId()));
			tblServico.setItems(servico);
			lblValorTotalServico.setText(String.valueOf(servicoOrcamentoDAO.getTotalPedido(idOrcamento)));

		} else {
			this.servicoOsDAO = new ServicoOsDAO(conexaoLocal);
			clnDescricaoTelaServico.setCellValueFactory(new PropertyValueFactory<>("descricao"));
			clnFuncionarioTelaServico.setCellValueFactory(new PropertyValueFactory<>("funcionario"));
			clnValorTelaServico.setCellValueFactory(new PropertyValueFactory<>("valor"));
			ObservableList<Servico> servico = FXCollections
					.observableArrayList(servicoOsDAO.buscarIdServico(tblListaId()));
			tblServico.setItems(servico);
			lblValorTotalServico.setText(String.valueOf(servicoOsDAO.getTotalPedido(idOrcamento)));

		}
	}

	public void listarPecas() {
		String cm = cmbOrcamentoOS.getValue().toString();
		if (cm.equals("Orcamento")) {
			this.pecasOrcamentoDAO = new PecasOrcamentoDAO(conexaoLocal);
			clnCodigoTelaPecas.setCellValueFactory(new PropertyValueFactory<>("id"));
			clnProdutoTelaPecas.setCellValueFactory(new PropertyValueFactory<>("produto"));
			clnQtdeTelaPecas.setCellValueFactory(new PropertyValueFactory<>("quantidade"));
			clnValorUniTelaPecas.setCellValueFactory(new PropertyValueFactory<>("valorUnitario"));
			clnValorTotalTelaPecas.setCellValueFactory(new PropertyValueFactory<>("valorTotal"));
			ObservableList<Pecas> pecas = FXCollections
					.observableArrayList(pecasOrcamentoDAO.buscarIdPecas(tblListaId()));
			tblPecas.setItems(pecas);
			lblValorTotalPecas.setText(String.valueOf(pecasOrcamentoDAO.getTotalPedido(idOrcamento)));

		} else {
			this.pecasOsDAO = new PecasOsDAO(conexaoLocal);
			clnCodigoTelaPecas.setCellValueFactory(new PropertyValueFactory<>("id"));
			clnProdutoTelaPecas.setCellValueFactory(new PropertyValueFactory<>("produto"));
			clnQtdeTelaPecas.setCellValueFactory(new PropertyValueFactory<>("quantidade"));
			clnValorUniTelaPecas.setCellValueFactory(new PropertyValueFactory<>("valorUnitario"));
			clnValorTotalTelaPecas.setCellValueFactory(new PropertyValueFactory<>("valorTotal"));
			ObservableList<Pecas> pecas = FXCollections.observableArrayList(pecasOsDAO.buscarIdPecas(tblListaId()));
			tblPecas.setItems(pecas);
			lblValorTotalPecas.setText(String.valueOf(pecasOsDAO.getTotalPedido(idOrcamento)));

		}
	}

	public void excluirServico() {

		Servico ser = new Servico();
		ser.setId(servico_id);
		boolean sucesso = true;
		if (sucesso) {
			Alert alerta = new Alert(AlertType.CONFIRMATION);
			alerta.setTitle("Confirmacao de EXCLUSAO ");
			alerta.setHeaderText("Voce quer mesmo excluir o SERVICO selecionado ? ");
			alerta.setContentText("O Servico sera excluido!" + "\nVoce tem certeza?");
			Optional<ButtonType> escolha = alerta.showAndWait();

			if (escolha.get() == ButtonType.OK) {
				String cm = cmbOrcamentoOS.getValue().toString();
				if (cm.equals("Orcamento")) {
					this.servicoOrcamentoDAO = new ServicoOrcamentoDAO(conexaoLocal);
					boolean sucessos = servicoOrcamentoDAO.apagar(ser);
					System.out.println("sucesso : " + sucessos);
					listarServico();

				} else {
					this.servicoOsDAO = new ServicoOsDAO(conexaoLocal);
					boolean sucessos = servicoOsDAO.apagar(ser);
					System.out.println("sucesso : " + sucessos);
					listarServico();

				}
			}

		} else {
			Alert alert = new Alert(AlertType.ERROR);
			alert.setTitle("Confirmação de EXCLUSÃO");
			alert.setHeaderText("Erro ao exclui o serviço! ");
		}

	}

	public void excluirPeca() {

		Pecas pecas = new Pecas(pecas_id, null, null, null, null, null, null);
		boolean sucesso = true;
		if (sucesso) {
			Alert alerta = new Alert(AlertType.CONFIRMATION);
			alerta.setTitle("Confirmacaoo de EXCLUSAO ");
			alerta.setHeaderText("Voce quer mesmo excluir a Peca selecionada ? ");
			alerta.setContentText("O Peca sera excluida!" + "\nVoce tem certeza?");
			Optional<ButtonType> escolha = alerta.showAndWait();

			if (escolha.get() == ButtonType.OK) {
				String cm = cmbOrcamentoOS.getValue().toString();
				if (cm.equals("Orcamento")) {
					this.pecasOrcamentoDAO = new PecasOrcamentoDAO(conexaoLocal);
					boolean sucessos = pecasOrcamentoDAO.apagar(pecas);
					System.out.println("sucesso : " + sucessos);
					listarPecas();

				} else {
					this.pecasOsDAO = new PecasOsDAO(conexaoLocal);
					boolean sucessos = pecasOsDAO.apagar(pecas);
					System.out.println("sucesso : " + sucessos);
					listarPecas();

				}

			}

		}

	}

	public void selecionarServico(Servico servico) {

		if (servico != null) {

			servico_id = Integer.valueOf(servico.getId());
			System.out.println("servico id : " + servico_id);
		}
	}

	public void selecionarPeca(Pecas pecas) {
		if (pecas != null) {
			pecas_id = Integer.valueOf(pecas.getId());
			System.out.println("pecas id : " + pecas_id);
		}
	}

	public Integer tblPecasId() {
		return pecas_id;
	}

	public void telaSobre() throws IOException {
		Stage stage = new Stage();
		Image image = new Image("/br/com/sistema/icones/W3.png");

		stage.setTitle("WSISTEC Sistema Ordem de Serviço");
		stage.getIcons().add(image);
		URL FXML = this.getClass().getResource("/br/com/sistema/view/TelaDesenvolvedor.fxml");

		Parent painel = (Parent) FXMLLoader.load(FXML);
		stage.setScene(new Scene(painel));
		stage.initModality(Modality.APPLICATION_MODAL);
		stage.show();
		stage.setResizable(false);
	}

	public void editarServico() throws IOException {
		Stage stage = new Stage();
		Image image = new Image("/br/com/sistema/icones/W3.png");

		stage.setTitle("Sistema Ordem de Serviço");
		stage.getIcons().add(image);
		URL FXML = this.getClass().getResource("/br/com/sistema/view/TelaEditarServico.fxml");

		Parent painel = (Parent) FXMLLoader.load(FXML);
		stage.setScene(new Scene(painel));
		stage.initModality(Modality.APPLICATION_MODAL);
		stage.show();
		stage.setResizable(false);
	}

	public void acaoOrcamentoCancelar() {

		if (tblLista.getSelectionModel().getSelectedItem() != null) {
			Alert alerta = new Alert(AlertType.CONFIRMATION);
			alerta.setTitle("Confirmação de CANCELAMENTO ");
			alerta.setHeaderText("Voc� quer mesmo Cancelar o Orçamento selecionado ? ");
			alerta.setContentText("O Orçamento numero " + idOrcamento + "  ser� CANCELADO!" + "\nVoc� tem certeza?");
			Optional<ButtonType> escolha = alerta.showAndWait();
			String cancelado = new String("Cancelado");

			Orcamento or = new Orcamento(idOrcamento, null, null, cancelado, null, null, null, null, null, null);
			if (escolha.get() == ButtonType.OK) {
				this.orcamentoDAO = new OrcamentoDAO(conexaoLocal);
				boolean sucessos = orcamentoDAO.atualizarCancelado(or);
				System.out.println("sucesso : " + sucessos);
				ObservableList<TableViewProperty> listaAberta = FXCollections
						.observableArrayList(listaTodosOrcamentoAberto());
				tblLista.setItems(listaAberta);

			} else {
				Alert alert = new Alert(AlertType.ERROR);
				alert.setTitle("Confirmação de CANCELAMENTO");
				alert.setHeaderText("Erro ao Cancelar orçamento! ");
			}

		} else {
			Alert alert = new Alert(AlertType.WARNING);
			alert.setTitle("Confirmação de CANCELAMENTO");
			alert.setHeaderText("Selecione o Orçamento que deseja CANCELAR! ");
			alert.showAndWait();
		}
		tabInicial();
	}

	public void acaoOrcamentoAprovar() throws SQLException {
		Date dataAtual = new Date();

		Date data_saida = new java.sql.Date(dataAtual.getTime());

		if (tblLista.getSelectionModel().getSelectedItem() != null) {
			Alert alerta = new Alert(AlertType.CONFIRMATION);
			alerta.setTitle("Confirmação de APROVAÇÃO ");
			alerta.setHeaderText("Voce quer mesmo Aprovar o Orcamento selecionado ? ");
			alerta.setContentText("O Orcamento numero " + idOrcamento + "  sera APROVADO!" + "\nVoce tem certeza?");
			Optional<ButtonType> escolha = alerta.showAndWait();
			String aprovar = new String("Aprovado");
			this.ordemServicoDAO = new OrdemServicoDAO(conexaoLocal);
			idOs = ordemServicoDAO.buscarUltimoId();

			System.out.println("orcamento aprovado recebe os : " + idOs);
			Orcamento or = new Orcamento(idOrcamento, null, null, aprovar, null, data_saida, null, null,
					String.valueOf(idOs), null);
			if (escolha.get() == ButtonType.OK) {
				this.orcamentoDAO = new OrcamentoDAO(conexaoLocal);
				boolean sucessos = orcamentoDAO.atualizarAprovado(or);
				System.out.println("sucesso : " + sucessos);
				gerarOs();
				servicoIdAprovar();
				pecasIdAprovar();
				ObservableList<TableViewProperty> listaAberta = FXCollections
						.observableArrayList(listaTodosOrcamentoAberto());
				tblLista.setItems(listaAberta);

			} else {
				Alert alert = new Alert(AlertType.ERROR);
				alert.setTitle("Confirmação de APROVAÇÃO");
				alert.setHeaderText("Erro ao Aprovar orçamento! ");
			}

		} else {
			Alert alert = new Alert(AlertType.WARNING);
			alert.setTitle("Confirmação de APROVAÇÃO");
			alert.setHeaderText("Selecione o Orçamento que deseja APROVAR! ");
			alert.showAndWait();
		}
		tabInicial();

	}

	public void acaoOsCancelar() {

		if (tblLista.getSelectionModel().getSelectedItem() != null) {
			Alert alerta = new Alert(AlertType.CONFIRMATION);
			alerta.setTitle("Confirmação de CANCELAMENTO ");
			alerta.setHeaderText("Voc� quer mesmo Cancelar a Ordem de Serviço selecionada ? ");
			alerta.setContentText(
					"A Ordem de Serviço numero " + idOrcamento + "  ser� CANCELADA!" + "\nVoc� tem certeza?");
			Optional<ButtonType> escolha = alerta.showAndWait();
			String cancelada = new String("Cancelada");
			OrdemServico os = new OrdemServico(idOrcamento, null, null, cancelada, null, null, null, null, null, null,
					null);
			if (escolha.get() == ButtonType.OK) {
				this.ordemServicoDAO = new OrdemServicoDAO(conexaoLocal);
				boolean sucessos = ordemServicoDAO.atualizarCancelado(os);
				System.out.println("sucesso : " + sucessos);
				ObservableList<TableViewProperty> listaAberta = FXCollections.observableArrayList(listaTodosOsAberta());
				tblLista.setItems(listaAberta);

			} else {
				Alert alert = new Alert(AlertType.ERROR);
				alert.setTitle("Confirmação de CANCELAMENTO");
				alert.setHeaderText("Erro ao Cancelar Ordem de Serviço! ");
			}

		} else {
			Alert alert = new Alert(AlertType.WARNING);
			alert.setTitle("Confirmação de CANCELAMENTO");
			alert.setHeaderText("Selecione a Ordem de Serviço que deseja CANCELAR! ");
			alert.showAndWait();
		}

		tabInicial();

	}

	public void acaoOsAprovar() throws IOException {
		if (tblLista.getSelectionModel().getSelectedItem() != null) {
			Stage stage = new Stage();
			Image image = new Image("/br/com/sistema/icones/W3.png");

			stage.setTitle("Formas de Pagamento");
			stage.getIcons().add(image);
			URL FXML = this.getClass().getResource("/br/com/sistema/view/TelaPagamento.fxml");

			Parent painel = (Parent) FXMLLoader.load(FXML);
			stage.setScene(new Scene(painel));
			stage.initModality(Modality.APPLICATION_MODAL);
			stage.show();
			stage.setResizable(false);

		} else {
			Alert alert = new Alert(AlertType.WARNING);
			alert.setTitle("Confirmacao de FECHAMENTO");
			alert.setHeaderText("Selecione a Ordem de Servico que deseja FECHAR! ");
			alert.showAndWait();
		}

	}

	public void gerarOs() throws SQLException {
		this.ordemServicoDAO = new OrdemServicoDAO(conexaoLocal);
		idOs = ordemServicoDAO.buscarUltimoId();

		this.ordemServicoDAO = new OrdemServicoDAO(conexaoLocal);
		Alert alert = new Alert(AlertType.INFORMATION);
		alert.setTitle("Ordem de Servico");
		alert.setHeaderText("Ordem de Servico Gerada com sucesso !");
		alert.setContentText("Ordem de Servico numero : " + idOs);
		alert.showAndWait();
		gerarOrdemServico();
		tabInicial();

	}

	public void gerarOrdemServico() {
		String servico = null, status = null, km = null;
		Date dataEntrada = null, dataPrometida = null;
		Pessoa pessoa = null;
		Veiculo veiculo = null;
		String orcamento_id = null;

		orcamento_id = String.valueOf(idOrcamento);

		System.out.println("orcamento recebido numero : " + orcamento_id);

		this.orcamentoDAO = new OrcamentoDAO(conexaoLocal);
		for (Orcamento orcamento : orcamentoDAO.buscarIdOrcamento(idOrcamento)) {
			servico = orcamento.getServico();
			dataEntrada = orcamento.getData_entrada();
			dataPrometida = orcamento.getData_saida();
			status = "Aberta";
			pessoa = new Pessoa();
			pessoa.setId(orcamento.getPessoa_id().getId());
			veiculo = new Veiculo();
			veiculo.setId(orcamento.getVeiculo_id().getId());
			km = orcamento.getKm();
			System.out.println("buscou km : " + km);

		}

		OrdemServico os = new OrdemServico(idOs, servico, km, status, dataEntrada, dataPrometida, pessoa, veiculo,
				orcamento_id, km, null);

		this.ordemServicoDAO = new OrdemServicoDAO(conexaoLocal);
		ordemServicoDAO.inserir(os);

	}

	public String ComboBox() {
		System.out.println("valor cmb : " + cmb_static);
		return cmb_static;
	}

	public void servicoIdAprovar() {
		Servico servi = null;
		String descricao = null, funcionario = null;
		BigDecimal valor = null;
		OrdemServico os = null;
		Integer id = null;
		this.servicoOrcamentoDAO = new ServicoOrcamentoDAO(conexaoLocal);
		for (Servico servico : servicoOrcamentoDAO.buscarIdServico(idOrcamento)) {
			id = servico.getId();
			descricao = servico.getDescricao();
			funcionario = servico.getFuncionario();
			valor = servico.getValor();

			os = new OrdemServico(idOs, null, null, null, null, null, null, null, null, null, null);
			System.out.println("os.setId :" + os.getId());
			servi = new Servico(id, null, descricao, funcionario, valor, null, os);
			this.servicoOsDAO = new ServicoOsDAO(conexaoLocal);
			boolean sucesso = servicoOsDAO.inserir(servi);
			if (sucesso) {
				System.out.println("servico inserido com sucesso");
			}

		}

	}

	public void pecasIdAprovar() {
		Integer quantidade = null;
		String produto = null;
		BigDecimal valorUnitario = null;
		BigDecimal valorTotal = null;
		OrdemServico os = null;
		Integer id = null;
		this.pecasOrcamentoDAO = new PecasOrcamentoDAO(conexaoLocal);
		for (Pecas pecas : pecasOrcamentoDAO.buscarIdPecas(idOrcamento)) {
			id = pecas.getId();
			produto = pecas.getProduto();
			quantidade = pecas.getQuantidade();
			valorUnitario = pecas.getValorUnitario();
			valorTotal = pecas.getValorTotal();

			os = new OrdemServico(idOs, null, null, null, null, null, null, null, null, null, null);
			System.out.println("os.setId :" + os.getId());
			Pecas pec = new Pecas(id, produto, quantidade, valorUnitario, valorTotal, os, null);
			this.pecasOsDAO = new PecasOsDAO(conexaoLocal);
			boolean sucesso = pecasOsDAO.inserir(pec);
			if (sucesso) {
				System.out.println("pecas adicionada com sucesso");
			}
		}

	}

	public void tabInicial() {
		tabLista.getTabPane().getSelectionModel().select(tabLista);
	}

	public void imprimirOrcamento() throws JRException, SQLException {
		ArrayList<RelatorioOrcamento> lista = new ArrayList<>();
		ArrayList<RelatorioOrcamento> listaPecas = new ArrayList<>();
		ArrayList<RelatorioOrcamento> listaServico = new ArrayList<>();
		String servicos = null;
		String descricao = null;
		String valor = null;
		String codigo = null;
		String produto = null;
		String qtde = null;
		String valor_unitario = null;
		String valor_total = null;
		String telefoneEmpresa = null;
		String numeroEmpresa = null;
		String nomeEmpresa = null;
		String bairroEmpresa = null;
		String cidadeEmpresa = null;
		String cnpjEmpresa = null;
		String emailEmpresa = null;
		String enderecoEmpresa = null;
		String estadoEmpresa = null;
		String cepEmpresa = null;
		String ano = null;
		String bairroPessoa = null;
		String cepPessoa = null;
		String chassis = null;
		String cidadePessoa = null;
		String combustivel = null;
		String cor = null;
		String cpfCnpjPessoa = null;
		String data_entrada = null;
		String data_saida = null;
		String emailPessoa = null;
		String enderecoPessoa = null;
		String estadoPessoa = null;
		String km = null;
		String marca = null;
		String modelo = null;
		String nomePessoa = null;
		String numero = null;
		String numeroPessoa = null;
		String placa = null;
		String responsavel = null;
		String status = null;
		String telefonePessoa = null;
		String listaString = new String("----");

		this.relatorioOrcamentoDAO = new RelatorioOrcamentoDAO(conexaoLocal);
		for (RelatorioOrcamento relatorio : relatorioOrcamentoDAO.IdOrcamento(idOrcamento, veiculo_buscar_id)) {
			ano = relatorio.getAno();
			bairroPessoa = relatorio.getBairroPessoa();
			cepPessoa = relatorio.getCepPessoa();
			chassis = relatorio.getChassis();
			cidadePessoa = relatorio.getCidadePessoa();
			combustivel = relatorio.getCombustivel();
			cor = relatorio.getCor();
			cpfCnpjPessoa = relatorio.getCpfCnpjPessoa();
			data_entrada = relatorio.getData_entrada();
			data_saida = relatorio.getData_saida();
			emailPessoa = relatorio.getEmailPessoa();
			enderecoPessoa = relatorio.getEnderecoPessoa();
			estadoPessoa = relatorio.getEstadoPessoa();
			km = relatorio.getKm();
			marca = relatorio.getMarca();
			modelo = relatorio.getModelo();
			nomePessoa = relatorio.getNomePessoa();
			numero = relatorio.getNumero();
			numeroPessoa = relatorio.getNumeroPessoa();
			placa = relatorio.getPlaca();
			status = relatorio.getStatus();
			telefonePessoa = relatorio.getTelefonePessoa();
			telefoneEmpresa = relatorio.getTelefoneEmpresa();
			numeroEmpresa = relatorio.getNumeroEmpresa();
			nomeEmpresa = relatorio.getNomeEmpresa();
			bairroEmpresa = relatorio.getBairroEmpresa();
			cidadeEmpresa = relatorio.getCidadeEmpresa();
			cnpjEmpresa = relatorio.getCnpjEmpresa();
			emailEmpresa = relatorio.getEmailEmpresa();
			enderecoEmpresa = relatorio.getEnderecoEmpresa();
			estadoEmpresa = relatorio.getEstadoEmpresa();
			cepEmpresa = relatorio.getCepEmpresa();

			String valorPecas = lblValorTotalPecas.getText();
			String valorServico = lblValorTotalServico.getText();
			String valorTotal = txtValorTotalPecasServico.getText();

			RelatorioOrcamento relatorioOs = new RelatorioOrcamento(nomeEmpresa, cnpjEmpresa, enderecoEmpresa,
					bairroEmpresa, cepEmpresa, numeroEmpresa, estadoEmpresa, cidadeEmpresa, telefoneEmpresa,
					emailEmpresa, numero, null, status, data_entrada, data_saida, nomePessoa, cpfCnpjPessoa,
					enderecoPessoa, bairroPessoa, numeroPessoa, estadoPessoa, cidadePessoa, cepPessoa, telefonePessoa,
					emailPessoa, marca, modelo, placa, km, chassis, cor, ano, combustivel, valorPecas, valorServico,
					valorTotal);
			relatorioOs.setObservacao(relatorio.getObservacao());

			lista.add(relatorioOs);
		}

		this.pecasOrcamentoDAO = new PecasOrcamentoDAO(conexaoLocal);
		for (Pecas pecas : pecasOrcamentoDAO.buscarIdPecas(idOrcamento)) {
			codigo = String.valueOf(pecas.getId());
			System.out.println("codigo peças : " + codigo);
			produto = pecas.getProduto();
			System.out.println("codigo produto : " + produto);
			qtde = String.valueOf(pecas.getQuantidade());
			System.out.println("codigo qtde : " + qtde);
			valor_unitario = String.valueOf(pecas.getValorUnitario());
			System.out.println("codigo valor_unitario : " + valor_unitario);
			valor_total = String.valueOf(pecas.getValorTotal());
			System.out.println("codigo valor_total : " + valor_total);

			RelatorioOrcamento relatorioPecas = new RelatorioOrcamento(codigo, produto, qtde, valor_unitario,
					valor_total);
			listaPecas.add(relatorioPecas);
		}

		if (listaPecas.isEmpty() || listaPecas.equals(null)) {
			System.out.println("lista peças esta vazia :");
			RelatorioOrcamento relatorioPecas = new RelatorioOrcamento(listaString, listaString, listaString,
					listaString, listaString);
			listaPecas.add(relatorioPecas);
		} else {
			System.out.println("lista peças não esta vazia :");
		}

		this.servicoOrcamentoDAO = new ServicoOrcamentoDAO(conexaoLocal);
		for (Servico ser : servicoOrcamentoDAO.buscarIdServico(idOrcamento)) {
			servicos = ser.getServico();
			System.out.println("servico tipo servico : " + servicos);
			descricao = ser.getDescricao();
			System.out.println("servico descricao : " + descricao);
			valor = String.valueOf(ser.getValor());
			System.out.println("servico valor : " + valor);
			responsavel = ser.getFuncionario();

			RelatorioOrcamento relatorioServico = new RelatorioOrcamento(servicos, descricao, valor, responsavel);
			listaServico.add(relatorioServico);
		}

		if (listaServico.isEmpty() || listaServico.equals(null)) {
			System.out.println("lista peças esta vazia :");
			RelatorioOrcamento relatorioServico = new RelatorioOrcamento(listaString, listaString, listaString,
					listaString);
			listaServico.add(relatorioServico);
		} else {
			System.out.println("lista peças não esta vazia :");
		}

		Relatorio relatorio = new Relatorio();

		relatorio.gerarRelatorioOrcamento(lista, listaPecas, listaServico);

	}

	public void imprimirOs() throws JRException, SQLException {
		ArrayList<RelatorioOs> lista = new ArrayList<>();
		ArrayList<RelatorioOs> listaPecas = new ArrayList<>();
		ArrayList<RelatorioOs> listaServico = new ArrayList<>();
		String servicos = null;
		String descricao = null;
		String valor = null;
		String codigo = null;
		String produto = null;
		String qtde = null;
		String valor_unitario = null;
		String valor_total = null;
		String telefoneEmpresa = null;
		String numeroEmpresa = null;
		String nomeEmpresa = null;
		String bairroEmpresa = null;
		String cidadeEmpresa = null;
		String cnpjEmpresa = null;
		String emailEmpresa = null;
		String enderecoEmpresa = null;
		String estadoEmpresa = null;
		String cepEmpresa = null;
		String ano = null;
		String bairroPessoa = null;
		String cepPessoa = null;
		String chassis = null;
		String cidadePessoa = null;
		String combustivel = null;
		String cor = null;
		String cpfCnpjPessoa = null;
		String data_entrada = null;
		String data_saida = null;
		String emailPessoa = null;
		String enderecoPessoa = null;
		String estadoPessoa = null;
		String km = null;
		String marca = null;
		String modelo = null;
		String nomePessoa = null;
		String numero = null;
		String numeroPessoa = null;
		String placa = null;
		String responsavel = null;
		String status = null;
		String telefonePessoa = null;
		String listaString = new String("----");
		String observacao = null;

		this.relatorioOsDAO = new RelatorioOsDAO(conexaoLocal);
		for (RelatorioOs relatorio : relatorioOsDAO.IdOs(idOrcamento, veiculo_buscar_id)) {
			ano = relatorio.getAno();
			bairroPessoa = relatorio.getBairroPessoa();
			cepPessoa = relatorio.getCepPessoa();
			chassis = relatorio.getChassis();
			cidadePessoa = relatorio.getCidadePessoa();
			combustivel = relatorio.getCombustivel();
			cor = relatorio.getCor();
			cpfCnpjPessoa = relatorio.getCpfCnpjPessoa();
			data_entrada = relatorio.getData_entrada();
			data_saida = relatorio.getData_saida();
			emailPessoa = relatorio.getEmailPessoa();
			enderecoPessoa = relatorio.getEnderecoPessoa();
			estadoPessoa = relatorio.getEstadoPessoa();
			km = relatorio.getKm();
			marca = relatorio.getMarca();
			modelo = relatorio.getModelo();
			nomePessoa = relatorio.getNomePessoa();
			numero = relatorio.getNumero();
			numeroPessoa = relatorio.getNumeroPessoa();
			placa = relatorio.getPlaca();
			status = relatorio.getStatus();
			telefonePessoa = relatorio.getTelefonePessoa();
			telefoneEmpresa = relatorio.getTelefoneEmpresa();
			numeroEmpresa = relatorio.getNumeroEmpresa();
			nomeEmpresa = relatorio.getNomeEmpresa();
			bairroEmpresa = relatorio.getBairroEmpresa();
			cidadeEmpresa = relatorio.getCidadeEmpresa();
			cnpjEmpresa = relatorio.getCnpjEmpresa();
			emailEmpresa = relatorio.getEmailEmpresa();
			enderecoEmpresa = relatorio.getEnderecoEmpresa();
			estadoEmpresa = relatorio.getEstadoEmpresa();
			cepEmpresa = relatorio.getCepEmpresa();
			observacao = relatorio.getObservacao();

			String valorPecas = lblValorTotalPecas.getText();
			String valorServico = lblValorTotalServico.getText();
			String valorTotal = txtValorTotalPecasServico.getText();

			RelatorioOs relatorioOs = new RelatorioOs(nomeEmpresa, cnpjEmpresa, enderecoEmpresa, bairroEmpresa,
					cepEmpresa, numeroEmpresa, estadoEmpresa, cidadeEmpresa, telefoneEmpresa, emailEmpresa, numero,
					null, status, data_entrada, data_saida, nomePessoa, cpfCnpjPessoa, enderecoPessoa, bairroPessoa,
					numeroPessoa, estadoPessoa, cidadePessoa, cepPessoa, telefonePessoa, emailPessoa, marca, modelo,
					placa, km, chassis, cor, ano, combustivel, valorPecas, valorServico, valorTotal, observacao);

			lista.add(relatorioOs);
		}

		this.pecasOsDAO = new PecasOsDAO(conexaoLocal);
		for (Pecas pecas : pecasOsDAO.buscarIdPecas(idOrcamento)) {
			codigo = String.valueOf(pecas.getId());
			System.out.println("codigo peças : " + codigo);
			produto = pecas.getProduto();
			System.out.println("codigo produto : " + produto);
			qtde = String.valueOf(pecas.getQuantidade());
			System.out.println("codigo qtde : " + qtde);
			valor_unitario = String.valueOf(pecas.getValorUnitario());
			System.out.println("codigo valor_unitario : " + valor_unitario);
			valor_total = String.valueOf(pecas.getValorTotal());
			System.out.println("codigo valor_total : " + valor_total);

			RelatorioOs relatorioPecas = new RelatorioOs(codigo, produto, qtde, valor_unitario, valor_total);
			listaPecas.add(relatorioPecas);
		}

		if (listaPecas.isEmpty() || listaPecas.equals(null)) {
			System.out.println("lista peças esta vazia :");
			RelatorioOs relatorioPecas = new RelatorioOs(listaString, listaString, listaString, listaString,
					listaString);
			listaPecas.add(relatorioPecas);
		} else {
			System.out.println("lista peças não esta vazia :");
		}

		this.servicoOsDAO = new ServicoOsDAO(conexaoLocal);
		for (Servico ser : servicoOsDAO.buscarIdServico(idOrcamento)) {
			servicos = ser.getServico();
			System.out.println("servico tipo servico : " + servicos);
			descricao = ser.getDescricao();
			System.out.println("servico descricao : " + descricao);
			valor = String.valueOf(ser.getValor());
			System.out.println("servico valor : " + valor);
			responsavel = ser.getFuncionario();

			RelatorioOs relatorioServico = new RelatorioOs(servicos, descricao, valor, responsavel);
			listaServico.add(relatorioServico);
		}

		if (listaServico.isEmpty() || listaServico.equals(null)) {
			System.out.println("lista peças esta vazia :");
			RelatorioOs relatorioServico = new RelatorioOs(listaString, listaString, listaString, listaString);
			listaServico.add(relatorioServico);
		} else {
			System.out.println("lista peças não esta vazia :");
		}

		Relatorio relatorio = new Relatorio();

		relatorio.gerarRelatorioOs(lista, listaPecas, listaServico);
	}

	private void editarOrcamentoOs(String OrcamentoOs) throws IOException {
		switch (OrcamentoOs) {
		case "Orcamento":
			if (cmbOrcamentoOS.getValue().toString().equalsIgnoreCase("Orcamento")) {
				if (tblLista.getSelectionModel().getSelectedItem() != null) {

					Stage stage = new Stage();
					Image image = new Image("/br/com/sistema/icones/W3.png");

					stage.setTitle("WSISTEC Sistema Ordem de Serviço");
					stage.getIcons().add(image);
					URL FXML = this.getClass().getResource("/br/com/sistema/view/TelaEditarOrcamento.fxml");

					Parent painel = (Parent) FXMLLoader.load(FXML);
					stage.setScene(new Scene(painel));
					stage.initModality(Modality.APPLICATION_MODAL);
					stage.show();
					stage.setResizable(false);

				} else {
					Alert alert = new Alert(AlertType.WARNING);
					alert.setHeaderText("Selecione o Orçamento que deseja EDITAR! ");
					alert.showAndWait();
					return;
				}
			}

			break;

		case "Ordem Servico":
			if (cmbOrcamentoOS.getValue().toString().equalsIgnoreCase("Ordem Servico")) {
				if (tblLista.getSelectionModel().getSelectedItem() != null) {

					Stage stage = new Stage();
					Image image = new Image("/br/com/sistema/icones/W3.png");

					stage.setTitle("WSISTEC Sistema Ordem de Serviço");
					stage.getIcons().add(image);
					URL FXML = this.getClass().getResource("/br/com/sistema/view/TelaEditarOs.fxml");

					Parent painel = (Parent) FXMLLoader.load(FXML);
					stage.setScene(new Scene(painel));
					stage.initModality(Modality.APPLICATION_MODAL);
					stage.show();
					stage.setResizable(false);

				} else {
					Alert alert = new Alert(AlertType.WARNING);
					alert.setHeaderText("Selecione a Ordem de Serviço que deseja EDITAR! ");
					alert.showAndWait();
					return;
				}
			}
			break;

		default:
			break;
		}
	}

	public void atualizaHoras() {
		Date dataHoje = new Date();
		lblHora.setText(formatador.format(dataHoje));
	}

	public BigDecimal valorTotal() {
		System.out.println("valor toral : " + valorTotal);
		return valorTotal;
	}

	public void textFieldInicial(TextField tf) {
		Platform.runLater(new Runnable() {
			@Override
			public void run() {
				tf.requestFocus();
			}
		});
	}

	// ─── Configuração responsiva das colunas ────────────────────────────────────

	/**
	 * Distribui as colunas do tblLista proporcionalmente à largura da tabela.
	 * Porcentagens: Numero=5 | Cliente=23 | Serviço=9 | Veiculo=21 | Chassis=15 |
	 * Placa=8 | DataEntrada=9 | DataPrometida=10
	 */
	private void configurarColunasTblLista() {
		tblLista.setColumnResizePolicy(TableView.UNCONSTRAINED_RESIZE_POLICY);

		double[] percentuais = { 5, 23, 9, 21, 15, 8, 9, 10 };

		List<TableColumn<TableViewProperty, ?>> colunas = Arrays.asList(clnNumero, clnCliente, clnServico, clnVeiculo,
				clnChassis, clnPlaca, clnDataEntrada, clnDataPrometida);

		// Aplica o binding assim que a tabela tiver largura definida
		tblLista.widthProperty().addListener((obs, oldW, newW) -> {
			double larguraUtil = newW.doubleValue() - 2; // desconta bordas
			for (int i = 0; i < colunas.size(); i++) {
				colunas.get(i).setPrefWidth(larguraUtil * percentuais[i] / 100.0);
			}
		});
	}

	private void configurarColunasTblPecas() {
		tblPecas.setColumnResizePolicy(TableView.UNCONSTRAINED_RESIZE_POLICY);

		double[] percentuais = { 12, 38, 15, 17, 18 };

		List<TableColumn<Pecas, ?>> colunas = Arrays.asList(clnCodigoTelaPecas, clnProdutoTelaPecas, clnQtdeTelaPecas,
				clnValorUniTelaPecas, clnValorTotalTelaPecas);

		tblPecas.widthProperty().addListener((obs, oldW, newW) -> {
			double larguraUtil = newW.doubleValue() - 2;
			for (int i = 0; i < colunas.size(); i++) {
				colunas.get(i).setPrefWidth(larguraUtil * percentuais[i] / 100.0);
			}
		});
	}

	private void configurarColunasTblServico() {
		tblServico.setColumnResizePolicy(TableView.UNCONSTRAINED_RESIZE_POLICY);

		double[] percentuais = { 20, 60, 20 };

		List<TableColumn<Servico, ?>> colunas = Arrays.asList(clnFuncionarioTelaServico, clnDescricaoTelaServico,
				clnValorTelaServico);

		tblServico.widthProperty().addListener((obs, oldW, newW) -> {
			double larguraUtil = newW.doubleValue() - 2;
			for (int i = 0; i < colunas.size(); i++) {
				colunas.get(i).setPrefWidth(larguraUtil * percentuais[i] / 100.0);
			}
		});
	}

	public <T> void chamarTelaComAtualizacao(String tela, Consumer<T> configurarControlador) throws IOException {
		Stage stage = new Stage();
		Image image = new Image("/br/com/sistema/icones/W3.png");

		stage.getIcons().add(image);
		URL FXML = this.getClass().getResource("/br/com/sistema/view/" + tela + ".fxml");

		FXMLLoader loader = new FXMLLoader(FXML);
		Parent painel = loader.load();

		T controlador = loader.getController();

		if (controlador != null && configurarControlador != null) {
			configurarControlador.accept(controlador);
		}

		stage.setScene(new Scene(painel));
		stage.initModality(Modality.APPLICATION_MODAL);
		stage.show();
		stage.setResizable(false);
	}

}