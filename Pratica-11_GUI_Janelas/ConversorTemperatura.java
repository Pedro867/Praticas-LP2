import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class ConversorTemperatura extends JFrame {

	private JLabel jlabel1, jlabel2;
	protected JTextField jtext;
	private JButton jbutton;
	private Float fahrenheit = 0.0f;

	public ConversorTemperatura (String titulo) {
		super(titulo);
		setLayout(new FlowLayout());

		jtext = new JTextField("0", 15);
		jbutton = new JButton("Convert");
        jlabel1 = new JLabel("Celsius");
        jlabel2 = new JLabel(fahrenheit + " Fahrenheit");

		add(jtext);
		add(jlabel1);
		add(jbutton);
		add(jlabel2);

		TextFieldHandler handler = new TextFieldHandler();

		jtext.addActionListener(handler);
		jbutton.addActionListener(handler);
	}

	private class TextFieldHandler implements ActionListener {

		@Override
		public void actionPerformed(ActionEvent event) {			
			if (event.getSource() == jbutton) {
				fahrenheit = (float)(Integer.parseInt(jtext.getText()) * 9/5) + 32;	
				jlabel2.setText(fahrenheit.toString() + " Fahrenheit");
			}
		}
	}
	
	public static void main(String[] args) {
		ConversorTemperatura my = new ConversorTemperatura("Teste de Janela");
		my.setSize(300,130);
		my.setVisible(true);
	}

}
