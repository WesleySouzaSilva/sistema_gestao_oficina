package br.com.sistema.controll;

import br.com.sistema.conexao.ConfigBanco;
import java.io.IOException;
import java.math.BigDecimal;
import java.net.URL;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

import br.com.sistema.conexao.Conexao;
import br.com.sistema.conexao.ConexaoLocal;
import br.com.sistema.listeners.ListenerParaMaiusculas;
import br.com.sistema.model.DetalhesPagamento;
import br.com.sistema.model.Pagamento;
import br.com.sistema.model.Relatorio;
import br.com.sistema.model.RelatorioPagamento;
import br.com.sistema.model.dao.DetalhesPagamentoDAO;
import br.com.sistema.model.dao.PagamentoDAO;
import br.com.sistema.model.dao.RelatorioPagamentoDAO;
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
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.paint.Color;
import javafx.stage.Modality;
import javafx.stage.Stage;
import net.sf.jasperreports.engine.JRException;

public class TelaRelatorioPagamento {

	@FXML
	private TableView<DetalhesPagamento> tbDetalhesPagamento;

	@FXML
	private TableColumn<DetalhesPagamento, String> clnDetalhesTipo;

	@FXML
	private TableColumn<DetalhesPagamento, BigDecimal> clnDetalhesValor;

	@FXML
	private TableColumn<DetalhesPagamento, String> clnDataPagamento;

	@FXML
	private TextField txtTotalRecebido;

	@FXML
	private TextField txtTotalReceber;

	@FXML
	private TextField txtSaldoDevedor;

	@FXML
	private TextField txtPesquisa;

	@FXML
	private TableView<RelatorioPagamento> tbPagamento;

	@FXML
	private TableColumn<RelatorioPagamento, String> clnNumeroOs;

	@FXML
	private TableColumn<RelatorioPagamento, String> clnTipo;

	@FXML
	private TableColumn<RelatorioPagamento, String> clnParcelas;

	@FXML
	private TableColumn<RelatorioPagamento, BigDecimal> clnValorPago;

	@FXML
	private TableColumn<RelatorioPagamento, BigDecimal> clnValorPendente;

	@FXML
	private TableColumn<RelatorioPagamento, BigDecimal> clnValorTotal;

	@FXML
	private TableColumn<RelatorioPagamento, String> clnDataFechamento;

	@FXML
	private TableColumn<RelatorioPagamento, String> clnDataVencimento;

	@FXML
	private TableColumn<RelatorioPagamento, String> clnSituacao;

	@FXML
	private Button btnReceberTotal;

	@FXML
	private Button btnReceberParcelado;

	@FXML
	private Button btnExcluirRecebimento;

	@FXML
	private Label lblValorReceber;

	@FXML
	private Label lblValorPago;

	@FXML
	private Label lblValorTotal;

	@FXML
	private ComboBox<String> cmbBuscar;

	@FXML
	private Button btnAtualizar;

	@FXML
	private Button btnImprimir;

	@FXML
	private Button btnExcluirPagamento;

	@FXML
	private DatePicker txtDataInicial;

	@FXML
	private DatePicker txtDataFinal;

	private RelatorioPagamentoDAO relatorioPagamentoDAO = null;
	private static Integer id_relatorioPagamento = null, detalheId = null;
	private Date dataInicial = null;
	private Date dataFinal = null;
	private static String valorReceberCalculo = null;
	private DecimalFormat decimal = new DecimalFormat("###,###,###,##0.00");
	private ConexaoLocal conexaoLocal = Principal.getConexaoLocal();

