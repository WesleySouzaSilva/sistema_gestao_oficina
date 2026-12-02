package br.com.sistema.controll;

import java.util.ArrayList;
import java.util.Date;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import br.com.sistema.conexao.ConexaoLocal;
import br.com.sistema.filtros.FiltroFone;
import br.com.sistema.filtros.FiltroInteiro;
import br.com.sistema.filtros.FiltroLetras;
import br.com.sistema.listeners.ListenerFormatarFone;
import br.com.sistema.listeners.ListenerParaMaiusculas;
import br.com.sistema.model.Agenda;
import br.com.sistema.model.Funcionario;
import br.com.sistema.model.dao.AgendaDAO;
import br.com.sistema.model.dao.FuncionarioDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;

public class TelaAdicionarAgenda {

	@FXML
	private TextField txtNome;

	@FXML
	private TextField txtTelefone;

	@FXML
	private TextField txtVeiculo;

	@FXML
	private TextField txtPlaca;

	@FXML
	private TextField txtServico;

	@FXML
	private ComboBox<String> cmbPeriodo;

	@FXML
	private ComboBox<Funcionario> cmbFuncionario;

	@FXML
	private DatePicker txtData;

	@FXML
	private Button btnConfirmar;

	@FXML
	private Button btnCancelar;

	private ConexaoLocal conexaoLocal = Principal.getConexaoLocal();
	private AgendaDAO agendaDAO = null;
	private FuncionarioDAO funcionarioDAO = null;

