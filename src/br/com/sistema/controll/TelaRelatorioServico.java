package br.com.sistema.controll;

import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Optional;

import br.com.sistema.conexao.ConexaoLocal;
import br.com.sistema.model.Funcionario;
import br.com.sistema.model.Relatorio;
import br.com.sistema.model.RelatorioServico;
import br.com.sistema.model.dao.FuncionarioDAO;
import br.com.sistema.model.dao.RelatorioServicoDAO;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.stage.Stage;
import net.sf.jasperreports.engine.JRException;

public class TelaRelatorioServico {

	@FXML
	private DatePicker txtDataInicial;

	@FXML
	private DatePicker txtDataFinal;

	@FXML
	private Button btnCancelar;

	@FXML
	private Button btnConfirmar;

	@FXML
	private ComboBox<Funcionario> cmbFuncionario;

	private ConexaoLocal conexaoLocal = Principal.getConexaoLocal();
	private RelatorioServicoDAO relatorioServicoDAO = null;
	private FuncionarioDAO funcionarioDAO = null;

	private DecimalFormat decimal = new DecimalFormat("###,###,###,##0.00");

	public void initialize() {

		carregaComboBoxVendedor();

		txtDataInicial.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				if (event.getCode() == KeyCode.ENTER) {
					txtDataFinal.requestFocus();
					return;
				}

			}
		});

		txtDataFinal.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				if (event.getCode() == KeyCode.ENTER) {
					try {
						confirmar();
					} catch (JRException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					return;
				}

			}
		});

		btnCancelar.setOnAction(e -> {
			cancelar();
		});

		btnConfirmar.setOnAction(e -> {
			try {
				confirmar();
			} catch (JRException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		});

	}

	public void confirmar() throws JRException {
		String funcionario = null, servico = null, valor_servico = null, numero_os = null, data_entrada = null,
				data_prometida = null, valor_total = null, data_inicio = null, data_final = null;
		String cmb_funcionario = null, nomeVeiculo = null, placaVeiculo = null;

		Date dataInicial = null;
		Date dataFinal = null;
		ArrayList<RelatorioServico> lista = new ArrayList<>();
		SimpleDateFormat formata = new SimpleDateFormat("dd/MM/yyyy");

		if (txtDataInicial.getValue() == null) {
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Selecione a Data Inicial !");
			dlg.showAndWait();
			txtDataInicial.requestFocus();
			return;
		} else {
			dataInicial = java.sql.Date.valueOf(txtDataInicial.getValue());
		}

		if (txtDataFinal.getValue() == null) {
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Selecione a Data Final !");
			dlg.showAndWait();
			txtDataFinal.requestFocus();
			return;
		} else {
			dataFinal = java.sql.Date.valueOf(txtDataFinal.getValue());
		}

		if (cmbFuncionario.getValue() == null) {
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Selecione o Funcionario !");
			dlg.showAndWait();
			cmbFuncionario.requestFocus();
			return;
		} else {
			cmb_funcionario = cmbFuncionario.getValue().toString();
		}

		if (dataInicial != null && dataFinal != null && cmbFuncionario.getValue() != null) {
			this.relatorioServicoDAO = new RelatorioServicoDAO(conexaoLocal);
			for (RelatorioServico servicos : relatorioServicoDAO.listaRelatorioServico(dataInicial, dataFinal,
					cmb_funcionario)) {
				funcionario = servicos.getFuncionario();
				servico = servicos.getServico();
				valor_servico = servicos.getValor_servico();
				numero_os = servicos.getNumero_os();
				data_entrada = servicos.getData_entrada();
				data_prometida = servicos.getData_prometida();
				nomeVeiculo = servicos.getNomeVeiculo();
				placaVeiculo = servicos.getPlacaVeiculo();

				valor_total = decimal
						.format(relatorioServicoDAO.getValorTotalServico(dataInicial, dataFinal, cmb_funcionario));
				data_inicio = formata.format(dataInicial);
				data_final = formata.format(dataFinal);

				RelatorioServico re = new RelatorioServico(funcionario, servico, valor_servico, numero_os, data_entrada,
						data_prometida, nomeVeiculo, placaVeiculo, valor_total, data_inicio, data_final);
				lista.add(re);
			}
			
			if(lista.isEmpty()) {
				valor_total = decimal
						.format(relatorioServicoDAO.getValorTotalServico(dataInicial, dataFinal, cmb_funcionario));
				data_inicio = formata.format(dataInicial);
				data_final = formata.format(dataFinal);
				RelatorioServico re = new RelatorioServico("----", "----", "----", "----", "----",
						"----", "----", "----", valor_total, data_inicio, data_final);
				lista.add(re);
			}

			

			Relatorio relatorioImprimir = new Relatorio();
			relatorioImprimir.gerarRelatorioFechamentoServico(lista);
			voltarTela();
		}

	}

	public void cancelar() {
		Alert alerta = new Alert(AlertType.CONFIRMATION);
		alerta.setTitle("Confirmação de Cancelamento!");
		alerta.setHeaderText("Voc� quer mesmo Cancelar ? ");
		alerta.setContentText("Todos os dados preenchidos serão perdidos \nVoc� tem certeza?");
		Optional<ButtonType> escolha = alerta.showAndWait();
		if (escolha.get() == ButtonType.OK) {
			Stage stage = (Stage) btnCancelar.getScene().getWindow();
			stage.close();
		} else {

		}
	}

	public void voltarTela() {
		Stage stage = (Stage) btnCancelar.getScene().getWindow();
		stage.close();
	}

	public void carregaComboBoxVendedor() {
		this.funcionarioDAO = new FuncionarioDAO(conexaoLocal);
		cmbFuncionario.getItems().addAll(funcionarioDAO.listarTodosFuncionarios());
		cmbFuncionario.toString();
		

	}

}
