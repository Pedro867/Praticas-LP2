import java.awt.FlowLayout;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class TabelaGUI extends JFrame {

	private static final long serialVersionUID = 1L;
	private ArrayList<Pessoa> dados;
	private int index = 0;

	private JTextField matriculaField;
	private JTextField nomeField;
	private JTextField emailField;
	private JTextField senhaField;
	private JTextField cargoField;
	private JTextField turmaField;
	private JTextField setorField;

	public TabelaGUI() {
		// Configura��o inicial da janela
		setTitle("Tabela");
		setSize(600, 400);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setLocationRelativeTo(null);

		carregaPessoas();

		// Configurar layout
		setLayout(new FlowLayout(FlowLayout.LEFT));

		add(new JLabel("Matricula:"));
		matriculaField = new JTextField(50);
		add(matriculaField);

		add(new JLabel("Nome:"));
		nomeField = new JTextField(50);
		add(nomeField);

		add(new JLabel("Email:"));
		emailField = new JTextField(50);
		add(emailField);

		add(new JLabel("Senha:"));
		senhaField = new JTextField(50);
		add(senhaField);

		add(new JLabel("Cargo:"));
		cargoField = new JTextField(50);
		add(cargoField);

		add(new JLabel("Turma:"));
		turmaField = new JTextField(50);
		add(turmaField);

		add(new JLabel("Setor:"));
		setorField = new JTextField(50);
		add(setorField);

		JButton prevButton = new JButton("Anterior");
		prevButton.addActionListener(e -> mostrarAnterior());
		add(prevButton);

		JButton nextButton = new JButton("Proximo");
		nextButton.addActionListener(e -> mostrarProximo());
		add(nextButton);

		JButton updateButton = new JButton("Atualizar");
		updateButton.addActionListener(e -> atualizarDado());
		add(updateButton);

		JButton deleteButton = new JButton("Deletar");
		deleteButton.addActionListener(e -> deletarDado());
		add(deleteButton);

		// Mostrar o primeiro dado
		mostrarDado();
	}

	private void carregaPessoas() {
		// Carregar dados do arquivo
		dados = DaoProxy.getInstance().getAllPessoas();
	}

	private void mostrarDado() {
		if (!dados.isEmpty() && index < dados.size() && index >= 0) {
			String matricula = String.valueOf(dados.get(0).getMatricula());
			String nome = dados.get(index).getNome();
			String email = dados.get(index).getEmail();
			String senha = dados.get(index).getSenha();
			String cargo = dados.get(index).getCargo();
			String turma = dados.get(index).getTurma();
			String setor = dados.get(index).getSetor();
			matriculaField.setText(matricula);
			nomeField.setText(nome);
			emailField.setText(email);
			senhaField.setText(senha);
			cargoField.setText(cargo);
			turmaField.setText(turma);
			setorField.setText(setor);
		}
	}

	private void mostrarAnterior() {
		if (index > 0) {
			index--;
			mostrarDado();
		}
	}

	private void mostrarProximo() {
		if (index < dados.size() - 1) {
			index++;
			mostrarDado();
		}
	}

	private void atualizarDado() {
		if (!dados.isEmpty() && index < dados.size() && index >= 0) {
			String[] dado = new String[7];
			dado[0] = matriculaField.getText();
			dado[1] = nomeField.getText();
			dado[2] = emailField.getText();
			dado[3] = senhaField.getText();
			dado[4] = cargoField.getText();
			dado[5] = turmaField.getText();
			dado[6] = setorField.getText();
			Pessoa pessoaAux = new Pessoa(Integer.parseInt(dado[0]), dado[1], dado[2], dado[3], dado[4], dado[5], dado[6]);
			DaoProxy.getInstance().updatePessoa(index, pessoaAux);
			carregaPessoas();
		}
	}

	private void deletarDado() {
		if (!dados.isEmpty() && index < dados.size() && index >= 0) {
			dados.remove(index);
			if (index > 0) {
				DaoProxy.getInstance().deletePessoa(index);
				index--;
			}
			mostrarDado();
		}
	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			new TabelaGUI().setVisible(true);
		});
	}
}
