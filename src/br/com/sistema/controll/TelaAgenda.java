package br.com.sistema.controll;

import java.io.IOException;
import java.net.URL;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;
import java.util.Optional;

import br.com.sistema.conexao.ConexaoLocal;
import br.com.sistema.model.Agenda;
import br.com.sistema.model.dao.AgendaDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class TelaAgenda {

	@FXML
	private TableView<Agenda> tbAgenda;

	@FXML
	private TableColumn<Agenda, String> clnNome;

	@FXML
	private TableColumn<Agenda, String> clnTelefone;

	@FXML
	private TableColumn<Agenda, String> clnVeiculo;

	@FXML
	private TableColumn<Agenda, String> clnPlaca;

	@FXML
	private TableColumn<Agenda, String> clnServico;

	@FXML
	private TableColumn<Agenda, String> clnFuncionario;

	@FXML
	private TableColumn<Agenda, String> clnPeriodo;

	@FXML
	private TableColumn<Agenda, String> clnData;

	@FXML
	private Button btnAdicionar;

	@FXML
	private Button btnExcluir;

	@FXML
	private DatePicker txtData;

	@FXML
	private Button btnAtualizar;

	@FXML
	private Button btnVoltarTela;

	@FXML
	private Label txtNome;

	@FXML
	private Label txtTelefone;

	@FXML
	private Label txtVeiculo;

	@FXML
	private Label txtPlaca;

	@FXML
	private Label txtServico;

	@FXML
	private Label txtPeriodo;

	@FXML
	private Label txtFuncionario;

	@FXML
	private Label lblData;

	private AgendaDAO agendaDAO = null;
	private ConexaoLocal conexaoLocal = Principal.getConexaoLocal();
	private static Integer idAgenda;
	private Stage stage;
	private Date dataSql;

	public void initialize() {

		tbAgenda.getSelectionModel().selectedItemProperty()
				.addListener((observable, oldValue, newValue) -> selecionarAgenda((Agenda) newValue));

		tbAgenda.setOnMouseClicked(e -> {
			if (tbAgenda.getSelectionModel().getSelectedItem() == null) {
				Alert alerta = new Alert(AlertType.CONFIRMATION);
				alerta.setTitle("Confirmação de Pesquisa ");
				alerta.setHeaderText("Selecione um item da Tabela !");
				alerta.show();
			} else {
				preencherlabels();
			}
		});

		btnAdicionar.setOnAction(e -> {
			try {
				adicionar();
			} catch (IOException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		});

		btnVoltarTela.setOnAction(e -> {
			voltarTela();
		});

		btnExcluir.setOnAction(e -> {
			if (txtData.getValue() == null) {
				Alert alerta = new Alert(AlertType.CONFIRMATION);
				alerta.setTitle("Confirmação de EXCLUSÃO ");
				alerta.setHeaderText("Selecione uma data de pesquisa !");
				alerta.show();
				txtData.requestFocus();
				return;
			} else {
				if (tbAgenda.getSelectionModel().getSelectedItem() != null) {
					excluir();

				} else {
					Alert alerta = new Alert(AlertType.CONFIRMATION);
					alerta.setTitle("Confirmação de EXCLUSÃO ");
					alerta.setHeaderText("Selecione um item da Tabela para excluir !");
					alerta.show();
				}
			}
		});

		btnAtualizar.setOnAction(e -> {
			atualizarTabela();
		});
	}

	private void excluir() {
		Date dataAtual = new Date();
		System.out.println("data Hoje : " + dataAtual);
		Date dataRecebida = new Date();
		dataRecebida = buscarDataBanco(idAgenda);
		System.out.println("dataRecebdida : " + dataRecebida);

		if (dataRecebida.getTime() <= dataAtual.getTime()) {
			Alert alerta = new Alert(AlertType.WARNING);
			alerta.setTitle("Confirmação de EXCLUSÃO ");
			alerta.setHeaderText(
					"Acesso negado ! \nVoc� não tem permissao para excluir reservas inferiores a data atual ");
			alerta.showAndWait();
		} else {
			Alert alerta = new Alert(AlertType.CONFIRMATION);
			alerta.setTitle("Confirmação de CANCELAMENTO ");
			alerta.setHeaderText("Voc� quer mesmo Excluir a reserva Agendada ? ");
			alerta.setContentText("A Reserva ser� EXCLUIDA!" + "\nVoc� tem certeza ?");
			Optional<ButtonType> escolha = alerta.showAndWait();
			dataSql = java.sql.Date.valueOf(txtData.getValue());

			Agenda agenda = new Agenda(idAgenda, null, null, null, null, null, null, null, null, null);

			if (escolha.get() == ButtonType.OK) {
				this.agendaDAO = new AgendaDAO(conexaoLocal);
				boolean sucesso = agendaDAO.apagar(agenda);
				System.out.println("sucesso : " + sucesso);
				ObservableList<Agenda> observa = FXCollections
						.observableArrayList(agendaDAO.listarTodos((java.sql.Date) dataSql));
				tbAgenda.setItems(observa);

			}
		}
	}

	private void voltarTela() {
		stage = (Stage) btnVoltarTela.getScene().getWindow();
		stage.close();
	}

	public void selecionarAgenda(Agenda agenda) {
		if (agenda != null) {
			idAgenda = Integer.valueOf(agenda.getId());
			System.out.println("idAgenda : " + idAgenda);

		}
	}

	private void adicionar() throws IOException {

		Stage stage = new Stage();
		Image image = new Image("/br/com/sistema/icones/ordem de servico.jpg");

		stage.setTitle("Sistema Ordem de Serviço");
		stage.getIcons().add(image);
		URL FXML = this.getClass().getResource("/br/com/sistema/view/TelaAdicionarAgenda.fxml");

		Parent painel = (Parent) FXMLLoader.load(FXML);
		stage.setScene(new Scene(painel));
		stage.initModality(Modality.APPLICATION_MODAL);
		stage.show();
		stage.setResizable(false);
	}

	private void atualizarTabela() {

		if (txtData.getValue() == null) {
			ValidationFields.checkEmptyFields(txtData);
			Alert dlg = new Alert(AlertType.INFORMATION);
			dlg.setContentText("Voc� esqueceu de selecionar a Data !!!");
			dlg.showAndWait();
			txtData.requestFocus();
			return;
		} else {
			Date data = null;
			data = java.sql.Date.valueOf(txtData.getValue());
			this.agendaDAO = new AgendaDAO(conexaoLocal);
			clnNome.setCellValueFactory(new PropertyValueFactory<Agenda, String>("nomeCLiente"));
			clnTelefone.setCellValueFactory(new PropertyValueFactory<Agenda, String>("telefone"));
			clnVeiculo.setCellValueFactory(new PropertyValueFactory<Agenda, String>("veiculo"));
			clnPlaca.setCellValueFactory(new PropertyValueFactory<Agenda, String>("placa"));
			clnServico.setCellValueFactory(new PropertyValueFactory<Agenda, String>("servico"));
			clnPeriodo.setCellValueFactory(new PropertyValueFactory<Agenda, String>("periodo"));
			clnFuncionario.setCellValueFactory(new PropertyValueFactory<Agenda, String>("funcionario"));
			clnData.setCellValueFactory(new PropertyValueFactory<Agenda, String>("data"));
			ObservableList<Agenda> lista = FXCollections
					.observableArrayList(agendaDAO.listarTodos((java.sql.Date) data));
			tbAgenda.setItems(lista);

		}

	}

	public void preencherlabels() {
		this.agendaDAO = new AgendaDAO(conexaoLocal);
		for (Agenda agenda : agendaDAO.listarTodos(idAgenda)) {
			txtNome.setText(agenda.getNomeCLiente());
			txtTelefone.setText(agenda.getTelefone());
			txtVeiculo.setText(agenda.getVeiculo());
			txtPlaca.setText(agenda.getPlaca());
			txtServico.setText(agenda.getServico());
			txtPeriodo.setText(agenda.getPeriodo());
			txtFuncionario.setText(agenda.getFuncionario());
			lblData.setText(agenda.getData());
		}

	}

	public Date buscarDataBanco(Integer id) {
		String sql = "SELECT * FROM agenda WHERE id = " + id + "";
		Date data = null;

		try {
			PreparedStatement cmd = conexaoLocal.getConexao().prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();

			if (rs.next()) {
				data = rs.getDate("dataAgendada");
			}

			cmd.close();

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return data;
	}
}
