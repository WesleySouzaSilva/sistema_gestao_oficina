package br.com.sistema.controll;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Optional;

import br.com.sistema.conexao.ConexaoLocal;
import br.com.sistema.filtros.FiltroInteiro;
import br.com.sistema.listeners.ListenerParaMaiusculas;
import br.com.sistema.model.OrdemServico;
import br.com.sistema.model.Pessoa;
import br.com.sistema.model.Veiculo;
import br.com.sistema.model.dao.OrdemServicoDAO;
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
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;

public class TelaOrdemServico {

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
	private TextField txtKm;

	@FXML
	private TextField txtObservacao;

	@FXML
	private Button btnCancelar;

	@FXML
	private Button btnConfirmar;

	@FXML
	private DatePicker txtData;

	private Stage stage;
	private ObservableList<String> observa;
	private ArrayList<String> lista = new ArrayList<>();
	private ConexaoLocal conexaoLocal = Principal.getConexaoLocal();
	private PessoaDAO pessoaDAO = null;
	private static Integer idCliente;
	private static Integer idVeiculo;
	private VeiculoDAO veiculoDAO = null;
	private static Integer quantidade;
	private Pessoa pessoa;
	private Veiculo veiculo;
	private OrdemServicoDAO ordemServicoDAO = null;

	public void initialize() {
		definirDataHoje();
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
				.addListener((observable, oldValue, newValue) -> selecionarPessoa(newValue));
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

	public void voltarTela() {
		stage = (Stage) btnCancelar.getScene().getWindow();
		stage.close();
	}

	public void acaoPesquisarPessoa() {
		if (cmbBusca.getValue() == null) {
			Alert dlg = new Alert(AlertType.INFORMATION);
			ValidationFields.checkEmptyFields(cmbBusca);
			dlg.setContentText("selecione o campo BUSCAR!!!");
			dlg.showAndWait();
			cmbBusca.requestFocus();
		} else {
			this.pessoaDAO = new PessoaDAO(conexaoLocal);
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

	public void selecionarPessoa(Pessoa pessoa) {
		if (pessoa != null) {
			idCliente = Integer.valueOf(pessoa.getId());

		}
	}

	public void selecionarVeiculo(Veiculo veiculo) {
		if (veiculo != null) {
			idVeiculo = Integer.valueOf(veiculo.getId());
			System.out.println("veiculo_id :" + idVeiculo);
		}

	}

	public void SelecionarVeiculo() {
		this.veiculoDAO = new VeiculoDAO(conexaoLocal);
		Integer id = idCliente;
		clnModelo.setCellValueFactory(new PropertyValueFactory<>("modelo"));
		clnMarca.setCellValueFactory(new PropertyValueFactory<>("marca"));
		clnPlaca.setCellValueFactory(new PropertyValueFactory<>("placa"));
		clnChassis.setCellValueFactory(new PropertyValueFactory<>("chassis"));
		clnAno.setCellValueFactory(new PropertyValueFactory<>("ano"));
		ObservableList<Veiculo> observaLista = FXCollections.observableArrayList(veiculoDAO.buscarIdVeiculo(id));
		tblVeiculos.setItems(observaLista);

	}

	public Integer getIdVeiculo() {
		return idVeiculo;
	}

	public void acaoSalvar() {
		String status = null, km = null, observacao = null;

		this.ordemServicoDAO = new OrdemServicoDAO(conexaoLocal);
		Integer km_anterior = Integer.parseInt(ordemServicoDAO.getKmVeiculo(idVeiculo, "veiculo_id"));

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
			dlg.setContentText("Preencha o campo Km Veiculo!!!");
			dlg.showAndWait();
			txtKm.requestFocus();
			return;

		} else {
			km_atual = Integer.parseInt(txtKm.getText());
			if (km_atual < km_anterior) {
				ValidationFields.checkEmptyFields(txtKm);
				Alert dlg = new Alert(AlertType.WARNING);
				dlg.setContentText("KM invalida!\nUltima KM registrada : " + km_anterior + "\nA KM deve ser superior a "
						+ km_anterior);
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

		LocalDate dataInformada = txtData.getValue();
		LocalDate dataAtual = LocalDate.now();

		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

		// Verificação da data
		if (dataInformada.isBefore(dataAtual) || dataInformada.isAfter(dataAtual)) {
		    Alert alertaData = new Alert(AlertType.WARNING,
		            "A data informada (" + dataInformada.format(formatter) + ") é diferente da data atual (" 
		            + dataAtual.format(formatter) + ").\nDeseja confirmar essa data?");
		    alertaData.setTitle("Confirmação de Data");
		    alertaData.setHeaderText("Data divergente detectada");

		    Optional<ButtonType> escolhaData = alertaData.showAndWait();
		    if (!escolhaData.isPresent() || escolhaData.get() != ButtonType.OK) {
		        return; // Se o usuário não confirmar, interrompe o processo
		    }
		}


		java.sql.Date data = java.sql.Date.valueOf(dataInformada);

		pessoa = new Pessoa();
		pessoa.setId(idCliente);

		veiculo = new Veiculo();
		veiculo.setId(idVeiculo);

		status = "Aberta";
		TelaHome tela = new TelaHome();
		String orcamento_id = String.valueOf(tela.tblListaId());

		OrdemServico os = new OrdemServico(quantidade, null, null, status, data, data, pessoa, veiculo, orcamento_id,
				km, observacao);

		ButtonType sim = new ButtonType("SIM", ButtonBar.ButtonData.YES);
		ButtonType nao = new ButtonType("NÃO", ButtonBar.ButtonData.NO);

		Alert alerta = new Alert(Alert.AlertType.CONFIRMATION, "Você quer mesmo gerar um novo Orçamento?", sim, nao);
		alerta.setTitle("Confirmação de INCLUSÃO");
		alerta.setHeaderText("Confirmação de INCLUSÃO");

		Optional<ButtonType> escolha = alerta.showAndWait();

		if (escolha.isPresent() && escolha.get().equals(sim)) {
			this.ordemServicoDAO = new OrdemServicoDAO(conexaoLocal);
			boolean sucesso = ordemServicoDAO.inserir(os);
			System.out.println("incluisao de orcamento :" + sucesso);
			Alert alert = new Alert(AlertType.CONFIRMATION);
			alert.setTitle("Confirmação de INCLUSÃO");
			alert.setHeaderText("Ordem Serviço gerada com o numero : " + numeroOs());
			alert.showAndWait();

			acaoSair();

		} else {
			Alert alert = new Alert(AlertType.ERROR);
			alert.setTitle("Confirmação de INCLUSÃO");
			alert.setHeaderText("Erro ao cadastrar uma nova Ordem de Serviço! ");
		}
	}

	public void acaoSair() {
		stage = (Stage) btnCancelar.getScene().getWindow();
		stage.close();
	}

	public Integer numeroOs() {
		Integer valor = 0;
		this.ordemServicoDAO = new OrdemServicoDAO(conexaoLocal);
		valor = ordemServicoDAO.buscarUltimoId();

		return valor;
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

	private void definirDataHoje() {
		txtData.setValue(java.time.LocalDate.now());
	}

}
