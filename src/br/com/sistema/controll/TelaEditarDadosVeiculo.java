package br.com.sistema.controll;

import java.util.ArrayList;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import br.com.sistema.conexao.ConexaoLocal;
import br.com.sistema.filtros.FiltroChassis;
import br.com.sistema.listeners.ListenerParaMaiusculas;
import br.com.sistema.model.Veiculo;
import br.com.sistema.model.dao.VeiculoDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;

public class TelaEditarDadosVeiculo {

	@FXML
	private Button btnCancelar;

	@FXML
	private Button btnConfirmar;

	@FXML
	private Button btnPesquisar;

	@FXML
	private TableView<Veiculo> tbVeiculo;

	@FXML
	private TableColumn<Veiculo, String> clnAno;

	@FXML
	private TableColumn<Veiculo, String> clnMarca;

	@FXML
	private TableColumn<Veiculo, String> clnModelo;

	@FXML
	private TableColumn<Veiculo, String> clnNomeCliente;

	@FXML
	private TableColumn<Veiculo, String> clnPlaca;

	@FXML
	private ComboBox<String> cmbBusca;

	@FXML
	private ComboBox<String> cmbCombustivel;

	@FXML
	private TextField txtAno;

	@FXML
	private TextField txtChassis;

	@FXML
	private TextField txtCor;

	@FXML
	private TextField txtMarca;

	@FXML
	private TextField txtModelo;

	@FXML
	private TextField txtPesquisa;

	@FXML
	private TextField txtPlaca;

	private ConexaoLocal conexaoLocal = Principal.getConexaoLocal();
	private static Integer veiculoId = null;
	private VeiculoDAO veiculoDAO = null;

