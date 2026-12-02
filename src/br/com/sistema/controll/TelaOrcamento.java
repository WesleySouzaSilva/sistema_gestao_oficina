package br.com.sistema.controll;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Optional;

import br.com.sistema.conexao.ConexaoLocal;
import br.com.sistema.filtros.FiltroInteiro;
import br.com.sistema.listeners.ListenerParaMaiusculas;
import br.com.sistema.model.Orcamento;
import br.com.sistema.model.Pessoa;
import br.com.sistema.model.Veiculo;
import br.com.sistema.model.dao.OrcamentoDAO;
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
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;

public class TelaOrcamento {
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
	private Label lblNumeroOrcamento;

	@FXML
	private TextField txtKm;

	@FXML
	private TextField txtObservacao;

	@FXML
	private Button btnCancelar;

	@FXML
	private Button btnConfirmar;

	private Stage stage;
	private ObservableList<String> observa;
	private ArrayList<String> lista = new ArrayList<>();
	private ConexaoLocal conexaoLocal = Principal.getConexaoLocal();
	private PessoaDAO pessoaDAO = null;
	private static Integer pessoa_id;
	private static Integer veiculo_id;
	private VeiculoDAO veiculoDAO = null;
	private Integer quantidade;
	private OrcamentoDAO orcamentoDAO = null;
	private Pessoa pessoa;
	private Veiculo veiculo;

