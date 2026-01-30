
import java.awt.*;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Date;

public class HierarquiaBiblioteca {

    public static void main(String[] args) {
        //atividade1();
        atividade2();
    }

    public static void atividade1() {
        Date data1 = new Date(1);
        Filme filme = new Filme(1, 1000, "Alisson Rodrigo: o filme", "Digital", "Alisson", data1, "CEFET");
        itemInfo(filme);
    }

    public static void itemInfo(Gravacao item) {
        System.out.println(item.toString());
    }

    public static void atividade2() {
        SwingUtilities.invokeLater(() -> {
            Janela janela = new Janela();
            janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            janela.setSize(600, 600); // Ajuste o tamanho da janela
            janela.setLocationRelativeTo(null);
            janela.setVisible(true);
        });
    }
}

class Janela extends JFrame {

    private JLabel tituloTotal, titulo, midia, diretor, dataDeLancamento, distribuidor, version, plataforma, labelVazia;
    private JTextArea inputTitulo, inputMidia, inputDiretor, inputDataDeLancamento, inputDistribuidor, inputVersion, inputPlataforma;
    private JRadioButton radioFilme, radioSoftware;
    private JPanel mainPanel;
    JButton adicionar, limpar;

    public Janela() {
        super("Aplicação CRUD");
        inicializaComponentes();
        setupActions();
    }

    public void inicializaComponentes() {
        this.setLocationRelativeTo(null);

        // --- Inicialização de JLabels e JTextAreas ---
        tituloTotal = new JLabel("Livraria");
        titulo = new JLabel("Titulo:");
        midia = new JLabel("Midia:");
        diretor = new JLabel("Diretor:");
        dataDeLancamento = new JLabel("Data de Lançamento:");
        distribuidor = new JLabel("Distribuidor:");
        version = new JLabel("Version:");
        plataforma = new JLabel("Plataforma:");
        labelVazia = new JLabel();

        inputTitulo = new JTextArea(1, 20);
        inputMidia = new JTextArea(1, 20);
        inputDiretor = new JTextArea(1, 20);
        inputDataDeLancamento = new JTextArea(1, 20);
        inputDistribuidor = new JTextArea(1, 20);
        inputVersion = new JTextArea(1, 20);
        inputPlataforma = new JTextArea(1, 20);

        disableTodos();

        // --- Inicialização de JButtons ---
        adicionar = new JButton("Adicionar");
        limpar = new JButton("Limpar");

        radioFilme = new JRadioButton("Filme");
        radioSoftware = new JRadioButton("Software");
        ButtonGroup group = new ButtonGroup();
        group.add(radioFilme);
        group.add(radioSoftware);

        mainPanel = (JPanel) this.getContentPane();
        mainPanel.setLayout(new GridLayout(10, 2, 30,10));
        mainPanel.setVisible(true);

        mainPanel.add(tituloTotal);
        mainPanel.add(labelVazia);

        mainPanel.add(titulo);
        mainPanel.add(inputTitulo);

        mainPanel.add(midia);
        mainPanel.add(inputMidia);

        mainPanel.add(radioFilme);
        mainPanel.add(radioSoftware);

        mainPanel.add(diretor);
        mainPanel.add(inputDiretor);

        mainPanel.add(dataDeLancamento);
        mainPanel.add(inputDataDeLancamento);

        mainPanel.add(distribuidor);
        mainPanel.add(inputDistribuidor);

        mainPanel.add(version);
        mainPanel.add(inputVersion);

        mainPanel.add(plataforma);
        mainPanel.add(inputPlataforma);

        mainPanel.add(adicionar);
        mainPanel.add(limpar);
    }

    public void setupActions() {
        ButtonHandler handler = new ButtonHandler();
        adicionar.addActionListener(handler);
        limpar.addActionListener(handler);
        radioFilme.addActionListener(handler);
        radioSoftware.addActionListener(handler);
    }

    public void recarregaMainPanel() {
        mainPanel.revalidate();
        mainPanel.repaint();
    }

    public void enableFilme() {
        inputTitulo.setEnabled(false);
        inputMidia.setEnabled(false);
        inputDiretor.setEnabled(false);
        inputDataDeLancamento.setEnabled(false);
        inputDistribuidor.setEnabled(false);
        inputVersion.setEnabled(false);
        inputPlataforma.setEnabled(false);

        inputDiretor.setBackground(Color.CYAN);
        inputDataDeLancamento.setBackground(Color.CYAN);
        inputDistribuidor.setBackground(Color.LIGHT_GRAY);
        inputVersion.setBackground(Color.LIGHT_GRAY);
        inputPlataforma.setBackground(Color.LIGHT_GRAY);
    }

    public void enableSoftware() {
        inputDiretor.setEnabled(false);
        inputDataDeLancamento.setEnabled(false);
        inputDistribuidor.setEnabled(false);
        inputVersion.setEnabled(true);
        inputPlataforma.setEnabled(true);

        inputDiretor.setBackground(Color.LIGHT_GRAY);
        inputDataDeLancamento.setBackground(Color.LIGHT_GRAY);
        inputDistribuidor.setBackground(Color.CYAN);
        inputVersion.setBackground(Color.CYAN);
        inputPlataforma.setBackground(Color.CYAN);
    }

    public void disableTodos() {
        inputTitulo.setEnabled(true);
        inputMidia.setEnabled(true);
        inputDiretor.setEnabled(false);
        inputDataDeLancamento.setEnabled(false);
        inputDistribuidor.setEnabled(false);
        inputVersion.setEnabled(false);
        inputPlataforma.setEnabled(false);

        inputTitulo.setBackground(Color.CYAN);
        inputMidia.setBackground(Color.CYAN);
        inputDiretor.setBackground(Color.LIGHT_GRAY);
        inputDataDeLancamento.setBackground(Color.LIGHT_GRAY);
        inputDistribuidor.setBackground(Color.LIGHT_GRAY);
        inputVersion.setBackground(Color.LIGHT_GRAY);
        inputPlataforma.setBackground(Color.LIGHT_GRAY);
    }

    private class ButtonHandler implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent event) {
            if (event.getSource() == adicionar) {

            } else if (event.getSource() == radioFilme) {
                enableFilme();
            } else if(event.getSource() == radioSoftware) {
                enableSoftware();
            } else if (event.getSource() == limpar) {
                disableTodos();
                inputTitulo.setText("");
                inputMidia.setText("");
                inputDiretor.setText("");
                inputDataDeLancamento.setText("");
                inputDistribuidor.setText("");
                inputVersion.setText("");
                inputPlataforma.setText("");
            }
            recarregaMainPanel();
        }
    }
}