	public void initialize() {

		comboBoxBuscar();
		comboBoxCombustivel();

		txtPesquisa.textProperty().addListener(new ListenerParaMaiusculas(txtPesquisa));
		txtPlaca.textProperty().addListener(new ListenerParaMaiusculas(txtPlaca));
		txtChassis.addEventFilter(KeyEvent.KEY_TYPED, new FiltroChassis(16));
		txtPlaca.addEventFilter(KeyEvent.KEY_TYPED, new FiltroChassis(7));
		txtModelo.textProperty().addListener(new ListenerParaMaiusculas(txtModelo));

		tbVeiculo.getSelectionModel().selectedItemProperty()
				.addListener((observable, oldValue, newValue) -> selecionarTabela((Veiculo) newValue));

		tbVeiculo.setOnMouseClicked(e -> {
			buscaDadosVeiculo();
		});

		btnConfirmar.setOnAction(e -> {
			confirmar();
		});

		btnPesquisar.setOnAction(e -> {
			pesquisar();
		});

		btnCancelar.setOnAction(e -> {
			cancelar();
		});

		cmbBusca.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					txtPesquisa.requestFocus();

				}

			}
		});

		txtPesquisa.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					pesquisar();

				}

			}
		});

		txtModelo.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					txtMarca.requestFocus();

				}

			}
		});

		txtMarca.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					txtCor.requestFocus();

				}

			}
		});

		txtCor.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					txtPlaca.requestFocus();

				}

			}
		});

		txtPlaca.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					txtAno.requestFocus();

				}

			}
		});

		txtAno.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					txtChassis.requestFocus();

				}

			}
		});

		txtChassis.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					cmbCombustivel.requestFocus();

				}

			}
		});

		cmbCombustivel.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					confirmar();

				}

			}
		});

	}

	private void selecionarTabela(Veiculo v) {
		if (v.getId() != null) {
			veiculoId = v.getId();
		}
	}

	private void pesquisar() {
		String busca = null;
		if (cmbBusca.getValue().isEmpty()) {
			Alert dlg = new Alert(AlertType.INFORMATION);
			dlg.setContentText("Selecione o cambo buscar!");
			dlg.showAndWait();
			ValidationFields.checkEmptyFields(cmbBusca);
			cmbBusca.requestFocus();
		} else {
			busca = cmbBusca.getValue();
			clnAno.setCellValueFactory(new PropertyValueFactory<>("ano"));
			clnMarca.setCellValueFactory(new PropertyValueFactory<>("marca"));
			clnModelo.setCellValueFactory(new PropertyValueFactory<>("modelo"));
			clnNomeCliente.setCellValueFactory(new PropertyValueFactory<>("nomeCliente"));
			clnPlaca.setCellValueFactory(new PropertyValueFactory<>("placa"));

			this.veiculoDAO = new VeiculoDAO(conexaoLocal);
			switch (busca) {
			case "Nome Cliente":
				if (txtPesquisa.getText().isEmpty()) {
					ObservableList<Veiculo> lista = FXCollections
							.observableArrayList(veiculoDAO.buscarPorVeiculo("p.nome"));
					tbVeiculo.setItems(lista);
				} else {
					ObservableList<Veiculo> lista = FXCollections
							.observableArrayList(veiculoDAO.buscarPorVeiculo("p.nome", txtPesquisa.getText()));
					tbVeiculo.setItems(lista);
				}

				

				break;

			case "Modelo":
				if (txtPesquisa.getText().isEmpty()) {
					ObservableList<Veiculo> lista = FXCollections
							.observableArrayList(veiculoDAO.buscarPorVeiculo("v.modelo"));
					tbVeiculo.setItems(lista);
				} else {
					ObservableList<Veiculo> lista = FXCollections
							.observableArrayList(veiculoDAO.buscarPorVeiculo("v.modelo", txtPesquisa.getText()));
					tbVeiculo.setItems(lista);
				}

				

				break;

			case "Marca":
				if (txtPesquisa.getText().isEmpty()) {
					ObservableList<Veiculo> lista = FXCollections
							.observableArrayList(veiculoDAO.buscarPorVeiculo("v.marca"));
					tbVeiculo.setItems(lista);
				} else {
					ObservableList<Veiculo> lista = FXCollections
							.observableArrayList(veiculoDAO.buscarPorVeiculo("v.marca", txtPesquisa.getText()));
					tbVeiculo.setItems(lista);
				}

				

				break;

			case "Placa":
				if (txtPesquisa.getText().isEmpty()) {
					ObservableList<Veiculo> lista = FXCollections
							.observableArrayList(veiculoDAO.buscarPorVeiculo("v.placa"));
					tbVeiculo.setItems(lista);
				} else {
					ObservableList<Veiculo> lista = FXCollections
							.observableArrayList(veiculoDAO.buscarPorVeiculo("v.placa", txtPesquisa.getText()));
					tbVeiculo.setItems(lista);
				}

				

				break;

			case "Todos":
				ObservableList<Veiculo> lista = FXCollections
						.observableArrayList(veiculoDAO.buscarPorVeiculo("p.nome"));
				tbVeiculo.setItems(lista);

				

				break;

			default:
				break;
			}
		}

	}

	private void buscaDadosVeiculo() {
		if (tbVeiculo.getSelectionModel().getSelectedItem() != null) {
			this.veiculoDAO = new VeiculoDAO(conexaoLocal);
			for (Veiculo v : veiculoDAO.buscarPorid(veiculoId)) {
				txtMarca.setText(v.getMarca());
				txtModelo.setText(v.getModelo());
				txtAno.setText(v.getAno());
				txtChassis.setText(v.getChassis());
				txtCor.setText(v.getCor());
				txtPlaca.setText(v.getPlaca());
			}
			
		}

	}

	private void confirmar() {

		String marca = null, modelo = null, cor = null, placa = null, ano = null, chassis = null, combustivel = null;

		if (tbVeiculo.getSelectionModel().getSelectedItem() == null) {
			ValidationFields.checkEmptyFields(txtModelo);
			Alert dlg = new Alert(AlertType.WARNING);
			dlg.setContentText("Selecione na tabela o veiculo que deseja editar!");
			dlg.showAndWait();
			txtModelo.requestFocus();
			return;
		}

		if (txtModelo.getText().isEmpty()) {
			ValidationFields.checkEmptyFields(txtModelo);
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Preencha o campo MODELO!");
			dlg.showAndWait();
			txtModelo.requestFocus();
			return;
		} else {
			modelo = txtModelo.getText();
		}

		if (txtMarca.getText() == null) {
			marca = new String("");
		} else {
			marca = txtMarca.getText();
		}

		if (txtCor.getText() == null) {
			cor = new String("");
		} else {
			cor = txtCor.getText();
		}
		if (txtPlaca.getText().isEmpty()) {
			ValidationFields.checkEmptyFields(txtPlaca);
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Preencha o campo PLACA!");
			dlg.showAndWait();
			txtPlaca.requestFocus();
			return;
		} else {

			if (validaPlaca(txtPlaca.getText())) {

				placa = txtPlaca.getText();
			} else {
				Alert dlg = new Alert(AlertType.ERROR);
				dlg.setContentText("Placa digitada não e válida!\nDigite no formato AAA-0000 ou AAA1B00!");
				dlg.showAndWait();
				txtPlaca.requestFocus();
				return;
			}

		}

		if (txtAno.getText() == null) {
			ano = new String("");
		} else {
			ano = txtAno.getText();
		}

		if (txtChassis.getText() == null) {
			chassis = new String("");
		} else {
			chassis = txtChassis.getText();
		}

		if (cmbCombustivel.getValue() == null) {
			combustivel = new String("");
		} else {

			combustivel = cmbCombustivel.getValue().toString();
		}

		Veiculo veiculo = new Veiculo(veiculoId, marca, modelo, cor, placa, ano, null, chassis, combustivel, null,
				null);

		if (txtPlaca.getText() != null && txtModelo.getText() != null) {
			ButtonType sim = new ButtonType("SIM", ButtonBar.ButtonData.YES);
			ButtonType nao = new ButtonType("NÃO", ButtonBar.ButtonData.NO);
			Alert alert = new Alert(AlertType.INFORMATION, "Deseja realmente editar os dados do Veiculo ?", sim, nao);

			Optional<ButtonType> result = alert.showAndWait();

			if (result.get().equals(sim)) {
				this.veiculoDAO = new VeiculoDAO(conexaoLocal);
				boolean sucesso = veiculoDAO.atualizar(veiculo);
				
				if (sucesso) {
					Alert dlg = new Alert(AlertType.INFORMATION);
					dlg.setContentText("Dados atualizados com sucesso!");
					dlg.showAndWait();
					voltarTela();
				}
			}

		}

	}

	private void voltarTela() {
		Stage stage = (Stage) btnCancelar.getScene().getWindow();
		stage.close();
	}

	private void cancelar() {
		Alert alerta = new Alert(AlertType.CONFIRMATION);
		alerta.setTitle("Confirmação de Cancelamento");
		alerta.setHeaderText("Voc� quer mesmo cancelar ? ");
		alerta.setContentText("Todos os dados preenchidos serão perdidos \nVoc� tem certeza?");
		Optional<ButtonType> escolha = alerta.showAndWait();

		if (escolha.get() == ButtonType.OK) {
			Stage stage = (Stage) btnCancelar.getScene().getWindow();
			stage.close();
		} else {

		}
	}

	@FXML
	private void formatarAno() {
		TextFieldFormatter tff = new TextFieldFormatter();
		tff.setMask("##/##");
		tff.setCaracteresValidos("0987654321");
		tff.setTf(txtAno);
		tff.formatter();
	}

	private boolean validaPlaca(String placa) {
		boolean result = false;

		Pattern pattern = Pattern.compile("[A-Z]{3}[0-9]{1}[A-Z]{1}[0-9]{2}|[A-Z]{3}\\-[0-9]{4}");
		Matcher mat = pattern.matcher(placa);
		if (!mat.matches()) {
			result = false;
		} else {
			result = true;

		}
		return result;

	}

	private void comboBoxBuscar() {
		String nome = new String("Nome Cliente");
		String modelo = new String("Modelo");
		String marca = new String("Marca");
		String placa = new String("Placa");
		String todos = new String("Todos");

		ArrayList<String> lista = new ArrayList<>();
		lista.add(nome);
		lista.add(modelo);
		lista.add(marca);
		lista.add(placa);
		lista.add(todos);

		cmbBusca.getItems().addAll(lista);
	}

	private void comboBoxCombustivel() {
		String alcool = new String("Alcool");
		String gasolina = new String("Gasolina");
		String diesel = new String("Diesel");
		String flex = new String("Flex (Alcool/Gasolina)");

		ArrayList<String> listaCombustivel = new ArrayList<>();

		listaCombustivel.add(alcool);
		listaCombustivel.add(gasolina);
		listaCombustivel.add(flex);
		listaCombustivel.add(diesel);

		cmbCombustivel.getItems().addAll(listaCombustivel);
	}

}
