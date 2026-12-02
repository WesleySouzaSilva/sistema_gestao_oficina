package br.com.sistema.controll;

import java.math.BigDecimal;
import java.util.Date;
import java.util.Locale;
import java.util.Optional;

import br.com.sistema.conexao.ConexaoLocal;
import br.com.sistema.filtros.FiltroFlutuante;
import br.com.sistema.listeners.ListenerValorMinMax;
import br.com.sistema.model.OrdemServico;
import br.com.sistema.model.OrdemServicoGenerica;
import br.com.sistema.model.Pagamento;
import br.com.sistema.model.dao.OrdemServicoDAO;
import br.com.sistema.model.dao.OrdemServicoGenericaDAO;
import br.com.sistema.model.dao.PagamentoDAO;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TextInputDialog;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;

public class TelaPagamento {

	@FXML
	private Label lblNomeCliente;

	@FXML
	private Label lblCpfCnpj;

	@FXML
	private Label lblModeloVeiculo;

	@FXML
	private Label lblPlacaVeiculo;

	@FXML
	private Label lblnumeroOs;

	@FXML
	private Button btnConfirmar;

	@FXML
	private ComboBox<String> cmbTipo;

	@FXML
	private TextField lblValorTotal;

	@FXML
	private TextField txtObservacoes;

	private ConexaoLocal conexaoLocal = Principal.getConexaoLocal();
	private PagamentoDAO pagamentoDAO = null;
	private OrdemServicoGenericaDAO osDAO = null;
	private OrdemServicoDAO ordemServicoDAO = null;
	private TelaHome tela;
	private String situacao = null;
	private static BigDecimal valorStatic = null;

