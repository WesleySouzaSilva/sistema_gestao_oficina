package br.com.sistema.controll;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Optional;

import br.com.sistema.conexao.ConexaoLocal;
import br.com.sistema.listeners.ListenerParaMaiusculas;
import br.com.sistema.model.Pessoa;
import br.com.sistema.model.dao.PessoaDAO;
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
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class TelaPrincipalEmpresa {

	@FXML
	private TableView<Pessoa> tbEmpresa;

	@FXML
	private TableColumn<Pessoa, String> clnNome;

	@FXML
	private TableColumn<Pessoa, String> clnCnpj;

	@FXML
	private Button btnPesquisar;

	@FXML
	private ComboBox<String> cmbBuscar;

	@FXML
	private TextField txtPesquisa;

	@FXML
	private Button btnNovo;

	@FXML
	private Button btnEditar;

	@FXML
	private Button btnExcluir;

	private ConexaoLocal conexaoLocal = Principal.getConexaoLocal();
	private ArrayList<String> listaBusca = null;
	private ObservableList<String> observaLista = null;
	private static Integer pessoa_id = null;

	private PessoaDAO pessoaDAO;
	private static Integer pessoa_id_static = null;

	public void initialize() {
		TipoPesquisa();

		txtPesquisa.textProperty().addListener(new ListenerParaMaiusculas(txtPesquisa));
		btnExcluir.setOnAction(e -> {
			excluir();
		});

		btnEditar.setOnAction(e -> {
			try {
				editar();
			} catch (IOException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		});

		btnNovo.setOnAction(e -> {
			try {
				adicionar();
			} catch (IOException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			} catch (SQLException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		});

		btnPesquisar.setOnAction(e -> {
			listarTodos();
		});

		tbEmpresa.getSelectionModel().selectedItemProperty()
				.addListener((observable, oldValue, newValue) -> selecionarPessoa((Pessoa) newValue));

		txtPesquisa.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					listarTodos();
				}

			}
		});

	}

	public void listarTodos() {
		if (cmbBuscar.getValue() == null) {
			Alert dlg = new Alert(AlertType.INFORMATION);
			ValidationFields.checkEmptyFields(cmbBuscar);
			dlg.setContentText("selecione o campo BUSCAR!!!");
			dlg.showAndWait();
			cmbBuscar.requestFocus();
		} else {
			this.pessoaDAO = new PessoaDAO(conexaoLocal);
			switch (cmbBuscar.getValue()) {
			case "Nome":
				if (txtPesquisa.getText().isEmpty()) {
					Alert dlg = new Alert(AlertType.INFORMATION);
					dlg.setContentText("Preencha o campo pesquisa com o Nome da Empresa!!!");
					dlg.showAndWait();
					ValidationFields.checkEmptyFields(txtPesquisa);
					txtPesquisa.requestFocus();

				} else {

					String sql = txtPesquisa.getText();
					clnNome.setCellValueFactory(new PropertyValueFactory<Pessoa, String>("nome"));
					clnCnpj.setCellValueFactory(new PropertyValueFactory<Pessoa, String>("cpfcnpj"));
					ObservableList<Pessoa> lista = FXCollections.observableArrayList(pessoaDAO.buscarNomeEmpresa(sql));
					tbEmpresa.setItems(lista);

				}
				break;

			case "Cnpj":

				if (txtPesquisa.getText().isEmpty()) {
					Alert dlg = new Alert(AlertType.INFORMATION);
					dlg.setContentText("Preencha o campo pesquisa com o Cnpj da Empresa!!!");
					dlg.showAndWait();
					ValidationFields.checkEmptyFields(txtPesquisa);
					txtPesquisa.requestFocus();
				} else {
					String sql = txtPesquisa.getText();

					clnNome.setCellValueFactory(new PropertyValueFactory<Pessoa, String>("nome"));
					clnCnpj.setCellValueFactory(new PropertyValueFactory<Pessoa, String>("cpfcnpj"));
					ObservableList<Pessoa> lista = FXCollections
							.observableArrayList(pessoaDAO.buscarCpfCnpj(formatarCpfCnpj(sql)));
					tbEmpresa.setItems(lista);
				}

				break;

			default:
				break;
			}
			

		}

	}

	public void adicionar() throws IOException, SQLException {
		this.pessoaDAO = new PessoaDAO(conexaoLocal);

		if (pessoaDAO.verificaEmpresaJaCadastrada()) {
			Stage stage;
			stage = new Stage();
			Image image = new Image("/br/com/sistema/icones/W2.png");

			stage.setTitle("Controle de Empresa");
			stage.getIcons().add(image);
			URL FXML = this.getClass().getResource("/br/com/sistema/view/TelaCadastroEmpresa.fxml");

			Parent painel = (Parent) FXMLLoader.load(FXML);
			stage.setScene(new Scene(painel));
			stage.initModality(Modality.APPLICATION_MODAL);
			stage.show();
			stage.setResizable(false);

		} else {
			Alert dlg = new Alert(AlertType.WARNING);
			dlg.setContentText("Ja existe uma empresa cadastrada ! \nN�o e possivel cadastrar mais de uma empresa !");
			dlg.showAndWait();
		}
		
		

	}

	public void excluir() {
		if (tbEmpresa.getSelectionModel().getSelectedItem() != null) {
			this.pessoaDAO = new PessoaDAO(conexaoLocal);
			Pessoa pessoa = new Pessoa(pessoa_id, null, null, null, null, null, null, null, null, null, null, null);

			Alert alerta = new Alert(AlertType.CONFIRMATION);
			alerta.setTitle("Confirmação de EXCLUSÃO ");
			alerta.setHeaderText("Você quer mesmo excluir as informações da EMPRESA selecionada ? ");
			alerta.setContentText("Os dados da Empresa serão excluidos!" + "\nVocê tem certeza?");
			Optional<ButtonType> escolha = alerta.showAndWait();
			if (escolha.get() == ButtonType.OK) {
				boolean teste = pessoaDAO.apagar(pessoa);
				System.out.println("excluir empresa : " + teste);
				listarTodos();
			}

			
		} else {
			Alert dlg = new Alert(AlertType.WARNING);
			dlg.setContentText("Selecione a EMPRESA para Excluir!");
			dlg.showAndWait();
		}

	}

	public void editar() throws IOException {
		Stage stage;
		if (tbEmpresa.getSelectionModel().getSelectedItem() != null) {

			Alert alerta = new Alert(AlertType.CONFIRMATION);
			alerta.setTitle("Confirmação de EDIÇÃO ");
			alerta.setHeaderText("Você quer mesmo Editar os dados da EMPRESA ? ");
			Optional<ButtonType> escolha = alerta.showAndWait();
			if (escolha.get() == ButtonType.OK) {
				stage = new Stage();
				Image image = new Image("/br/com/sistema/icones/W2.png");

				stage.setTitle("Controle de Usuario");
				stage.getIcons().add(image);
				URL FXML = this.getClass().getResource("/br/com/sistema/view/TelaEditarEmpresa.fxml");

				Parent painel = (Parent) FXMLLoader.load(FXML);
				stage.setScene(new Scene(painel));
				stage.initModality(Modality.APPLICATION_MODAL);
				stage.show();
				stage.setResizable(false);

			}

		} else {
			Alert dlg = new Alert(AlertType.WARNING);
			dlg.setContentText("Selecione a EMPRESA para Editar!");
			dlg.showAndWait();
		}

	}

	public void TipoPesquisa() {

		listaBusca = new ArrayList<>();
		String Nome = new String("Nome");
		String Todos = new String("Cnpj");
		listaBusca.add(Nome);
		listaBusca.add(Todos);

		observaLista = FXCollections.observableArrayList(listaBusca);
		cmbBuscar.setItems(observaLista);
	}

	public void atualizaTabela() {
		this.pessoaDAO = new PessoaDAO(conexaoLocal);
		clnNome.setCellValueFactory(new PropertyValueFactory<Pessoa, String>("nome"));
		clnCnpj.setCellValueFactory(new PropertyValueFactory<Pessoa, String>("cpfcnpj"));
		ObservableList<Pessoa> lista = FXCollections.observableArrayList(pessoaDAO.listarTodos());
		tbEmpresa.setItems(lista);
		

	}

	public Integer pessoaId() {
		pessoa_id_static = pessoa_id;
		System.out.println("pessoa id static : " + pessoa_id_static);
		return pessoa_id_static;
	}

	public void selecionarPessoa(Pessoa pessoa) {
		if (pessoa != null) {
			pessoa_id = Integer.valueOf(pessoa.getId());
			System.out.println("pessoa id :" + pessoa_id);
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

	public Integer empresaId() {
		Pessoa pessoa = new Pessoa();
		this.pessoaDAO = new PessoaDAO(conexaoLocal);
		pessoa.setId(pessoaDAO.ultimoID("empresa"));
		pessoa_id_static = pessoa.getId();
		
		return pessoa_id_static;

	}

}
