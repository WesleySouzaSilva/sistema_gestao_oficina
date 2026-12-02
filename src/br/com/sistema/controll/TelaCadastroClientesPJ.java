package br.com.sistema.controll;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import br.com.sistema.conexao.ConexaoLocal;
import br.com.sistema.filtros.FiltroEmail;
import br.com.sistema.filtros.FiltroFone;
import br.com.sistema.filtros.FiltroInteiro;
import br.com.sistema.listeners.ListenerFormatarCep;
import br.com.sistema.listeners.ListenerFormatarCnpj;
import br.com.sistema.listeners.ListenerFormatarFone;
import br.com.sistema.listeners.ListenerParaMaiusculas;
import br.com.sistema.listeners.ListenerParaMinusculas;
import br.com.sistema.listeners.ListenerValidarEmail;
import br.com.sistema.model.Cidade;
import br.com.sistema.model.Email;
import br.com.sistema.model.Endereco;
import br.com.sistema.model.Estado;
import br.com.sistema.model.Pessoa;
import br.com.sistema.model.Telefone;
import br.com.sistema.model.dao.CidadeDAO;
import br.com.sistema.model.dao.EmailDAO;
import br.com.sistema.model.dao.EnderecoDAO;
import br.com.sistema.model.dao.EstadoDAO;
import br.com.sistema.model.dao.PessoaDAOPJ;
import br.com.sistema.model.dao.TelefoneDAO;
import br.com.sistema.model.util.AutoCompleteComboBox;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;

public class TelaCadastroClientesPJ {

	private EnderecoDAO enderecoDAO = null;
	private TelefoneDAO telefoneDAO = null;
	private EmailDAO emailDAO = null;
	private PessoaDAOPJ pessoaDAOPJ = null;
	private CidadeDAO cidadeDAO = null;
	private EstadoDAO estadoDAO = null;

	@FXML
	private TextField txtNome;

	@FXML
	private TextField txtCnpj;

	@FXML
	private TextField txtRua;

	@FXML
	private TextField txtNumero;

	@FXML
	private TextField txtBairro;

	@FXML
	private TextField txtCep;

	@FXML
	private ComboBox<Estado> cmbUf;

	@FXML
	private ComboBox<Cidade> cmbCidade;

	@FXML
	private TextField txtTelComercial;

	@FXML
	private TextField txtTelResidencial;

	@FXML
	private TextField txtTelCelular;

	@FXML
	private TextField txtTelWhatsapp;

	@FXML
	private TextField txtEmail;

	@FXML
	private TextField txtEmailNFS;

	@FXML
	private Button btnCancelar;

	@FXML
	private Button btnConfirmar;

	private ConexaoLocal conexaoLocal = Principal.getConexaoLocal();

	private List<Estado> listaEstados;

