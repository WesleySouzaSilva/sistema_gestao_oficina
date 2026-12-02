package br.com.sistema.controll;

import java.util.ArrayList;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import br.com.sistema.conexao.ConexaoLocal;
import br.com.sistema.filtros.FiltroChassis;
import br.com.sistema.filtros.FiltroInteiro;
import br.com.sistema.listeners.ListenerParaMaiusculas;
import br.com.sistema.model.Pessoa;
import br.com.sistema.model.Veiculo;
import br.com.sistema.model.dao.PessoaDAO;
import br.com.sistema.model.dao.VeiculoDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;

public class TelaCadastroVeiculo {

	@FXML
	private TextField txtBusca;

	@FXML
	private TableView<Pessoa> tblClientes;

	@FXML
	private TableColumn<Pessoa, String> clnNome;

	@FXML
	private TableColumn<Pessoa, String> clnCpfCnpj;

	@FXML
	private Button btnPesquisar;

	@FXML
	private ComboBox<String> cmbBusca;

	@FXML
	private TextField txtProprietario;

	@FXML
	private TextField txtPlaca;

	@FXML
	private ComboBox<String> cmbCor;

	@FXML
	private TextField txtChassis;

	@FXML
	private Button btnConfirmar;

	@FXML
	private Button btncancelar;

	@FXML
	private TextField txtAno;

	@FXML
	private ComboBox<String> cmbCombustivel;

	@FXML
	private TextField cmbMarca;

	@FXML
	private TextField cmbModelo;

	private Stage stage;
	private ObservableList<String> observa;
	private ArrayList<String> lista = new ArrayList<>();
	private ObservableList<String> observaCombustivel;
	private ArrayList<String> listaCombustivel = new ArrayList<>();
	private ObservableList<String> observaCor;
	private ArrayList<String> listaCor = new ArrayList<>();
	private ConexaoLocal conexaoLocal = Principal.getConexaoLocal();
	private Pessoa pessoa;
	private static Integer pessoa_id;
	private VeiculoDAO veiculoDAO;

