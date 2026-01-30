package View;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.Box;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import Controller.ControllerEstudantes;
import Model.Estudante;

public class Janela extends JFrame implements ActionListener{

	private static final long serialVersionUID = 1L;

	JLabel lblMatricula, lblNome, lblSerie, lblCurso;
	JTextField txtMatricula, txtNome, txtSerie, txtCurso;
	JButton btnProximo, btnAnterior;

	ControllerEstudantes controller;

	public Janela(ControllerEstudantes controller) {
		this.controller = controller;
		montaJanela();
		
		carregaDadosNaJanela();
		
		this.setSize(new Dimension(400, 200));
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setResizable(false);
		
		this.setLocationRelativeTo(null);
		this.setVisible(true);
	}

	private void carregaDadosNaJanela() {		
		Estudante estudanteAtual = controller.getEstudante();	
		txtNome.setText(String.valueOf(estudanteAtual.getMatricula()));
		txtMatricula.setText(String.valueOf(estudanteAtual.getMatricula()));
		txtSerie.setText(String.valueOf(estudanteAtual.getSerie()));
		txtCurso.setText(estudanteAtual.getTurma());
		this.setTitle(controller.getIndiceEstudante() + 1 + " - " +  estudanteAtual.getNome());
		testaLimites();
	}

	private void montaJanela() {

		lblMatricula = new JLabel("Matricula");
		txtMatricula = new JTextField(20);

		lblNome = new JLabel("Nome");
		txtNome = new JTextField(22);

		lblSerie = new JLabel("Serie");
		txtSerie = new JTextField(3);

		lblCurso = new JLabel("Curso");
		txtCurso = new JTextField(15);

		btnProximo = new JButton("Next");
		btnProximo.setPreferredSize(new Dimension(130, 26));
		btnProximo.addActionListener(this);
		
		btnAnterior = new JButton("Previus");
		btnAnterior.setPreferredSize(new Dimension(130, 26));
		btnAnterior.addActionListener(this);
		// this.setLayout();

		Box painel = Box.createVerticalBox();

		Component box = Box.createRigidArea(new Dimension(30, 30));

		// Container painel = new JPanel(new FlowLayout());

		painel.add(novaLinha(box, lblMatricula, txtMatricula));
		painel.add(novaLinha(lblNome, txtNome));
		painel.add(novaLinha(lblSerie, txtSerie, lblCurso, txtCurso));

		painel.add(novaLinha(btnAnterior, box, btnProximo));

		this.add(painel);
	}

	private JPanel novaLinha(Component... componentes) {
		return novaLinha(FlowLayout.TRAILING, componentes);
	}

	private JPanel novaLinha(int alinhamento, Component... componentes) {
		// alinhamento= FlowLayout.TRAILING;
		JPanel painel = new JPanel(new FlowLayout(alinhamento, 3, 2));
		for (Component component : componentes) {
			painel.add(component);
		}
		return painel;
	}
	

	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getActionCommand().equals(btnProximo.getActionCommand()) ) {
			controller.increaseIndex();
		}else {
			controller.decreaseIndex();
		}
		carregaDadosNaJanela();	
	}


	private void testaLimites() {
		
		String posicao = controller.testaLimites();
		if(posicao.equals("inicio")){
			btnAnterior.setEnabled(false);
			btnProximo.setEnabled(true);
			
		}else if(posicao.equals("fim")) {		
			btnAnterior.setEnabled(true);
			btnProximo.setEnabled(false);		
		}else {
			btnAnterior.setEnabled(true);
			btnProximo.setEnabled(true);
		}
		
	}

	public void setController(ControllerEstudantes controller) {
		this.controller = controller;
	}

	public static void main(String[] args) {
		ControllerEstudantes controller = new ControllerEstudantes();
		Janela view = new Janela(controller);

		controller.setView(view);
	}

}