	public void initialize() {

		// No initialize(), ao final, adicione:
		configurarColunasTbPagamento();
		configurarColunasTbDetalhesPagamento();

		TableViewUtil.configurarColunaData(clnDataVencimento);
		TableViewUtil.configurarColunaValor(clnValorPago, Color.GREEN);
		TableViewUtil.configurarColunaValor(clnValorPendente, Color.RED);
		TableViewUtil.configurarColunaValor(clnValorTotal, Color.DARKBLUE);
		TableViewUtil.configurarColunaStatus(clnSituacao);

		comboBoxBusca();

		txtPesquisa.textProperty().addListener(new ListenerParaMaiusculas(txtPesquisa));
		txtSaldoDevedor.setEditable(false);
		txtTotalReceber.setEditable(false);
		txtTotalRecebido.setEditable(false);
		txtPesquisa.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				if (event.getCode() == KeyCode.ENTER) {
					preencherTabela();
					return;
				}

			}
		});

		btnAtualizar.setOnAction(e -> {
			preencherTabela();

		});

		tbPagamento.getSelectionModel().selectedItemProperty().addListener(
				(observable, oldValue, newValue) -> selecionarRelatorioPagamento((RelatorioPagamento) newValue));

		tbDetalhesPagamento.getSelectionModel().selectedItemProperty()
				.addListener((observable, oldValue, newValue) -> detalhePagamento((DetalhesPagamento) newValue));

		tbPagamento.setOnMouseClicked(e -> {
			if (tbPagamento.getSelectionModel().getSelectedItems() != null) {
				preeencherTabelaDetalhesPagamento();

			}
		});

		btnExcluirRecebimento.setOnAction(e -> {
			try {
				excluirDetalhe();
			} catch (SQLException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		});

		btnExcluirPagamento.setOnAction(e -> excluirPagamento());

		btnReceberTotal.setOnAction(e -> {
			if (tbPagamento.getSelectionModel().getSelectedItem() == null) {
				Alert dlg = new Alert(AlertType.WARNING);
				dlg.setContentText("selecione o pagamento para Receber Total!!!");
				dlg.showAndWait();
				tbPagamento.requestFocus();
				return;
			} else {
				try {
					receberTotal();
					preencherTabela();
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
			}
		});

		btnReceberParcelado.setOnAction(e -> {
			if (tbPagamento.getSelectionModel().getSelectedItem() == null) {
				Alert dlg = new Alert(AlertType.WARNING);
				dlg.setContentText("selecione o pagamento para Receber Parcelado!!!");
				dlg.showAndWait();
				tbPagamento.requestFocus();
				return;
			} else {
				try {
					receberParcelado();
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				} catch (IOException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
			}
		});

		btnImprimir.setOnAction(e -> {
			if (txtDataFinal.getValue() == null
					|| txtDataFinal.getValue().equals("null") && txtDataInicial.getValue() == null
					|| txtDataInicial.getValue().equals("null") && cmbBuscar.getValue().equals("null")
					|| cmbBuscar.getValue() == null || cmbBuscar.getValue().isEmpty()) {
				Alert dlg = new Alert(AlertType.WARNING);
				dlg.setContentText("Preencha a tabela para imprimir o Relatorio");
				dlg.showAndWait();
				btnAtualizar.requestFocus();
				return;
			} else {
				try {
					imprimeRelatorio();
				} catch (JRException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();

				}
			}
		});

	}

	private void excluirPagamento() {

		RelatorioPagamento relatorioPagamento = new RelatorioPagamento();
		relatorioPagamento.setId(id_relatorioPagamento);
		if (tbPagamento.getSelectionModel().getSelectedItem() == null) {
			Alert dlg = new Alert(AlertType.WARNING);
			ValidationFields.checkEmptyFields(btnExcluirRecebimento);
			dlg.setContentText("Selecione o pagamento que deseja EXCLUIR!");
			dlg.showAndWait();
			btnExcluirRecebimento.requestFocus();
			return;
		} else {
			ButtonType sim = new ButtonType("SIM", ButtonBar.ButtonData.YES);
			ButtonType nao = new ButtonType("NÃO", ButtonBar.ButtonData.NO);
			Alert alert = new Alert(AlertType.INFORMATION, "Deseja realmente excluir o pagamento ?", sim, nao);

			Optional<ButtonType> result = alert.showAndWait();

			if (result.get().equals(sim)) {
				this.relatorioPagamentoDAO = new RelatorioPagamentoDAO(conexaoLocal);
				boolean sucesso = relatorioPagamentoDAO.apagar(relatorioPagamento);
				if (sucesso) {
					Alert dlg = new Alert(AlertType.INFORMATION);
					dlg.setContentText("Pagamento excluido com sucesso!");
					dlg.showAndWait();
					preencherTabela();
					tbDetalhesPagamento.getItems().clear();
				}
				
			}
		}
	}

	public void selecionarRelatorioPagamento(RelatorioPagamento pagamento) {
		if (pagamento.getId() != null) {
			id_relatorioPagamento = Integer.valueOf(pagamento.getId());
			System.out.println("id tabela : " + id_relatorioPagamento);
		}

	}

	public Integer IdRelatorioPagamento() {
		return id_relatorioPagamento;
	}

	public void detalhePagamento(DetalhesPagamento d) {
		detalheId = d.getId();
	}

	private void excluirDetalhe() throws SQLException {
		if (tbDetalhesPagamento.getSelectionModel().getSelectedItem() == null) {
			Alert dlg = new Alert(AlertType.WARNING);
			ValidationFields.checkEmptyFields(btnExcluirRecebimento);
			dlg.setContentText("Selecione o pagamento parcelado que deseja EXCLUIR!");
			dlg.showAndWait();
			btnExcluirRecebimento.requestFocus();
			return;
		} else {
			ButtonType sim = new ButtonType("SIM", ButtonBar.ButtonData.YES);
			ButtonType nao = new ButtonType("NÃO", ButtonBar.ButtonData.NO);
			Alert alert = new Alert(AlertType.INFORMATION, "Deseja realmente excluir o pagamento ?", sim, nao);

			Optional<ButtonType> result = alert.showAndWait();

			if (result.get().equals(sim)) {
				Conexao conexao = ConfigBanco.novaConexao();
				DetalhesPagamentoDAO detalhesDAO = new DetalhesPagamentoDAO(conexaoLocal);
				PagamentoDAO pagamentoDAO = new PagamentoDAO(conexaoLocal);

				// Buscar valor antes de excluir
				BigDecimal valorExcluido = detalhesDAO.buscarValorPorId(detalheId);

				// Excluir detalhe
				boolean excluido = detalhesDAO.excluir(id_relatorioPagamento);
				System.out.println("Detalhe excluído: " + excluido);

				if (excluido) {
					// Reverter pagamento
					boolean revertido = pagamentoDAO.reverterPagamento(id_relatorioPagamento, valorExcluido);
					System.out.println("Pagamento revertido: " + revertido);

					if (revertido) {
						Alert dlg = new Alert(AlertType.INFORMATION);
						dlg.setContentText("Detalhe excluído e pagamento revertido com sucesso!");
						dlg.showAndWait();
						preencherTabela();
					}
				}

				
			}
		}

	}

	public void excluirDetalhePagamento(Integer idDetalhe, Integer idPagamento) throws SQLException {

	}

	public void comboBoxBusca() {
		ObservableList<String> observaLista = FXCollections.observableArrayList("Nome Cliente", "Situação",
				"Tipo de Pagamento", "Observações", "Todos");

		cmbBuscar.setItems(observaLista);
	}

	public void preencherTabela() {

		String cmbBusca = null;
		if (txtDataInicial.getValue() == null) {
			Alert dlg = new Alert(AlertType.INFORMATION);
			ValidationFields.checkEmptyFields(txtDataInicial);
			dlg.setContentText("selecione o campo Data Inicial!!!");
			dlg.showAndWait();
			txtDataInicial.requestFocus();
			return;
		} else {
			dataInicial = java.sql.Date.valueOf(txtDataInicial.getValue());

		}
		if (txtDataFinal.getValue() == null) {
			Alert dlg = new Alert(AlertType.INFORMATION);
			ValidationFields.checkEmptyFields(txtDataFinal);
			dlg.setContentText("selecione o campo Data Final!!!");
			dlg.showAndWait();
			txtDataFinal.requestFocus();

			return;

		} else {
			dataFinal = java.sql.Date.valueOf(txtDataFinal.getValue());
		}

		if (cmbBuscar.getValue() == null) {
			Alert dlg = new Alert(AlertType.INFORMATION);
			ValidationFields.checkEmptyFields(cmbBuscar);
			dlg.setContentText("selecione o campo Buscar!!!");
			dlg.showAndWait();
			cmbBuscar.requestFocus();
			return;

		} else {
			cmbBusca = cmbBuscar.getValue();
		}

		this.relatorioPagamentoDAO = new RelatorioPagamentoDAO(conexaoLocal);
		clnNumeroOs.setCellValueFactory(new PropertyValueFactory<RelatorioPagamento, String>("nomeCliente"));
		clnTipo.setCellValueFactory(new PropertyValueFactory<RelatorioPagamento, String>("tipo"));
		clnParcelas.setCellValueFactory(new PropertyValueFactory<RelatorioPagamento, String>("observacoes"));
		clnValorTotal.setCellValueFactory(new PropertyValueFactory<RelatorioPagamento, BigDecimal>("valorTotal"));
		clnValorPago.setCellValueFactory(new PropertyValueFactory<RelatorioPagamento, BigDecimal>("valorPago"));
		clnValorPendente.setCellValueFactory(new PropertyValueFactory<RelatorioPagamento, BigDecimal>("valorPendente"));
		clnValorTotal.setCellValueFactory(new PropertyValueFactory<RelatorioPagamento, BigDecimal>("valorTotal"));
		clnDataFechamento.setCellValueFactory(new PropertyValueFactory<RelatorioPagamento, String>("dataOs"));
		clnDataVencimento.setCellValueFactory(new PropertyValueFactory<RelatorioPagamento, String>("dataPagamento"));
		clnSituacao.setCellValueFactory(new PropertyValueFactory<RelatorioPagamento, String>("situacao"));

		this.relatorioPagamentoDAO = new RelatorioPagamentoDAO(conexaoLocal);
		ObservableList<RelatorioPagamento> listaAberto = FXCollections.observableArrayList(relatorioPagamentoDAO
				.listarRelatorioPagamentos(cmbBusca, txtPesquisa.getText(), dataInicial, dataFinal));
		tbPagamento.setItems(listaAberto);

		// Formatador BRL
		NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));

		// Chamadas ao novo método
		BigDecimal valorReceber = relatorioPagamentoDAO.somarRelatorioPagamentos(cmbBusca, txtPesquisa.getText(),
				dataInicial, dataFinal, "valor_pendente");
		BigDecimal valorPago = relatorioPagamentoDAO.somarRelatorioPagamentos(cmbBusca, txtPesquisa.getText(),
				dataInicial, dataFinal, "valor_pago");
		BigDecimal valorTotal = relatorioPagamentoDAO.somarRelatorioPagamentos(cmbBusca, txtPesquisa.getText(),
				dataInicial, dataFinal, "valor_total");

		// Atualiza labels com valores formatados
		lblValorReceber.setText(nf.format(valorReceber));
		lblValorPago.setText(nf.format(valorPago));
		lblValorTotal.setText(nf.format(valorTotal));

		

	}

	public void preeencherTabelaDetalhesPagamento() {
		DetalhesPagamentoDAO detalhesPagamentoDAO = new DetalhesPagamentoDAO(conexaoLocal);
		clnDetalhesTipo.setCellValueFactory(new PropertyValueFactory<DetalhesPagamento, String>("tipo"));
		clnDetalhesValor.setCellValueFactory(new PropertyValueFactory<DetalhesPagamento, BigDecimal>("valor"));
		clnDataPagamento.setCellValueFactory(new PropertyValueFactory<DetalhesPagamento, String>("dataFormatada"));
		ObservableList<DetalhesPagamento> listaAberto = FXCollections
				.observableArrayList(detalhesPagamentoDAO.buscarIdPagamento(id_relatorioPagamento));
		tbDetalhesPagamento.setItems(listaAberto);

		txtTotalRecebido.setText(decimal.format(detalhesPagamentoDAO.getTotalRecebido(id_relatorioPagamento)));
		txtTotalReceber.setText(decimal.format(detalhesPagamentoDAO.getTotalPagamentoReceber(id_relatorioPagamento)));
		BigDecimal recebido = detalhesPagamentoDAO.getTotalRecebido(id_relatorioPagamento);
		BigDecimal total = detalhesPagamentoDAO.getTotalPagamento(id_relatorioPagamento, "valor_total");
		// if (detalhesPagamentoDAO.getTotalPagamentoSituacao(id_relatorioPagamento,
		// "PAGO").compareTo(total) == 0) {
		// txtSaldoDevedor.setText("0,0");
		// } else {
		BigDecimal calculo = total.subtract(recebido);
		txtSaldoDevedor.setText(decimal.format(calculo));
		// }
		

	}

	public void receberParcelado() throws SQLException, IOException {
		if (tbPagamento.getSelectionModel().getSelectedItem().getSituacao().equalsIgnoreCase("PAGO")) {
			Alert alerta = new Alert(AlertType.CONFIRMATION);
			alerta.setTitle("Confirmação de Pagamento");
			alerta.setHeaderText("Pagamento TOTAL ja efetuado ! ");
			alerta.showAndWait();
			return;
		} else {
			Alert alerta = new Alert(AlertType.CONFIRMATION);
			alerta.setTitle("Confirmação de Pagamento");
			alerta.setHeaderText("Voc� quer mesmo receber PARCELADO ? ");
			alerta.setContentText("A operação não poder� ser desfeita ! \nVoc� tem certeza?");
			Optional<ButtonType> escolha = alerta.showAndWait();

			if (escolha.get() == ButtonType.OK) {
				Stage stage = new Stage();
				Image image = new Image("/br/com/sistema/icones/W3.png");

				stage.setTitle("Sistema Ordem de Serviço");
				stage.getIcons().add(image);
				URL FXML = this.getClass().getResource("/br/com/sistema/view/TelaPagamentoParcelado.fxml");

				Parent painel = (Parent) FXMLLoader.load(FXML);
				stage.setScene(new Scene(painel));
				stage.initModality(Modality.APPLICATION_MODAL);
				stage.show();
				stage.setResizable(false);
			} else {

			}
		}
	}

	public void receberTotal() throws SQLException {
		if (tbPagamento.getSelectionModel().getSelectedItem().getSituacao().equalsIgnoreCase("PAGO")) {
			Alert alerta = new Alert(AlertType.CONFIRMATION);
			alerta.setTitle("Confirmação de Pagamento");
			alerta.setHeaderText("Pagamento TOTAL já efetuado!");
			alerta.showAndWait();
			return;
		}

		Alert alerta = new Alert(AlertType.CONFIRMATION);
		alerta.setTitle("Confirmação de Pagamento");
		alerta.setHeaderText("Você quer mesmo receber total?");
		alerta.setContentText("A operação não poderá ser desfeita!\nVocê tem certeza?");
		Optional<ButtonType> escolha = alerta.showAndWait();

		if (escolha.isPresent() && escolha.get() == ButtonType.OK) {
			Date data = new Date();
			java.sql.Date dataPagamentoTotal = new java.sql.Date(data.getTime());

			PagamentoDAO pagamentoDAO = new PagamentoDAO(conexaoLocal);
			DetalhesPagamentoDAO detalhesDAO = new DetalhesPagamentoDAO(conexaoLocal);

			// Buscar valores
			BigDecimal total = pagamentoDAO.buscarValor("valor_total", id_relatorioPagamento);
			BigDecimal pendente = pagamentoDAO.buscarValor("valor_pendente", id_relatorioPagamento);

			// Atualizar saldo devedor na tela
			txtSaldoDevedor.setText(decimal.format(pendente));

			// Inserir detalhe de pagamento
			Pagamento pagamento = new Pagamento();
			pagamento.setId(id_relatorioPagamento);

			DetalhesPagamento detalhe = new DetalhesPagamento(null, "PGTO TOTAL", pendente, dataPagamentoTotal, null,
					pagamento);

			boolean inserido = detalhesDAO.inserir(detalhe);
			System.out.println("Detalhe inserido: " + inserido);

			// Atualizar pagamento como quitado
			boolean atualizado = pagamentoDAO.atualizarPagamentoTotal(id_relatorioPagamento, total);
			System.out.println("Pagamento atualizado: " + atualizado);

			if (atualizado) {
				Alert dlg = new Alert(AlertType.INFORMATION);
				dlg.setContentText("Pagamento atualizado com sucesso!");
				dlg.showAndWait();
				preencherTabela();
			}

			
		}
	}

	public Integer idTabela() {
		return id_relatorioPagamento;
	}

	public String valorReceber() {
		String valor = new String(valorReceberCalculo);
		return valor;
	}

	public void imprimeRelatorio() throws JRException {
		ArrayList<RelatorioPagamento> lista = new ArrayList<>();
		String tipo = null, parcelas = null, dataFechamento = null, dataVencimento = null, situacao = null,
				nomeCliente = null;
		Integer os = null;
		Integer id = null;
		BigDecimal valor = null;
		String valorReceber = null;
		String valorTotal = null;
		String saldo = null;
		String valorPago = null;
		Conexao conexao = ConfigBanco.novaConexao();
		this.relatorioPagamentoDAO = new RelatorioPagamentoDAO(conexaoLocal);
		for (RelatorioPagamento relato : relatorioPagamentoDAO.listarRelatorioPagamentos(cmbBuscar.getValue(),
				txtPesquisa.getText(), dataInicial, dataFinal)) {
			System.out.println("data inicial for :" + dataInicial);
			System.out.println("data final for :" + dataFinal);
			id = relato.getId();
			os = relato.getOs();
			tipo = relato.getTipo();
//			parcelas = relato.getParcelas();
//			valor = relato.getValor();
			dataFechamento = relato.getDataOs();
			dataVencimento = relato.getDataPagamento();
			situacao = relato.getSituacao();
			nomeCliente = relato.getNomeCliente();

			RelatorioPagamento rela = new RelatorioPagamento();
//			RelatorioPagamento rela = new RelatorioPagamento(id, tipo, parcelas, valor, dataFechamento, dataVencimento,
//					os, situacao, nomeCliente);
			lista.add(rela);
		}
		

//		this.relatorioPagamentoDAO = Principal.getRelatorioPagamentoDAO();
//		valorReceber = String.valueOf(relatorioPagamentoDAO.getTotalReceber(dataInicial, dataFinal));
//		valorPago = String.valueOf(relatorioPagamentoDAO.getTotalRecebido(dataInicial, dataFinal));
//		valorTotal = String.valueOf(relatorioPagamentoDAO.getValorTotal(dataInicial, dataFinal));
//		

		if (valorReceber.isEmpty() || valorReceber == null || valorReceber.equalsIgnoreCase("null")
				|| valorTotal.isEmpty() || valorTotal == null || valorTotal.equalsIgnoreCase("null")
				|| valorPago.isEmpty() || valorPago == null || valorPago.equalsIgnoreCase("null")) {
			BigDecimal b = new BigDecimal("0.0");
			valorReceber = String.valueOf(b);
			valorPago = String.valueOf(b);
			valorTotal = String.valueOf(b);
			BigDecimal valorTota = new BigDecimal(valorTotal);
			BigDecimal calcula = valorTota.subtract(b);
			saldo = String.valueOf(calcula);
		} else {
			BigDecimal valorTot = new BigDecimal(valorTotal);
			BigDecimal valorRecebe = new BigDecimal(valorReceber);
			BigDecimal calcula = valorTot.subtract(valorRecebe);
			saldo = String.valueOf(calcula);

		}

		RelatorioPagamento re = new RelatorioPagamento();
		lista.add(re);

		Relatorio rel = new Relatorio();
		rel.gerarRelatorioPagamento(lista);
	}

	// ─── Métodos de responsividade das colunas ───────────────────────────────────

	/**
	 * Distribui as colunas do tbPagamento proporcionalmente à largura da tabela.
	 * Cliente=18 | TipoPagamento=18 | Observações=22 | Pago=7 | Pendente=7 |
	 * Total=6 | DataFechamento=9 | DataVencimento=7 | Situação=6 Soma = 100%
	 */
	private void configurarColunasTbPagamento() {
		tbPagamento.setColumnResizePolicy(TableView.UNCONSTRAINED_RESIZE_POLICY);

		double[] percentuais = { 18, 18, 22, 7, 7, 6, 9, 7, 6 };

		List<TableColumn<?, ?>> colunas = Arrays.asList(clnNumeroOs, clnTipo, clnParcelas, clnValorPago,
				clnValorPendente, clnValorTotal, clnDataFechamento, clnDataVencimento, clnSituacao);

		tbPagamento.widthProperty().addListener((obs, oldW, newW) -> {
			double larguraUtil = newW.doubleValue() - 2;
			for (int i = 0; i < colunas.size(); i++) {
				colunas.get(i).setPrefWidth(larguraUtil * percentuais[i] / 100.0);
			}
		});
	}

	/**
	 * Distribui as colunas do tbDetalhesPagamento proporcionalmente à largura da
	 * tabela. Tipo=34 | Valor=33 | DataPagamento=33
	 */
	private void configurarColunasTbDetalhesPagamento() {
		tbDetalhesPagamento.setColumnResizePolicy(TableView.UNCONSTRAINED_RESIZE_POLICY);

		double[] percentuais = { 34, 33, 33 };

		List<TableColumn<?, ?>> colunas = Arrays.asList(clnDetalhesTipo, clnDetalhesValor, clnDataPagamento);

		tbDetalhesPagamento.widthProperty().addListener((obs, oldW, newW) -> {
			double larguraUtil = newW.doubleValue() - 2;
			for (int i = 0; i < colunas.size(); i++) {
				colunas.get(i).setPrefWidth(larguraUtil * percentuais[i] / 100.0);
			}
		});
	}

	public void chamarTela(String tela) throws IOException {
		Stage stage = new Stage();
		Image image = new Image("/br/com/sistema/icones/W3.png");

		stage.getIcons().add(image);
		URL FXML = this.getClass().getResource("/br/com/sistema/view/" + tela + ".fxml");

		Parent painel = (Parent) FXMLLoader.load(FXML);
		stage.setScene(new Scene(painel));
		stage.initModality(Modality.APPLICATION_MODAL);
		stage.show();
		stage.setResizable(false);
	}
}
