package br.com.sistema.controll;

import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Optional;

import br.com.sistema.conexao.ConexaoLocal;
import br.com.sistema.filtros.FiltroFlutuante;
import br.com.sistema.filtros.FiltroInteiro;
import br.com.sistema.listeners.ListenerValorMinMax;
import br.com.sistema.model.Comissoes;
import br.com.sistema.model.Funcionario;
import br.com.sistema.model.dao.ComissoesDAO;
import br.com.sistema.model.dao.FuncionarioDAO;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;

public class TelaNovoPagamentoFuncionario {

	@FXML
	private ComboBox<Funcionario> cmbFuncionario;

	@FXML
	private TextField txtData;

	@FXML
	private TextField txtValorServico;

	@FXML
	private TextField txtSalario;

	@FXML
	private TextField txtComissao;

	@FXML
	private Button btnConfirmar;

	@FXML
	private Button btnCancelar;

	private ConexaoLocal conexaoLocal = Principal.getConexaoLocal();

	private FuncionarioDAO funcionarioDAO;
	private SimpleDateFormat dataFormatada;
	private ComissoesDAO comissoesDAO;
	private static BigDecimal valorTotalPagamento = null, salario = null, valorServico = null;
	private static Integer porcentagem;

	public void initialize() {

		Date data = new Date();
		dataFormatada = new SimpleDateFormat("dd/MM/yyyy");
		txtData.setText(dataFormatada.format(data));
		txtData.setEditable(false);

		carregaComboBoxVendedor();
		txtSalario.addEventFilter(KeyEvent.KEY_TYPED, new FiltroFlutuante(20, false));
		txtSalario.focusedProperty().addListener(new ListenerValorMinMax(txtSalario, 0, 100000));

		txtValorServico.addEventFilter(KeyEvent.KEY_TYPED, new FiltroFlutuante(20, false));
		txtValorServico.focusedProperty().addListener(new ListenerValorMinMax(txtValorServico, 0, 100000));

		txtComissao.addEventFilter(KeyEvent.KEY_TYPED, new FiltroInteiro(5));

		cmbFuncionario.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					txtValorServico.requestFocus();
				}

			}
		});

		txtValorServico.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					txtSalario.requestFocus();
				}

			}
		});

		txtSalario.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					txtComissao.requestFocus();
				}

			}
		});

		txtComissao.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					try {
						confirmar();
					} catch (SQLException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}

			}
		});

		btnCancelar.setOnAction(e -> {
			cancelar();
		});

		btnConfirmar.setOnAction(e -> {
			try {
				confirmar();
			} catch (SQLException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}

		});

	}

	public void confirmar() throws SQLException {
		String nomeFuncionario = null;
		Date data = new Date();
		Date dataSql = new java.sql.Date(data.getTime());

		if (cmbFuncionario.getValue() == null) {
			ValidationFields.checkEmptyFields(cmbFuncionario);
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Selecione o Funcionario!");
			cmbFuncionario.requestFocus();
			dlg.showAndWait();
			return;
		} else {
			nomeFuncionario = cmbFuncionario.getValue().toString();
		}

		if (txtValorServico.getText().isEmpty()) {
			ValidationFields.checkEmptyFields(txtValorServico);
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Preencha com o Valor Total do Serviço!");
			txtValorServico.requestFocus();
			dlg.showAndWait();
			return;
		} else {
			valorServico = new BigDecimal(txtValorServico.getText().replace(".", "").replaceAll(",", "."));
		}

		if (txtSalario.getText().isEmpty()) {
			ValidationFields.checkEmptyFields(txtSalario);
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Preencha com o Valor do Salario do Funcionario!");
			txtSalario.requestFocus();
			dlg.showAndWait();
			return;
		} else {
			salario = new BigDecimal(txtSalario.getText().replace(".", "").replaceAll(",", "."));
		}

		if (txtComissao.getText().isEmpty()) {
			ValidationFields.checkEmptyFields(txtComissao);
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Preencha com o Valor da Comissão!");
			txtComissao.requestFocus();
			dlg.showAndWait();
			return;
		} else {
			porcentagem = Integer.valueOf(txtComissao.getText());
			BigDecimal por = new BigDecimal(porcentagem);
			BigDecimal calcula = valorServico.multiply(por);
			BigDecimal calculaPorcentagem = calcula.divide(new BigDecimal(100));
			BigDecimal soma = salario.add(calculaPorcentagem);
			valorTotalPagamento = soma;

		}

		Comissoes c = new Comissoes(null, nomeFuncionario, dataSql, valorServico, salario, valorTotalPagamento,
				porcentagem);

		if (cmbFuncionario.getValue() != null && txtValorServico.getText() != null && txtSalario.getText() != null
				&& txtComissao.getText() != null) {

			Alert alerta = new Alert(AlertType.CONFIRMATION);
			alerta.setTitle("Confirmação de INCLUSÃO");
			alerta.setHeaderText("Voc� quer mesmo gerar um novo PAGAMENTO ? ");
			Optional<ButtonType> escolha = alerta.showAndWait();

			if (escolha.get() == ButtonType.OK) {
				this.comissoesDAO = new ComissoesDAO(conexaoLocal);
				boolean sucessos = comissoesDAO.inserir(c);
				System.out.println("incluisao de pagamento :" + sucessos);

				voltarTela();

			} else {
				Alert alert = new Alert(AlertType.ERROR);
				alert.setTitle("Confirmação de INCLUSÃO");
				alert.setHeaderText("Erro ao cadastrar um novo Pagamento! ");
			}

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

	public boolean validaPagamento(String nome, java.util.Date data) throws SQLException {
		boolean result = false;
		String sql = "SELECT * FROM comissoes WHERE data_pagamento BETWEEN '" + data + "' AND nome = ? ";

		PreparedStatement cmd = conexaoLocal.getConexao().prepareStatement(sql);
		cmd.setString(1, nome);
		ResultSet rs = cmd.executeQuery();
		if (rs.next()) {
			result = true;

		}

		return result;

	}

}