	public void initialize() {
		txtProprietario.setEditable(false);
		
		comboBoxCor();
		comboBoxBusca();
		comboBoxCombustivel();

		btncancelar.setOnAction(e -> {
			cancelar();
		});

		tblClientes.setOnMouseClicked(e -> {
			if (tblClientes.getSelectionModel().getSelectedItem() != null) {

			} else {
				Alert dlg = new Alert(AlertType.INFORMATION);
				ValidationFields.checkEmptyFields(tblClientes);
				dlg.setContentText("selecione o Cliente!!!");
				dlg.showAndWait();
				tblClientes.requestFocus();
			}

		});

		tblClientes.getSelectionModel().selectedItemProperty()
				.addListener((observable, oldValue, newValue) -> selecionarPessoa((Pessoa) newValue));

		btnPesquisar.setOnAction(e -> {
			acaoPesquisarPessoa();
		});

		btnConfirmar.setOnAction(e -> {
			acaoSalvar();
		});

		txtBusca.textProperty().addListener(new ListenerParaMaiusculas(txtBusca));
		txtChassis.textProperty().addListener(new ListenerParaMaiusculas(txtChassis));
		txtPlaca.textProperty().addListener(new ListenerParaMaiusculas(txtPlaca));
		txtChassis.addEventFilter(KeyEvent.KEY_TYPED, new FiltroChassis(16));
		txtPlaca.addEventFilter(KeyEvent.KEY_TYPED, new FiltroChassis(7));
		txtAno.addEventFilter(KeyEvent.KEY_TYPED, new FiltroInteiro(4));
		cmbMarca.textProperty().addListener(new ListenerParaMaiusculas(cmbMarca));
		cmbModelo.textProperty().addListener(new ListenerParaMaiusculas(cmbModelo));

		txtBusca.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					acaoPesquisarPessoa();
				}

			}
		});

		cmbMarca.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					cmbModelo.requestFocus();
					return;
				}

			}
		});

		cmbModelo.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					cmbCor.requestFocus();
					return;
				}

			}
		});

		cmbCor.setOnKeyPressed(new EventHandler<KeyEvent>() {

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
				if (event.getCode() == KeyCode.ENTER) {
					txtAno.requestFocus();
					return;
				}

			}
		});

		txtAno.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					txtChassis.requestFocus();
					return;
				}

			}
		});

		txtChassis.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					cmbCombustivel.requestFocus();
					return;
				}

			}
		});

		cmbCombustivel.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					acaoSalvar();
					return;
				}

			}
		});

	}

	public void selecionarPessoa(Pessoa pessoa) {

		if (pessoa != null) {
			pessoa_id = Integer.valueOf(pessoa.getId());
			txtProprietario.setText(String.valueOf(pessoa.getNome()));

			System.out.println("pessoa id :" + pessoa_id);

		}

	}

	public void cancelar() {
		Alert alerta = new Alert(AlertType.CONFIRMATION);
		alerta.setTitle("Confirmação de Cancelamento");
		alerta.setHeaderText("Voc� quer mesmo cancelar ? ");
		alerta.setContentText("Todos os dados preenchidos serão perdidos \nVoc� tem certeza?");
		Optional<ButtonType> escolha = alerta.showAndWait();

		if (escolha.get() == ButtonType.OK) {
			stage = (Stage) btncancelar.getScene().getWindow();
			stage.close();
		} else {

		}
	}

	public void comboBoxBusca() {
		String nome = new String("Nome");
		String cpf_cnpj = new String("Cpf_Cnpj");
		lista.add(nome);
		lista.add(cpf_cnpj);

		observa = FXCollections.observableArrayList(lista);
		cmbBusca.setItems(observa);

	}

	public void comboBoxCombustivel() {
		String alcool = new String("Alcool");
		String gasolina = new String("Gasolina");
		String diesel = new String("Diesel");
		String flex = new String("Flex (Alcool/Gasolina)");

		listaCombustivel.add(alcool);
		listaCombustivel.add(gasolina);
		listaCombustivel.add(flex);
		listaCombustivel.add(diesel);

		observaCombustivel = FXCollections.observableArrayList(listaCombustivel);
		cmbCombustivel.setItems(observaCombustivel);

	}

	public void comboBoxCor() {
		String azul = new String("AZUL");
		String Amarelo = new String("AMARELO");
		String vermelho = new String("VERMELHO");
		String verde = new String("VERDE");
		String cinza = new String("CINZA");
		String prata = new String("PRATA");
		String preto = new String("PRETO");
		String branco = new String("BRANCO");
		String bege = new String("BEGE");

		listaCor.add(azul);
		listaCor.add(Amarelo);
		listaCor.add(vermelho);
		listaCor.add(verde);
		listaCor.add(cinza);
		listaCor.add(prata);
		listaCor.add(preto);
		listaCor.add(branco);
		listaCor.add(bege);

		observaCor = FXCollections.observableArrayList(listaCor);
		cmbCor.setItems(observaCor);

	}

	public void acaoPesquisarPessoa() {
		if (cmbBusca.getValue() == null) {
			Alert dlg = new Alert(AlertType.INFORMATION);
			ValidationFields.checkEmptyFields(cmbBusca);
			dlg.setContentText("selecione o campo BUSCAR!!!");
			dlg.showAndWait();
			cmbBusca.requestFocus();
		} else {
			PessoaDAO pessoaDAO = new PessoaDAO(conexaoLocal);
			if (cmbBusca.getValue().equals("Nome")) {
				if (txtBusca.getText().isEmpty()) {
					Alert dlg = new Alert(AlertType.INFORMATION);
					dlg.setContentText("Preencha o campo pesquisa com o Nome do cliente!!!");
					dlg.showAndWait();
					ValidationFields.checkEmptyFields(txtBusca);
					txtBusca.requestFocus();

				} else {
					
					String sql = txtBusca.getText();
					clnNome.setCellValueFactory(new PropertyValueFactory<Pessoa, String>("nome"));
					clnCpfCnpj.setCellValueFactory(new PropertyValueFactory<Pessoa, String>("cpfcnpj"));
					ObservableList<Pessoa> lista = FXCollections.observableArrayList(pessoaDAO.buscarNome(sql));
					tblClientes.setItems(lista);
					
				}

			} else {

				if (cmbBusca.getValue().equals("Cpf_Cnpj")) {
					if (txtBusca.getText().isEmpty()) {
						Alert dlg = new Alert(AlertType.INFORMATION);
						dlg.setContentText("Preencha o campo pesquisa com o Cpf_Cnpj do cliente!!!");
						dlg.showAndWait();
						ValidationFields.checkEmptyFields(txtBusca);
						txtBusca.requestFocus();

					} else {
						
						String sql = txtBusca.getText();
						clnNome.setCellValueFactory(new PropertyValueFactory<Pessoa, String>("Nome"));
						clnCpfCnpj.setCellValueFactory(new PropertyValueFactory<Pessoa, String>("cpfcnpj"));
						ObservableList<Pessoa> lista = FXCollections
								.observableArrayList(pessoaDAO.buscar(formatarCpfCnpj(sql)));
						tblClientes.setItems(lista);
						

					}
				}
			}
			
		}
	}

	public void acaoSalvar() {
		String marca = null, modelo = null, cor = null, placa = null, ano = null, chassis = null, combustivel = null;

		if (txtProprietario.getText().isEmpty()) {
			ValidationFields.checkEmptyFields(txtProprietario);
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Voc� esqueceu de selecionar o cliente !!!");
			dlg.showAndWait();
			return;
		} else {

		}

		if (cmbModelo.getText() == null) {
			ValidationFields.checkEmptyFields(cmbModelo);
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Selecione o campo MODELO!!!");
			dlg.showAndWait();
			cmbModelo.requestFocus();
			return;
		} else {
			modelo = cmbModelo.getText();
		}

		if (cmbMarca.getText() == null) {
			marca = new String("");
		} else {
			marca = cmbMarca.getText();
		}

		if (cmbCor.getValue() == null) {
			cor = new String("");
		} else {
			cor = cmbCor.getValue().toString();
		}
		if (txtPlaca.getText().isEmpty()) {
			ValidationFields.checkEmptyFields(txtPlaca);
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Preencha o campo PLACA!!!");
			dlg.showAndWait();
			txtPlaca.requestFocus();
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

		if (txtAno.getText().isEmpty()) {
			ano = new String("");
		} else {
			ano = txtAno.getText();
		}

		if (txtChassis.getText().isEmpty()) {
			chassis = txtChassis.getText();
		} else {
			chassis = txtChassis.getText();
		}

		if (cmbCombustivel.getValue() == null) {
			combustivel = new String("");
		} else {

			combustivel = cmbCombustivel.getValue().toString();
		}

		pessoa = new Pessoa();
		pessoa.setId(pessoa_id);

		String ativo = new String("SIM");

		Veiculo veiculo = new Veiculo(null, marca, modelo, cor, placa, ano, null, chassis, combustivel, pessoa, ativo);

		if (txtProprietario.getText() != null && txtPlaca.getText() != null && cmbModelo.getText() != null) {

			ButtonType sim = new ButtonType("SIM", ButtonBar.ButtonData.YES);
			ButtonType nao = new ButtonType("NÃO", ButtonBar.ButtonData.NO);

			Alert alert = new Alert(Alert.AlertType.INFORMATION, "Deseja realmente salvar os dados do Pagamento ?", sim,
					nao);

			alert.setTitle("Confirmação de INCLUSÃO");
			alert.setHeaderText("Você quer mesmo cadastrar um novo Veiculo?");
			alert.setContentText("O Veiculo " + cmbMarca.getText() + " " + cmbModelo.getText()
					+ " será cadastrado!\nO responsável pelo veículo será " + txtProprietario.getText() + "!!");

			Optional<ButtonType> result = alert.showAndWait();

			if (result.isPresent() && result.get().equals(sim)) {
				this.veiculoDAO = new VeiculoDAO(conexaoLocal);
				boolean suces = veiculoDAO.inserir(veiculo);
				System.out.println("inserir veiculo :" + suces);
				
				Alert dlg = new Alert(AlertType.INFORMATION);
				dlg.setContentText("Veiculo cadastrado com sucesso!");
				dlg.showAndWait();
				txtPlaca.requestFocus();
				voltarTela();
			}
		}
	}

	public void voltarTela() {
		stage = (Stage) btncancelar.getScene().getWindow();
		stage.close();
	}

	@FXML
	private void formatarAno() {
		TextFieldFormatter tff = new TextFieldFormatter();
		tff.setMask("##/##");
		tff.setCaracteresValidos("0987654321");
		tff.setTf(txtAno);
		tff.formatter();
	}

	public boolean validaPlaca(String placa) {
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

	public String formatarCpfCnpj(String campo) {
		Integer recebe = campo.length();
		if (recebe == 11) {
			String cpf = campo;
			String bloco1 = cpf.substring(0, 3);
			String bloco2 = cpf.substring(3, 6);
			String bloco3 = cpf.substring(6, 9);
			String bloco4 = cpf.substring(9, 11);
			cpf = bloco1 + "." + bloco2 + "." + bloco3 + "-" + bloco4;
			return cpf;
		} else {
			String cnpj = campo;
			String bloco1 = cnpj.substring(0, 2);
			String bloco2 = cnpj.substring(2, 5);
			String bloco3 = cnpj.substring(5, 8);
			String bloco4 = cnpj.substring(8, 12);
			String bloco5 = cnpj.substring(12, 14);
			cnpj = bloco1 + "." + bloco2 + "." + bloco3 + "/" + bloco4 + "-" + bloco5;
			return cnpj;
		}
	}
}
