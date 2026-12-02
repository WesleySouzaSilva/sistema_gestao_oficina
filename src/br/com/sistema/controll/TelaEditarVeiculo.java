package br.com.sistema.controll;

import java.util.ArrayList;
import java.util.Optional;

import br.com.sistema.conexao.ConexaoLocal;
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
import javafx.scene.control.Button;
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

public class TelaEditarVeiculo {

	@FXML
	private TableView<Veiculo> tblVeiculos;

	@FXML
	private TableColumn<Veiculo, String> clnModelo;

	@FXML
	private TableColumn<Veiculo, String> clnMarca;

	@FXML
	private TableColumn<Veiculo, String> clnPlaca;

	@FXML
	private TableColumn<Veiculo, String> clnChassis;

	@FXML
	private TableColumn<Veiculo, String> clnAno;

	@FXML
	private ComboBox<String> cmbBuscaVeiculo;

	@FXML
	private TextField txtPesquisaVeiculo;

	@FXML
	private Button btnPesquisaVeiculo;

	@FXML
	private TextField txtModelo;

	@FXML
	private TextField txtMarca;

	@FXML
	private TextField txtPlaca;

	@FXML
	private TextField txtAno;

	@FXML
	private TextField txtCliente;

	@FXML
	private TextField txtCombustivel;

	@FXML
	private TableView<Pessoa> tbPessoa;

	@FXML
	private TableColumn<Pessoa, String> clnNome;

	@FXML
	private TableColumn<Pessoa, String> clnCpfCnpj;

	@FXML
	private ComboBox<String> cmbBuscarCliente;

	@FXML
	private TextField txtPesquisaCliente;

	@FXML
	private Button btnBuscarCliente;

	@FXML
	private Button btnCancelar;

	@FXML
	private Button btnConfirmar;

	private ConexaoLocal conexaoLocal = Principal.getConexaoLocal();
	private Pessoa pessoa;
	private static Integer pessoa_id;
	private VeiculoDAO veiculoDAO;
	private static Integer veiculo_id;
	private Stage stage;
	private static String marca = null, modelo = null, cor = null, placa = null, ano = null, chassis = null,
			combustivel = null, km = null;