	public void initialize() {
		carregaComboBoxEstados();

		cmbUf.setOnAction(e -> {

			comboBoxCidadePorEstado();

		});

		txtNome.textProperty().addListener(new ListenerParaMaiusculas(txtNome));
		txtCnpj.addEventFilter(KeyEvent.KEY_TYPED, new FiltroInteiro(14));
		txtCnpj.focusedProperty().addListener(new ListenerFormatarCnpj(txtCnpj));
		txtBairro.textProperty().addListener(new ListenerParaMaiusculas(txtBairro));
		txtCep.addEventFilter(KeyEvent.KEY_TYPED, new FiltroInteiro(8));
		txtCep.focusedProperty().addListener(new ListenerFormatarCep(txtCep));
		txtRua.textProperty().addListener(new ListenerParaMaiusculas(txtRua));
		txtNumero.textProperty().addListener(new ListenerParaMaiusculas(txtNumero));
		txtTelCelular.addEventFilter(KeyEvent.KEY_TYPED, new FiltroFone());
		txtTelCelular.focusedProperty().addListener(new ListenerFormatarFone(txtTelCelular));
		txtTelComercial.addEventFilter(KeyEvent.KEY_TYPED, new FiltroFone());
		txtTelComercial.focusedProperty().addListener(new ListenerFormatarFone(txtTelComercial));
		txtTelResidencial.addEventFilter(KeyEvent.KEY_TYPED, new FiltroFone());
		txtTelResidencial.focusedProperty().addListener(new ListenerFormatarFone(txtTelResidencial));
		txtTelWhatsapp.addEventFilter(KeyEvent.KEY_TYPED, new FiltroFone());
		txtTelWhatsapp.focusedProperty().addListener(new ListenerFormatarFone(txtTelWhatsapp));
		txtEmail.addEventFilter(KeyEvent.KEY_TYPED, new FiltroEmail());
		txtEmail.textProperty().addListener(new ListenerParaMinusculas(txtEmail));
		txtEmail.focusedProperty().addListener(new ListenerValidarEmail(txtEmail));

		txtNome.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					txtCnpj.requestFocus();
					return;
				}

			}
		});

		txtCnpj.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					txtRua.requestFocus();
					return;
				}

			}
		});

		txtRua.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					txtBairro.requestFocus();
					return;
				}

			}
		});

		txtBairro.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					txtNumero.requestFocus();
					return;
				}

			}
		});

		txtNumero.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					cmbUf.requestFocus();
					return;
				}

			}
		});

		cmbUf.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					cmbCidade.requestFocus();
					return;
				}

			}
		});

		cmbCidade.setOnKeyPressed(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent event) {
				// TODO Auto-generated method stub
				if (event.getCode() == KeyCode.ENTER) {
					txtCep.requestFocus();
					return;
				}

			}
		});

	}

	@FXML
	void acaoConfirmar() throws SQLException {
		String nome = null, rua = null, bairro = null, numero = null, cidade = null, cep = null, uf = null,
				telCelular = null, telComercial = null, telResidencial = null, telWhatsapp = null, emai = null,
				emailNFS = null;

		String cnpj = null;
		String cpfFormatado = null;

		if (txtNome.getText().isEmpty()) {
			ValidationFields.checkEmptyFields(txtNome);
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Preencha o campo Nome!!!");
			dlg.showAndWait();
			txtNome.requestFocus();
			return;

		} else {

			nome = txtNome.getText();

		}
		if (txtCnpj.getText().isEmpty()) {
			cnpj = txtCnpj.getText();

		} else {
			String cpfs = txtCnpj.getText();
			cpfFormatado = cpfs;
			this.pessoaDAOPJ = new PessoaDAOPJ(conexaoLocal);
			boolean existeCadastro = pessoaDAOPJ.verificaCadastro(cpfFormatado);
			if (existeCadastro) {
				ValidationFields.checkEmptyFields(txtCnpj);
				Alert dlg = new Alert(AlertType.INFORMATION);
				dlg.setContentText("CNPJ " + txtCnpj.getText() + " Já cadastrado");
				dlg.showAndWait();
				txtCnpj.requestFocus();
				return;
			}
			cnpj = cpfFormatado;
			System.out.println("cnpj :" + cnpj);
			

		}

		if (txtRua.getText().isEmpty()) {
			rua = txtRua.getText();

		} else {

			rua = txtRua.getText();
		}

		if (txtBairro.getText().isEmpty()) {
			bairro = txtBairro.getText();

		} else {

			bairro = txtBairro.getText();
		}

		if (txtNumero.getText().isEmpty()) {
			numero = txtNumero.getText();

		} else {

			numero = txtNumero.getText();
		}

		if (cmbUf.getValue() == null) {
			uf = new String("");

		} else {

			uf = cmbUf.getValue().toString();

		}
		if (cmbCidade.getValue() == null) {
			cidade = new String("");

		} else {

			cidade = cmbCidade.getValue().toString();

		}

		if (txtCep.getText().isEmpty()) {
			cep = txtCep.getText();

		} else {

			cep = txtCep.getText();
		}

		if (txtTelCelular.getText() == null || txtTelComercial.getText() == null || txtTelResidencial.getText() == null
				|| txtTelWhatsapp.getText() == null) {
			Alert dlg = new Alert(AlertType.ERROR);
			dlg.setContentText("Preencha um dos campos Telefones!!!");
			dlg.showAndWait();
		} else {
			telCelular = txtTelCelular.getText();
			telComercial = txtTelComercial.getText();
			telResidencial = txtTelResidencial.getText();
			telWhatsapp = txtTelWhatsapp.getText();
		}

		if (txtEmail.getText().isEmpty()) {
			emai = new String("");
			emailNFS = new String("");

		} else {

			emai = txtEmail.getText();
			emailNFS = txtEmailNFS.getText();

		}

		String ativo = new String("SIM");
		String tipo = new String("PJ");

		ButtonType sim = new ButtonType("SIM", ButtonBar.ButtonData.YES);
		ButtonType nao = new ButtonType("NAO", ButtonBar.ButtonData.NO);
		Alert alert = new Alert(AlertType.INFORMATION, "Você quer mesmo cadastrar o novo cliente ?", sim, nao);

		Optional<ButtonType> result = alert.showAndWait();

		if (result.get().equals(sim)) {
			Endereco enderecos = new Endereco(null, rua, bairro, numero, cidade, uf, cep);
			this.enderecoDAO = new EnderecoDAO(conexaoLocal);
			boolean sucess = enderecoDAO.inserir(enderecos);
			if (sucess) {
				enderecos.getId();

			}

			Telefone telefones = new Telefone(null, telComercial, telCelular, telResidencial, telWhatsapp);
			this.telefoneDAO = new TelefoneDAO(conexaoLocal);
			boolean suce = telefoneDAO.inserir(telefones);
			if (suce) {
				telefones.getId();
			}

			Email emails = new Email(null, emai, emailNFS);
			this.emailDAO = new EmailDAO(conexaoLocal);
			boolean su = emailDAO.inserir(emails);
			if (su) {
				emails.getId();
			}
			Pessoa pessoa = new Pessoa(null, nome, cnpj, null, null, null, null, enderecos, telefones, emails, ativo,
					tipo);
			this.pessoaDAOPJ = new PessoaDAOPJ(conexaoLocal);
			boolean sucessos = pessoaDAOPJ.inserir(pessoa);
			System.out.println("sucesso inserir dados cliente " + sucessos);
			
			voltarTela();

		}

	}

	@FXML
	void acaoCancelar() {
		Alert alerta = new Alert(AlertType.CONFIRMATION);
		alerta.setTitle("Confirmação de Cancelamento");
		alerta.setHeaderText("Você quer mesmo cancelar ? ");
		alerta.setContentText("Todos os dados preenchidos serão perdidos \nVocê tem certeza?");
		Optional<ButtonType> escolha = alerta.showAndWait();

		if (escolha.get() == ButtonType.OK) {
			Stage stage = (Stage) btnCancelar.getScene().getWindow();
			stage.close();
		} else {

		}
	}

	public void carregaComboBoxEstados() {
		this.estadoDAO = new EstadoDAO(conexaoLocal);
		this.listaEstados = estadoDAO.listar();
		

		AutoCompleteComboBox.enableAutoComplete(cmbUf, listaEstados, Estado::getNome);
	}

	public void comboBoxCidadePorEstado() {
		Estado estadoSelecionado = cmbUf.getSelectionModel().getSelectedItem();
		if (estadoSelecionado != null) {
			this.cidadeDAO = new CidadeDAO(conexaoLocal);
			List<Cidade> listaCidades = cidadeDAO.buscarCidade(estadoSelecionado.getId());
			

			AutoCompleteComboBox.enableAutoComplete(cmbCidade, listaCidades, Cidade::getNome);
		}
	}

	public void voltarTela() {
		Stage stage = (Stage) btnCancelar.getScene().getWindow();
		stage.close();
	}

}