	public void initialize() {
		txtBusca.textProperty().addListener(new ListenerParaMaiusculas(txtBusca));
		txtKm.addEventFilter(KeyEvent.KEY_TYPED, new FiltroInteiro());
		
		comboBoxBusca();

		btnCancelar.setOnAction(e -> {
			cancelar();
		});

		btnPesquisar.setOnAction(e -> {
			acaoPesquisarPessoa();
		});

		btnConfirmar.setOnAction(e -> {
			acaoSalvar();
		});

		tblClientes.getSelectionModel().selectedItemProperty()
				.addListener((observable, oldValue, newValue) -> selecionarPessoa((Pessoa) newValue));

		tblClientes.setOnMouseClicked(e -> SelecionarVeiculo());

		tblVeiculos.getSelectionModel().selectedItemProperty()
				.addListener((observable, oldValue, newValue) -> selecionarVeiculo(newValue));

		txtBusca.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					acaoPesquisarPessoa();
				}

			}
		});

		txtKm.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					txtObservacao.requestFocus();
					return;
				}

			}
		});

		txtObservacao.setOnKeyPressed(new EventHandler<KeyEvent>() {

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

	public void cancelar() {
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

	public void comboBoxBusca() {
		String nome = new String("Nome");
		String cpf_cnpj = new String("Cpf_Cnpj");
		lista.add(nome);
		lista.add(cpf_cnpj);

		observa = FXCollections.observableArrayList(lista);
		cmbBusca.setItems(observa);

	}

	public void acaoPesquisarPessoa() {
		if (cmbBusca.getValue() == null) {
			Alert dlg = new Alert(AlertType.INFORMATION);
			ValidationFields.checkEmptyFields(cmbBusca);
			dlg.setContentText("selecione o campo BUSCAR!!!");
			dlg.showAndWait();
			cmbBusca.requestFocus();
		} else {
			if (cmbBusca.getValue().equals("Nome")) {
				if (txtBusca.getText().isEmpty()) {
					Alert dlg = new Alert(AlertType.INFORMATION);
					dlg.setContentText("Preencha o campo pesquisa com o Nome do cliente!!!");
					dlg.showAndWait();
					ValidationFields.checkEmptyFields(txtBusca);
					txtBusca.requestFocus();

				} else {
					this.pessoaDAO = new PessoaDAO(conexaoLocal);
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
						this.pessoaDAO = new PessoaDAO(conexaoLocal);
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

	public void selecionarPessoa(Pessoa pessoa) {

		if (pessoa != null) {

			pessoa_id = Integer.valueOf(pessoa.getId());

			System.out.println("pessoa id :" + pessoa_id);
			// registro = pessoa.getRg();
		}
	}

	public void selecionarVeiculo(Veiculo veiculo) {

		if (veiculo != null) {

			veiculo_id = Integer.valueOf(veiculo.getId());

			System.out.println("veiculo_id :" + veiculo_id);
		}
	}

	public void SelecionarVeiculo() {
		this.veiculoDAO = new VeiculoDAO(conexaoLocal);
		Integer id = pessoa_id;
		clnModelo.setCellValueFactory(new PropertyValueFactory<>("modelo"));
		clnMarca.setCellValueFactory(new PropertyValueFactory<>("marca"));
		clnPlaca.setCellValueFactory(new PropertyValueFactory<>("placa"));
		clnChassis.setCellValueFactory(new PropertyValueFactory<>("chassis"));
		clnAno.setCellValueFactory(new PropertyValueFactory<>("ano"));
		ObservableList<Veiculo> observaLista = FXCollections.observableArrayList(veiculoDAO.buscarIdVeiculo(id));
		tblVeiculos.setItems(observaLista);
		
	}

	public boolean isRegistro(String tabela) throws SQLException {
		boolean result = false;

		String sql = "SELECT MAX(id) as id FROM " + tabela;
		PreparedStatement cmd = conexaoLocal.getConexao().prepareStatement(sql);
		ResultSet rs = cmd.executeQuery();
		if (rs.next()) {
			result = true;
			Integer q = rs.getInt("id");
			quantidade = q + 1;

		}

		return result;
	}

	public void acaoSalvar() {
		String status = null, km = null, observacao = null;
		Date data_entrada = null;
		Date data_saida = null;

		this.orcamentoDAO = new OrcamentoDAO(conexaoLocal);
		Integer km_anterior = Integer.parseInt(orcamentoDAO.getKmVeiculo(veiculo_id));
		

		Integer km_atual = null;

		if (tblClientes.getSelectionModel().getSelectedItem() == null) {
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Você esqueceu de selecionar o Cliente na aba Cliente");
			dlg.showAndWait();
			return;
		}

		if (tblVeiculos.getSelectionModel().getSelectedItem() == null) {
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Você esqueceu de selecionar o Veiculo do Cliente na aba Dados Veiculo");
			dlg.showAndWait();
			return;
		}

		if (txtKm.getText() == null || txtKm.getText().isEmpty()) {
			ValidationFields.checkEmptyFields(txtKm);
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Você esqueceu de informar a KM do veiculo!");
			dlg.showAndWait();
			txtKm.requestFocus();
			return;

		} else {

			km_atual = Integer.parseInt(txtKm.getText());
			if (km_atual < km_anterior) {
				ValidationFields.checkEmptyFields(txtKm);
				Alert dlg = new Alert(AlertType.WARNING);
				dlg.setContentText("KM invalida!\nUltima KM registrada : " + km_anterior + "\nA KM deve ser superior a "
						+ km_anterior + "");
				dlg.showAndWait();
				txtKm.requestFocus();
				return;
			}

			km = txtKm.getText();
		}

		if (txtObservacao.getText() == null || txtObservacao.getText().isEmpty()) {
			observacao = "";
		} else {
			observacao = txtObservacao.getText();
		}

		Date dataAtual = new Date();
		data_entrada = new java.sql.Date(dataAtual.getTime());
		data_saida = new java.sql.Date(dataAtual.getTime());

		pessoa = new Pessoa();
		pessoa.setId(pessoa_id);

		veiculo = new Veiculo();
		veiculo.setId(veiculo_id);

		status = new String("Aberto");

		Orcamento orcamento = new Orcamento(quantidade, null, null, status, data_entrada, data_saida, pessoa, veiculo,
				null, km);
		orcamento.setObservacao(observacao);

		ButtonType sim = new ButtonType("SIM", ButtonBar.ButtonData.YES);
		ButtonType nao = new ButtonType("NÃO", ButtonBar.ButtonData.NO);

		Alert alerta = new Alert(Alert.AlertType.CONFIRMATION, "Você quer mesmo gerar um novo Orçamento?", sim, nao);

		alerta.setTitle("Confirmação de INCLUSÃO");
		alerta.setHeaderText("Confirmação de INCLUSÃO");

		Optional<ButtonType> escolha = alerta.showAndWait();

		if (escolha.isPresent() && escolha.get().equals(sim)) {
			this.orcamentoDAO = new OrcamentoDAO(conexaoLocal);

			if (veiculo_id == null && txtKm.getText().isEmpty()) {
				boolean sucesso = orcamentoDAO.inserirItem(orcamento);
				System.out.println("inclusão de orçamento sem veículo: " + sucesso);
			} else {
				boolean sucesso = orcamentoDAO.inserir(orcamento);
				System.out.println("inclusão de orçamento: " + sucesso);
			}

			Alert alert = new Alert(Alert.AlertType.INFORMATION);
			alert.setTitle("Confirmação de INCLUSÃO");
			alert.setHeaderText("Orçamento gerado com o número: " + quantidade);
			alert.showAndWait();

			
			acaoSair();

		}

	}

	public void acaoSair() {
		stage = (Stage) btnCancelar.getScene().getWindow();
		stage.close();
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
