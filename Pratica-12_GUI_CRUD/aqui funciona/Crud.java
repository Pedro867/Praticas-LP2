
import java.awt.GridLayout;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

import java.io.*;

public class Crud {

    public static void main(String[] args) {
        ManipulaArquvio arquivo = new ManipulaArquvio("dados.csv");
        criajanela(arquivo);
    }

    public static void criajanela(ManipulaArquvio arquivo) {
        SwingUtilities.invokeLater(() -> {
            LabelFrame label = new LabelFrame(arquivo);
            label.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            label.setSize(600, 600); // Ajuste o tamanho da janela
            label.setLocationRelativeTo(null);
            label.setVisible(true);
        });
    }
}

class LabelFrame extends JFrame {

    private JLabel labelNumero, labelMatricula, labelNome, labelOpcaoEscolhida;
    private JTextArea textNumero, textMatricula, textNome;
    private JPanel formPanel, buttonPanel, mainPanel;
    private JLabel[] labelVazia;
    JButton search, edit, delete, insert, clear, confirm;
    String opcaoEscolhida;
    ManipulaArquvio arquivo;

    public LabelFrame(ManipulaArquvio arquivo) {
        super("Aplicação CRUD");
        this.arquivo = arquivo;
        inicializaComponentes();
        setupActions();
    }

    public void inicializaComponentes() {
        this.setLocationRelativeTo(null);

        // --- Inicialização de JLabels e JTextAreas ---
        labelNumero = new JLabel("Número:");
        labelMatricula = new JLabel("Matrícula:");
        labelNome = new JLabel("Nome:");
        labelOpcaoEscolhida = new JLabel("Escolha uma função!");
        labelVazia = new JLabel[18];
        for (int i = 0; i < labelVazia.length; i++) {
            labelVazia[i] = new JLabel();
        }

        textNumero = new JTextArea(1, 20);
        textMatricula = new JTextArea(1, 20);
        textNome = new JTextArea(1, 20);
        disableTodos();

        // --- Inicialização de JButtons ---
        insert = new JButton("Criar");
        search = new JButton("Procurar");
        edit = new JButton("Editar");
        delete = new JButton("Deletar");
        confirm = new JButton("Confirmar");
        clear = new JButton("Limpar");

        formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(8, 3, 100, 30));
        // 1
        formPanel.add(labelVazia[1]);
        formPanel.add(labelOpcaoEscolhida);
        formPanel.add(labelVazia[2]);
        // 2
        formPanel.add(labelVazia[3]);
        formPanel.add(labelNumero);
        formPanel.add(labelVazia[4]);
        // 3
        formPanel.add(labelVazia[5]);
        formPanel.add(textNumero);
        formPanel.add(labelVazia[6]);
        // 4
        formPanel.add(labelVazia[7]);
        formPanel.add(labelMatricula);
        formPanel.add(labelVazia[8]);
        // 5
        formPanel.add(labelVazia[9]);
        formPanel.add(textMatricula);
        formPanel.add(labelVazia[10]);
        // 6
        formPanel.add(labelVazia[11]);
        formPanel.add(labelNome);
        formPanel.add(labelVazia[12]);
        // 7
        formPanel.add(labelVazia[13]);
        formPanel.add(textNome);
        formPanel.add(labelVazia[14]);
        //8
        formPanel.add(labelVazia[15]);
        formPanel.add(labelVazia[16]);
        formPanel.add(labelVazia[17]);

        buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(2, 3, 20, 20));
        buttonPanel.add(insert);
        buttonPanel.add(search);
        buttonPanel.add(edit);
        buttonPanel.add(delete);
        buttonPanel.add(confirm);
        buttonPanel.add(clear);

        mainPanel = (JPanel) this.getContentPane();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        mainPanel.setVisible(true);
    }

    public void setupActions() {
        ButtonHandler handler = new ButtonHandler();
        insert.addActionListener(handler);
        search.addActionListener(handler);
        edit.addActionListener(handler);
        delete.addActionListener(handler);
        clear.addActionListener(handler);
    }

    public void recarregaMainPanel() {
        mainPanel.revalidate();
        mainPanel.repaint();
    }

    public void enableNome() {
        textNumero.setEnabled(false);
        textMatricula.setEnabled(false);
        textNome.setEnabled(true);
        textNumero.setBackground(Color.LIGHT_GRAY);
        textMatricula.setBackground(Color.LIGHT_GRAY);
        textNome.setBackground(Color.CYAN);
    }

    public void enableTodos() {
        textNumero.setEnabled(true);
        textMatricula.setEnabled(true);
        textNome.setEnabled(true);
        textNumero.setBackground(Color.CYAN);
        textMatricula.setBackground(Color.CYAN);
        textNome.setBackground(Color.CYAN);
    }

    public void disableTodos() {
        textNumero.setEnabled(false);
        textMatricula.setEnabled(false);
        textNome.setEnabled(false);
        textNumero.setBackground(Color.LIGHT_GRAY);
        textMatricula.setBackground(Color.LIGHT_GRAY);
        textNome.setBackground(Color.LIGHT_GRAY);
    }

    private class ButtonHandler implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent event) {
            if (event.getSource() == insert) {
                labelOpcaoEscolhida.setText("Função escolhida: Criar");
                opcaoEscolhida = "criar";
                enableTodos();
            } else if (event.getSource() == search) {
                labelOpcaoEscolhida.setText("Função escolhida: Procurar");
                opcaoEscolhida = "procurar";
                enableNome();
            } else if (event.getSource() == edit) {
                labelOpcaoEscolhida.setText("Função escolhida: Editar");
                opcaoEscolhida = "editar";
                enableTodos();
            } else if (event.getSource() == delete) {
                labelOpcaoEscolhida.setText("Função escolhida: Deletar");
                opcaoEscolhida = "deletar";
                enableNome();
            } else if (event.getSource() == confirm) {
                if (opcaoEscolhida.equals("procurar")){
                    leAluno(textNome.getText());
                }
            } else if (event.getSource() == clear) {
                labelOpcaoEscolhida = new JLabel("Escolha uma função!");
                disableTodos();
                textNumero.setText("");
                textMatricula.setText("");
                textNome.setText("");
            }
            recarregaMainPanel();
            //leAluno(search.getText());
        }
    }

    // NAO FUNCIONA
    public void leAluno(String nome) {
        String[] split;
        if ((split = arquivo.leLinha(nome)) != null) {
            System.out.println(split.length);
            textNumero.setText(split[0]);
            textMatricula.setText(split[1]);
            System.out.println("Achei" + split[0]);
        } else {
            System.out.println("Nome não existe!");
        }
    }
}

class ManipulaArquvio {

    String fileName;
    String split[];

    public ManipulaArquvio(String nome) {
        fileName = nome;
    }

    public String[] leLinha(String nome) {
        try {
            FileReader fr = new FileReader(fileName);
            BufferedReader in = new BufferedReader(fr);
            String line = in.readLine();
            String aux;
            while (line != null) {
                if (line.contains(nome)) {
                    split = line.split(",");
                    return split;
                }
                line = in.readLine();
            }
            in.close();
        } catch (FileNotFoundException e) {
            System.out.println("Arquivo \"" + fileName + "\" não existe.");
        } catch (IOException e) {
            System.out.println("Erro na leitura do arquivo " + fileName + ".");
        }

        return null;
    }
}
