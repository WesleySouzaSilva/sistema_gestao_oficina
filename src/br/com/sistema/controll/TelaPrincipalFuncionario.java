package br.com.sistema.controll;

import java.io.IOException;
import java.math.BigDecimal;
import java.net.URL;
import java.util.ArrayList;
import java.util.Optional;

import br.com.sistema.conexao.ConexaoLocal;
import br.com.sistema.listeners.ListenerParaMaiusculas;
import br.com.sistema.model.Funcionario;
import br.com.sistema.model.dao.FuncionarioDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class TelaPrincipalFuncionario {

	@FXML
	private TableView<Funcionario> tbFuncionarios;

	@FXML
	private TableColumn<Funcionario, String> clnNome;

	@FXML
	private TableColumn<Funcionario, String> clnProfissao;

	@FXML
	private TableColumn<Funcionario, BigDecimal> clnSalarioBase;

	@FXML
	private TableColumn<Funcionario, String> clnComissao;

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
	private static Integer funcionario_id = null;
	private FuncionarioDAO funcionarioDAO = null;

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
			}
		});

		btnPesquisar.setOnAction(e -> {
			listarTodos();
		});

		tbFuncionarios.getSelectionModel().selectedItemProperty()
				.addListener((observable, oldValue, newValue) -> selecionarFuncionario(newValue));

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
			this.funcionarioDAO = new FuncionarioDAO(conexaoLocal);
			if (cmbBuscar.getValue().equals("Nome")) {
				if (txtPesquisa.getText().isEmpty()) {
					Alert dlg = new Alert(AlertType.INFORMATION);
					dlg.setContentText("Preencha o campo pesquisa com o Nome do funcionario!!!");
					dlg.showAndWait();
					ValidationFields.checkEmptyFields(txtPesquisa);
					txtPesquisa.requestFocus();

				} else {
					String sql = txtPesquisa.getText();
					clnNome.setCellValueFactory(new PropertyValueFactory<Funcionario, String>("nome"));
					clnProfissao.setCellValueFactory(new PropertyValueFactory<Funcionario, String>("profissao"));
					clnSalarioBase
							.setCellValueFactory(new PropertyValueFactory<Funcionario, BigDecimal>("salarioBase"));
					clnComissao.setCellValueFactory(new PropertyValueFactory<Funcionario, String>("comissao"));
					ObservableList<Funcionario> lista = FXCollections
							.observableArrayList(funcionarioDAO.buscarNome(sql));
					tbFuncionarios.setItems(lista);
				
				}

			} else {

				if (cmbBuscar.getValue().equals("Todos")) {
					txtPesquisa.clear();
					clnNome.setCellValueFactory(new PropertyValueFactory<Funcionario, String>("nome"));
					clnProfissao.setCellValueFactory(new PropertyValueFactory<Funcionario, String>("profissao"));
					clnSalarioBase
							.setCellValueFactory(new PropertyValueFactory<Funcionario, BigDecimal>("salarioBase"));
					clnComissao.setCellValueFactory(new PropertyValueFactory<Funcionario, String>("comissao"));
					ObservableList<Funcionario> lista = FXCollections.observableArrayList(funcionarioDAO.listarTodos());
					tbFuncionarios.setItems(lista);
				

				} else {

				}
			}

		}

	}

	public void adicionar() throws IOException {
		Stage stage;
		stage = new Stage();
		Image image = new Image("/br/com/sistema/icones/funcionario.png");

		stage.setTitle("Controle de Usuario");
		stage.getIcons().add(image);
		URL FXML = this.getClass().getResource("/br/com/sistema/view/TelaNovoFuncionario.fxml");

		Parent painel = (Parent) FXMLLoader.load(FXML);
		stage.setScene(new Scene(painel));
		stage.initModality(Modality.APPLICATION_MODAL);
		stage.show();
		stage.setResizable(false);

	}

	public void excluir() {
		if (tbFuncionarios.getSelectionModel().getSelectedItem() != null) {
			this.funcionarioDAO = new FuncionarioDAO(conexaoLocal);
			boolean apagar = true;
			String ativo = new String("NAO");
			Funcionario funcionario = new Funcionario(funcionario_id, null, null, ativo);
			if (apagar) {
				Alert alerta = new Alert(AlertType.CONFIRMATION);
				alerta.setTitle("Confirmação de EXCLUSÃO ");
				alerta.setHeaderText("Voc� quer mesmo excluir o FUNCIONARIO selecionado ? ");
				alerta.setContentText("O funcionario ser� excluido!" + "\nVoc� tem certeza?");
				Optional<ButtonType> escolha = alerta.showAndWait();
				if (escolha.get() == ButtonType.OK) {
					boolean teste = funcionarioDAO.apagar(funcionario);
					System.out.println("excluir usuario : " + teste);
					listarTodos();
				}
			}

		
		} else {
			Alert dlg = new Alert(AlertType.WARNING);
			dlg.setContentText("Selecione o FUNCIONARIO que deseja Excluir!");
			dlg.showAndWait();
		}

	}

	public void selecionarFuncionario(Funcionario fun) {
		if (fun != null) {
			funcionario_id = fun.getId();
			System.out.println("recebendo id do iten da tabela : " + funcionario_id);
		}
	}

	public void editar() throws IOException {
		Stage stage;
		if (tbFuncionarios.getSelectionModel().getSelectedItem() != null) {
			this.funcionarioDAO = new FuncionarioDAO(conexaoLocal);
			boolean apagar = true;
			if (apagar) {
				Alert alerta = new Alert(AlertType.CONFIRMATION);
				alerta.setTitle("Confirmação de EDIÇÃO ");
				alerta.setHeaderText("Voc� quer mesmo Editar o FUNCIONARIO selecionado ? ");
				Optional<ButtonType> escolha = alerta.showAndWait();
				if (escolha.get() == ButtonType.OK) {
					stage = new Stage();
					Image image = new Image("/br/com/sistema/icones/funcionario.png");

					stage.setTitle("Controle de Usuario");
					stage.getIcons().add(image);
					URL FXML = this.getClass().getResource("/br/com/sistema/view/TelaEditarFuncionario.fxml");

					Parent painel = (Parent) FXMLLoader.load(FXML);
					stage.setScene(new Scene(painel));
					stage.initModality(Modality.APPLICATION_MODAL);
					stage.show();
					stage.setResizable(false);
				}
			}

		
		} else {
			Alert dlg = new Alert(AlertType.WARNING);
			dlg.setContentText("Selecione o FUNCIONARIO que deseja Editar!");
			dlg.showAndWait();
		}

	}

	public void TipoPesquisa() {

		listaBusca = new ArrayList<>();
		String Nome = new String("Nome");
		String Todos = new String("Todos");
		listaBusca.add(Nome);
		listaBusca.add(Todos);

		observaLista = FXCollections.observableArrayList(listaBusca);
		cmbBuscar.setItems(observaLista);
	}

	public Integer idFuncionario() {
		return funcionario_id;
	}

	public void atualizaTabela() {
		this.funcionarioDAO = new FuncionarioDAO(conexaoLocal);
		clnNome.setCellValueFactory(new PropertyValueFactory<Funcionario, String>("nome"));
		clnProfissao.setCellValueFactory(new PropertyValueFactory<Funcionario, String>("profissao"));
		ObservableList<Funcionario> lista = FXCollections.observableArrayList(funcionarioDAO.listarTodos());
		tbFuncionarios.setItems(lista);
	

	}

}