	public void initialize() {

		cmbFuncionario();
		cmbPeriodo();

		btnConfirmar.setOnAction(e -> {
			adicionar();
		});

		btnCancelar.setOnAction(e -> {
			cancelar();
		});

		txtNome.textProperty().addListener(new ListenerParaMaiusculas(txtNome));
		txtNome.addEventFilter(KeyEvent.KEY_TYPED, new FiltroLetras());
		txtTelefone.addEventFilter(KeyEvent.KEY_TYPED, new FiltroFone());
		txtTelefone.focusedProperty().addListener(new ListenerFormatarFone(txtTelefone));

		txtVeiculo.textProperty().addListener(new ListenerParaMaiusculas(txtVeiculo));
		txtVeiculo.addEventFilter(KeyEvent.KEY_TYPED, new FiltroLetras());

		txtPlaca.textProperty().addListener(new ListenerParaMaiusculas(txtPlaca));

		txtServico.textProperty().addListener(new ListenerParaMaiusculas(txtServico));
		txtData.addEventFilter(KeyEvent.KEY_TYPED, new FiltroInteiro(8));

		txtNome.setOnKeyPressed(new EventHandler<KeyEvent>() {
			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					txtTelefone.requestFocus();
					return;
				}
			}
		});

		txtTelefone.setOnKeyPressed(new EventHandler<KeyEvent>() {
			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					txtVeiculo.requestFocus();
					return;
				}
			}
		});

		txtVeiculo.setOnKeyPressed(new EventHandler<KeyEvent>() {
			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					txtPlaca.requestFocus();
					return;
				}
			}
		});

		txtPlaca.setOnKeyPressed(new EventHandler<KeyEvent>() {
			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					txtServico.requestFocus();
					return;
				}
			}
		});

		txtServico.setOnKeyPressed(new EventHandler<KeyEvent>() {
			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					cmbPeriodo.requestFocus();
					return;
				}
			}
		});

		cmbPeriodo.setOnKeyPressed(new EventHandler<KeyEvent>() {
			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					cmbFuncionario.requestFocus();
					return;
				}
			}
		});

		cmbFuncionario.setOnKeyPressed(new EventHandler<KeyEvent>() {
			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					txtData.requestFocus();
					return;
				}
			}
		});

		txtData.setOnKeyPressed(new EventHandler<KeyEvent>() {
			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					adicionar();
					return;
				}
			}
		});
	}

	private void adicionar() {

		String nome = null, telefone = null, veiculo = null, placa = null, servico = null, periodo = null,
				funcionario = null;
		Date data = null;

		if (txtNome.getText() == null || txtNome.getText().isEmpty()) {
			ValidationFields.checkEmptyFields(txtNome);
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Inform o nome do Cliente !");
			txtNome.requestFocus();
			dlg.showAndWait();
			return;
		} else {
			nome = txtNome.getText();
		}

		if (txtTelefone.getText() == null || txtTelefone.getText().isEmpty()) {
			ValidationFields.checkEmptyFields(txtTelefone);
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Informe o telefone do Cliente !");
			txtTelefone.requestFocus();
			dlg.showAndWait();
			return;
		} else {
			telefone = txtTelefone.getText();
		}

		if (txtVeiculo.getText() == null || txtVeiculo.getText().isEmpty()) {
			ValidationFields.checkEmptyFields(txtVeiculo);
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Informe o modelo do Veiculo !");
			txtVeiculo.requestFocus();
			dlg.showAndWait();
			return;
		} else {
			veiculo = txtVeiculo.getText();
		}
		if (txtPlaca.getText() == null || txtPlaca.getText().isEmpty()) {
			ValidationFields.checkEmptyFields(txtPlaca);
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Informe o placa do Veiculo !");
			txtPlaca.requestFocus();
			dlg.showAndWait();
			return;
		} else {
			boolean valida = true;
			String validar = txtPlaca.getText();
			System.out.println("validar placa : " + validar);

			if (validaPlaca(validar) == valida) {

			} else {
				Alert dlg = new Alert(AlertType.ERROR);
				dlg.setContentText("Placa digitada não e válida!!!");
				dlg.showAndWait();
				txtPlaca.requestFocus();
				return;
			}

			placa = txtPlaca.getText();
		}

		if (txtServico.getText() == null || txtServico.getText().isEmpty()) {
			ValidationFields.checkEmptyFields(txtServico);
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Informe o tipo de Serviço !");
			txtServico.requestFocus();
			dlg.showAndWait();
			return;
		} else {
			servico = txtServico.getText();
		}

		if (cmbPeriodo.getValue() == null) {
			ValidationFields.checkEmptyFields(cmbPeriodo);
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Informe o Periodo !");
			cmbPeriodo.requestFocus();
			dlg.showAndWait();
			return;
		} else {
			periodo = cmbPeriodo.getValue().toString();
		}

		if (cmbFuncionario.getValue() == null) {
			ValidationFields.checkEmptyFields(cmbFuncionario);
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Informe o Funcionario responsavel !");
			cmbFuncionario.requestFocus();
			dlg.showAndWait();
			return;
		} else {
			funcionario = cmbFuncionario.getValue().toString();
		}

		if (txtData.getValue() == null) {
			ValidationFields.checkEmptyFields(txtData);
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Informe o Data Agendada !");
			txtData.requestFocus();
			dlg.showAndWait();
			return;
		} else {
			Date dataHoje = new Date();
			Date validarData = java.sql.Date.valueOf(txtData.getValue());
			if (validarData.getTime() < dataHoje.getTime()) {
				Alert dlg = new Alert(AlertType.ERROR);
				dlg.setContentText("A data não pode ser inferior a Data Atual !");
				dlg.showAndWait();
				return;
			} else {
				data = java.sql.Date.valueOf(txtData.getValue());
			}
		}

		if (txtNome.getText() != null && txtTelefone.getText() != null && txtVeiculo.getText() != null
				&& txtPlaca.getText() != null && txtServico.getText() != null && cmbPeriodo.getValue() != null
				&& cmbFuncionario.getValue() != null && txtData.getValue() != null) {

			Agenda agenda = new Agenda(null, nome, telefone, veiculo, placa, servico, periodo, funcionario, data, null);

			boolean sucesso = true;

			if (sucesso) {

				this.agendaDAO = new AgendaDAO(conexaoLocal);
				Alert alerta = new Alert(AlertType.CONFIRMATION);
				alerta.setTitle("Confirmação de INCLUSÃO");
				alerta.setHeaderText("Voc� quer mesmo Agendar um Novo Serviço? ");
				Optional<ButtonType> escolha = alerta.showAndWait();

				if (escolha.get() == ButtonType.OK) {
					boolean sus = agendaDAO.inserir(agenda);
					System.out.println("boolean inserir : " + sus);
					Alert alert = new Alert(AlertType.CONFIRMATION);
					alert.setTitle("Confirmação de AGENDAMENTO");
					alert.setHeaderText("Agendamento salvo com sucesso! ");
					alert.showAndWait();
					acaoSair();
					

				}

			} else {
				Alert alert = new Alert(AlertType.ERROR);
				alert.setTitle("Confirmação de INCLUSÃO");
				alert.setHeaderText("Erro ao agendar um novo Cliente! ");

			}
			
		}

	}

	private void cancelar() {
		Stage stage = null;
		Alert alerta = new Alert(AlertType.CONFIRMATION);
		alerta.setTitle("Confirmação de Cancelamento");
		alerta.setHeaderText("Voc� quer mesmo cancelar ? ");
		alerta.setContentText("Todos os dados preenchidos serão perdidos \nVoc� tem certeza?");
		Optional<ButtonType> escolha = alerta.showAndWait();

		if (escolha.get() == ButtonType.OK) {
			stage = (Stage) btnCancelar.getScene().getWindow();
			stage.close();
		} else {

		}
	}

	private void acaoSair() {
		Stage stage = null;
		stage = (Stage) btnCancelar.getScene().getWindow();
		stage.close();
	}

	private void cmbFuncionario() {
		this.funcionarioDAO = new FuncionarioDAO(conexaoLocal);
		cmbFuncionario.getItems().addAll(funcionarioDAO.listarTodos());
		
	}

	private void cmbPeriodo() {
		ArrayList<String> lista = new ArrayList<>();
		ObservableList<String> observa = null;
		String manha = new String("MANHA");
		String tarde = new String("TARDE");
		lista.add(manha);
		lista.add(tarde);

		observa = FXCollections.observableArrayList(lista);
		cmbPeriodo.setItems(observa);
	}

	public boolean validaPlaca(String placa) {
		boolean result = false;

		Pattern pattern = Pattern.compile("[A-Z]{3}-\\d{4}");
		Matcher mat = pattern.matcher(placa);
		if (!mat.matches()) {
			result = false;
		} else {
			result = true;

		}
		return result;

	}
}