	public void initialize() {

		comboBoxBuscaCliente();
		comboBoxBuscaVeiculo();

		txtPesquisaCliente.textProperty().addListener(new ListenerParaMaiusculas(txtPesquisaCliente));
		txtPesquisaVeiculo.textProperty().addListener(new ListenerParaMaiusculas(txtPesquisaVeiculo));
		tblVeiculos.getSelectionModel().selectedItemProperty()
				.addListener((observable, oldValue, newValue) -> selecionarVeiculo(newValue));

		tbPessoa.getSelectionModel().selectedItemProperty()
				.addListener((observable, oldValue, newValue) -> selecionarPessoa((Pessoa) newValue));

		btnBuscarCliente.setOnAction(e -> {
			acaoPesquisarPessoa();
		});

		btnPesquisaVeiculo.setOnAction(e -> {
			acaoPesquisarVeiculo();
		});

		btnConfirmar.setOnAction(e -> {
			acaoSalvar();
		});

		btnCancelar.setOnAction(e -> {
			acaoCancelar();
		});

		txtPesquisaCliente.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					acaoPesquisarPessoa();
				}

			}
		});

		txtPesquisaVeiculo.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					acaoPesquisarVeiculo();
				}

			}
		});
	}

	public void comboBoxBuscaCliente() {
		ArrayList<String> lista = new ArrayList<>();
		ObservableList<String> observa = null;
		String nome = new String("Nome");
		String cpf_cnpj = new String("Cpf_Cnpj");
		lista.add(nome);
		lista.add(cpf_cnpj);

		observa = FXCollections.observableArrayList(lista);
		cmbBuscarCliente.setItems(observa);

	}

	public void comboBoxBuscaVeiculo() {
		ArrayList<String> lista = new ArrayList<>();
		ObservableList<String> observa = null;
		String nome = new String("Placa");
		String cpf_cnpj = new String("Chassis");
		lista.add(nome);
		lista.add(cpf_cnpj);

		observa = FXCollections.observableArrayList(lista);
		cmbBuscaVeiculo.setItems(observa);

	}

	public void acaoPesquisarPessoa() {
		if (cmbBuscarCliente.getValue() == null) {
			Alert dlg = new Alert(AlertType.INFORMATION);
			ValidationFields.checkEmptyFields(cmbBuscarCliente);
			dlg.setContentText("selecione o campo BUSCAR!!!");
			dlg.showAndWait();
			cmbBuscarCliente.requestFocus();
		} else {
			PessoaDAO pessoaDAO = new PessoaDAO(conexaoLocal);
			if (cmbBuscarCliente.getValue().equals("Nome")) {

				if (txtPesquisaCliente.getText().isEmpty()) {
					Alert dlg = new Alert(AlertType.INFORMATION);
					dlg.setContentText("Preencha o campo pesquisa com o Nome do cliente!!!");
					dlg.showAndWait();
					ValidationFields.checkEmptyFields(txtPesquisaCliente);
					txtPesquisaCliente.requestFocus();

				} else {

					String sql = txtPesquisaCliente.getText();
					clnNome.setCellValueFactory(new PropertyValueFactory<Pessoa, String>("nome"));
					clnCpfCnpj.setCellValueFactory(new PropertyValueFactory<Pessoa, String>("cpfcnpj"));
					ObservableList<Pessoa> lista = FXCollections.observableArrayList(pessoaDAO.buscarNome(sql));
					tbPessoa.setItems(lista);

				}

			} else {

				if (cmbBuscarCliente.getValue().equals("Cpf_Cnpj")) {
					if (txtPesquisaCliente.getText().isEmpty()) {
						Alert dlg = new Alert(AlertType.INFORMATION);
						dlg.setContentText("Preencha o campo pesquisa com o Cpf_Cnpj do cliente!!!");
						dlg.showAndWait();
						ValidationFields.checkEmptyFields(txtPesquisaCliente);
						txtPesquisaCliente.requestFocus();

					} else {

						String sql = txtPesquisaCliente.getText();
						clnNome.setCellValueFactory(new PropertyValueFactory<Pessoa, String>("Nome"));
						clnCpfCnpj.setCellValueFactory(new PropertyValueFactory<Pessoa, String>("cpfcnpj"));
						ObservableList<Pessoa> lista = FXCollections
								.observableArrayList(pessoaDAO.buscar(formatarCpfCnpj(sql)));
						tbPessoa.setItems(lista);

					}
				}
			}

			

		}
	}

	public void acaoPesquisarVeiculo() {
		if (cmbBuscaVeiculo.getValue() == null) {
			Alert dlg = new Alert(AlertType.INFORMATION);
			ValidationFields.checkEmptyFields(cmbBuscaVeiculo);
			dlg.setContentText("selecione o campo BUSCAR!!!");
			dlg.showAndWait();
			cmbBuscaVeiculo.requestFocus();
		} else {
			if (cmbBuscaVeiculo.getValue().equals("Placa")) {
				if (txtPesquisaVeiculo.getText().isEmpty()) {
					Alert dlg = new Alert(AlertType.INFORMATION);
					dlg.setContentText("Preencha o campo pesquisa com a Placa do veiculo!!!");
					dlg.showAndWait();
					ValidationFields.checkEmptyFields(txtPesquisaVeiculo);
					txtPesquisaVeiculo.requestFocus();

				} else {
					this.veiculoDAO = new VeiculoDAO(conexaoLocal);
					String placas = txtPesquisaVeiculo.getText();
					clnModelo.setCellValueFactory(new PropertyValueFactory<>("modelo"));
					clnMarca.setCellValueFactory(new PropertyValueFactory<>("marca"));
					clnPlaca.setCellValueFactory(new PropertyValueFactory<>("placa"));
					clnChassis.setCellValueFactory(new PropertyValueFactory<>("chassis"));
					clnAno.setCellValueFactory(new PropertyValueFactory<>("ano"));
					ObservableList<Veiculo> observaLista = FXCollections
							.observableArrayList(veiculoDAO.buscarPlaca(placas));
					tblVeiculos.setItems(observaLista);
					
				}

			} else {

				if (cmbBuscarCliente.getValue().equals("Chassis")) {
					if (txtPesquisaCliente.getText().isEmpty()) {
						Alert dlg = new Alert(AlertType.INFORMATION);
						dlg.setContentText("Preencha o campo pesquisa com o número do chassis do veiculo!!!");
						dlg.showAndWait();
						ValidationFields.checkEmptyFields(txtPesquisaCliente);
						txtPesquisaCliente.requestFocus();

					} else {
						this.veiculoDAO = new VeiculoDAO(conexaoLocal);
						String placas = txtPesquisaVeiculo.getText();
						clnModelo.setCellValueFactory(new PropertyValueFactory<>("modelo"));
						clnMarca.setCellValueFactory(new PropertyValueFactory<>("marca"));
						clnPlaca.setCellValueFactory(new PropertyValueFactory<>("placa"));
						clnChassis.setCellValueFactory(new PropertyValueFactory<>("chassis"));
						clnAno.setCellValueFactory(new PropertyValueFactory<>("ano"));
						ObservableList<Veiculo> observaLista = FXCollections
								.observableArrayList(veiculoDAO.buscarChassis(placas));
						tblVeiculos.setItems(observaLista);
						

					}
				}
			}

		}
	}

	public void selecionarPessoa(Pessoa pessoa) {

		if (pessoa != null) {

			pessoa_id = Integer.valueOf(pessoa.getId());
			txtCliente.setText(String.valueOf(pessoa.getNome()));

			System.out.println("pessoa id :" + pessoa_id);

		}
	}

	public void selecionarVeiculo(Veiculo veiculo) {

		if (veiculo != null) {

			veiculo_id = Integer.valueOf(veiculo.getId());
			txtModelo.setText(String.valueOf(veiculo.getModelo()));
			modelo = veiculo.getModelo();
			txtMarca.setText(String.valueOf(veiculo.getMarca()));
			marca = veiculo.getMarca();
			txtAno.setText(String.valueOf(veiculo.getAno()));
			txtCombustivel.setText(String.valueOf(veiculo.getCombustivel()));
			ano = veiculo.getAno();
			txtPlaca.setText(String.valueOf(veiculo.getPlaca()));
			placa = veiculo.getPlaca();
			cor = veiculo.getCor();
			combustivel = veiculo.getCombustivel();
			km = veiculo.getKm();
			chassis = veiculo.getChassis();

			System.out.println("veiculo_id :" + veiculo_id);
		}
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

	public void acaoSalvar() {

		if (txtCliente.getText().isEmpty()) {
			ValidationFields.checkEmptyFields(txtCliente);
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Voc� esqueceu de selecionar o cliente !!!");
			dlg.showAndWait();
			cmbBuscarCliente.requestFocus();
			return;
		} else {

		}

		if (txtMarca.getText() == null) {
			ValidationFields.checkEmptyFields(txtMarca);
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Voc� esqueceu de selecionar o veiculo!!!");
			dlg.showAndWait();

			return;
		} else {

		}

		pessoa = new Pessoa();
		pessoa.setId(pessoa_id);

		String ativo = new String("SIM");
		String desativar = new String("NAO");

		Veiculo veiculo = new Veiculo(null, marca, modelo, cor, placa, ano, km, chassis, combustivel, pessoa, ativo);
		Veiculo v = new Veiculo(veiculo_id, null, null, null, null, null, null, null, null, null, desativar);

		if (txtCliente.getText() != null && txtPlaca.getText() != null && txtModelo.getText() != null) {

			boolean sucesso = true;

			if (sucesso) {

				Alert alerta = new Alert(AlertType.CONFIRMATION);
				alerta.setTitle("Confirmação de INCLUSÃO");
				alerta.setHeaderText("Voc� quer mesmo alterar o responavel do Veiculo ? ");
				alerta.setContentText("O Veiculo " + txtModelo.getText()
						+ " ser� cadastrado ! \nO responsavel pelo veiculo ser� " + txtCliente.getText() + "!!");
				Optional<ButtonType> escolha = alerta.showAndWait();

				if (escolha.get() == ButtonType.OK) {
					this.veiculoDAO = new VeiculoDAO(conexaoLocal);
					boolean suces = veiculoDAO.inserir(veiculo);
					System.out.println("inserir veiculo :" + suces);
					boolean sucess = veiculoDAO.atualizarDonoAntigo(v);
					System.out.println("atualizar veiculo antigo :" + sucess);
					
					voltarTela();
				}

			} else {
				Alert alert = new Alert(AlertType.ERROR);
				alert.setTitle("Confirmação de INCLUSÃO");
				alert.setHeaderText("Erro ao cadastrar um novo Veiculo! ");

			}
		}

	}

	public void acaoCancelar() {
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

	public void voltarTela() {
		stage = (Stage) btnCancelar.getScene().getWindow();
		stage.close();
	}
}