	public void initialize() {
		tela = new TelaHome();
		valorStatic = tela.valorTotal();
		lblValorTotal.setText(String.valueOf(tela.valorTotal()));

		listarOs();
		carregaComboBoxTipo();

		lblValorTotal.addEventFilter(KeyEvent.KEY_TYPED, new FiltroFlutuante(7, false));
		lblValorTotal.focusedProperty().addListener(new ListenerValorMinMax(lblValorTotal, 0, 100000));

		btnConfirmar.setOnAction(e -> {
			confirmar();
		});

		cmbTipo.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				if (cmbTipo.getValue() != null) {
					if (event.getCode() == KeyCode.ENTER) {
						txtObservacoes.requestFocus();
						return;
					}
				}

			}
		});

		txtObservacoes.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				if (event.getCode() == KeyCode.ENTER) {
					lblValorTotal.requestFocus();
					return;
				}

			}
		});

		lblValorTotal.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				if (event.getCode() == KeyCode.ENTER) {
					confirmar();
					return;
				}

			}
		});

	}

	public void confirmar() {
		Date dataAtual = new Date();
		String tipo = null;
		String observacoes = null;
		Date dataPagamento = null;
		BigDecimal valorTotal = null, valorPago = null, valorPendente = null;

		if (cmbTipo.getValue() == null) {
			ValidationFields.checkEmptyFields(cmbTipo);
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Selecione o Tipo de Pagamento !!!");
			cmbTipo.requestFocus();
			dlg.showAndWait();
			return;
		} else {
			tipo = cmbTipo.getValue().toString();
		}

		

		if (lblValorTotal.getText() == null || lblValorTotal.getText().isEmpty()) {
			// Cliente deve digitar o valor
			TextInputDialog inputDialog = new TextInputDialog();
			inputDialog.setTitle("Valor Total");
			inputDialog.setHeaderText("Digite o valor total do pagamento:");
			Optional<String> resultado = inputDialog.showAndWait();

			if (resultado.isPresent() && !resultado.get().isEmpty()) {
				valorTotal = new BigDecimal(resultado.get().replace(",", "."));
			} else {
				Alert dlg = new Alert(AlertType.ERROR);
				dlg.setContentText("Valor Total não pode ser vazio!");
				dlg.showAndWait();
				return;
			}
		} else {
			valorTotal = new BigDecimal(lblValorTotal.getText().replace(",", "."));

			// Verifica se valor é diferente do valorStatic
			if (valorStatic != null && valorTotal.compareTo(valorStatic) != 0) {
				Alert confirmacao = new Alert(AlertType.CONFIRMATION);
				confirmacao.setTitle("Confirmação de Valor");
				confirmacao.setHeaderText("O valor informado é diferente do valor original (" + valorStatic
						+ ").\nDeseja manter o valor alterado?");
				Optional<ButtonType> escolha = confirmacao.showAndWait();

				if (escolha.isPresent() && escolha.get() == ButtonType.NO) {
					// Restaura o valor original
					valorTotal = valorStatic;
					lblValorTotal.setText(valorStatic.toString());
				}
			}
		}

		if (tipo.equalsIgnoreCase("CARTEIRA") || tipo.equalsIgnoreCase("BOLETO") || tipo.equalsIgnoreCase("CHEQUE")) {
			situacao = "PENDENTE";
			valorPendente = valorTotal;
			valorPago = BigDecimal.ZERO;
		} else {
			situacao = "PAGO";
			dataPagamento = new java.sql.Date(dataAtual.getTime());
			valorPago = valorTotal;
			valorPendente = BigDecimal.ZERO;
		}
		
		observacoes = txtObservacoes.getText();

		if (observacoes == null) {
		    observacoes = "";
		}
		
		System.out.println("================================");
		System.out.println("OBSERVAÇÃO DIGITADA: [" + txtObservacoes.getText() + "]");
		System.out.println("OBSERVAÇÃO NO OBJETO: [" + observacoes + "]");
		System.out.println("================================");

		Date data = new java.sql.Date(dataAtual.getTime());
		System.out.println("data sistema pagamento : " + data);

		TelaHome tela = new TelaHome();
		OrdemServico os = new OrdemServico(tela.tblListaId(), null, null, "Fechada", null, data, null, null, null, null,
				null);

		Pagamento pagamento = new Pagamento(null, tipo, "SERVICO", observacoes, valorPago, valorPendente, valorTotal,
				os, data, dataPagamento, situacao);

		ButtonType sim = new ButtonType("SIM", ButtonBar.ButtonData.YES);
		ButtonType nao = new ButtonType("NÃO", ButtonBar.ButtonData.NO);
		Alert alert = new Alert(AlertType.INFORMATION, "Deseja realmente salvar os dados do Pagamento ?", sim, nao);

		Optional<ButtonType> result = alert.showAndWait();

		if (result.get().equals(sim)) {
			this.pagamentoDAO = new PagamentoDAO(conexaoLocal);
			boolean sus = pagamentoDAO.inserir(pagamento);
			if (sus) {
				this.ordemServicoDAO = new OrdemServicoDAO(conexaoLocal);
				boolean sucessos = ordemServicoDAO.atualizarAprovado(os);
				System.out.println("sucesso atualizar status os : " + sucessos);
				Alert aler = new Alert(AlertType.CONFIRMATION);
				aler.setTitle("Confirmacao de PAGAMENTO");
				aler.setHeaderText("Pagamento salvo com sucesso! ");
				aler.showAndWait();
				acaoSair();
			}

		}

	}

	public void listarOs() {
		TelaHome tela = new TelaHome();
		this.osDAO = new OrdemServicoGenericaDAO(conexaoLocal);
		for (OrdemServicoGenerica ser : osDAO.buscaIdOs(tela.tblListaId())) {
			lblnumeroOs.setText(String.valueOf(ser.getId()));
			lblNomeCliente.setText(ser.getPessoa().getNome());
			lblCpfCnpj.setText(ser.getPessoa().getCpfcnpj());
			lblModeloVeiculo.setText(ser.getVeiculo().getModelo());
			lblPlacaVeiculo.setText(ser.getVeiculo().getPlaca());
		}
		
	}

	public void acaoSair() {

		Stage stage = (Stage) btnConfirmar.getScene().getWindow();
		stage.close();
	}

	public void carregaComboBoxTipo() {
		cmbTipo.getItems().clear();
		cmbTipo.getItems().addAll("DINHEIRO", "BOLETO", "CARTAO DE CREDITO", "CARTAO DE DEBITO", "CHEQUE",
				"TRANSFERENCIA BANCARIA", "PIX", "CARTEIRA");
	}

	public BigDecimal casasDecimais(int casas, BigDecimal valor) {
		String quantCasas = "%." + casas + "f", textoValor = "0";
		try {
			textoValor = String.format(Locale.getDefault(), quantCasas, valor);
		} catch (java.lang.IllegalArgumentException e) {
			// Quando os digitos com 2 casas decimais forem Zeros, exemplo: 0.000001233888.
			// Nao existe valor 0,00 , logo entra na java.lang.IllegalArgumentException.
			if (e.getMessage().equals("Digits < 0"))
				textoValor = "0";
			System.out.println(e.getMessage());
		}
		return new BigDecimal(textoValor.replace(",", "."));
	}
	
	

}
