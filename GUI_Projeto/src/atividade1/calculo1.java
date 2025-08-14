package atividade1;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class calculo1 {

	private JFrame frmSoma;
	private JTextField txtN1;
	private JTextField txtN2;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					calculo1 window = new calculo1();
					window.frmSoma.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public calculo1() {
		initialize();
		//tamnho da tela (frame)
		this.frmSoma.setSize(484,281);
		
		
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmSoma = new JFrame();
		frmSoma.setResizable(false);
		frmSoma.setBounds(100, 100, 450, 300);
		frmSoma.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmSoma.getContentPane().setLayout(null);
		
		txtN1 = new JTextField();
		txtN1.setText("Digite o primeiro valor");
		txtN1.setBounds(223, 86, 86, 20);
		frmSoma.getContentPane().add(txtN1);
		txtN1.setColumns(10);
		
		txtN2 = new JTextField();
		txtN2.setText("Digite o segundo valor");
		txtN2.setBounds(223, 125, 86, 20);
		frmSoma.getContentPane().add(txtN2);
		txtN2.setColumns(10);
		
		JLabel lblN1 = new JLabel("Número 1:");
		lblN1.setBounds(38, 89, 78, 14);
		frmSoma.getContentPane().add(lblN1);
		
		JLabel lblN2 = new JLabel("Número 2:");
		lblN2.setBounds(38, 128, 62, 14);
		frmSoma.getContentPane().add(lblN2);
		
		//Botão para somar
		JButton btnCalcular = new JButton("Calcula Soma");
		btnCalcular.setToolTipText("Soma dos valores");
		btnCalcular.addActionListener(e -> {
		
				// Pega os números dos campos de texto
				double num1 = Double.parseDouble(txtN1.getText());
				double num2 = Double.parseDouble(txtN2.getText());
				
				// Realiza a soma
				double soma = num1 + num2;
				
				// Exibe o resultado
				JOptionPane.showMessageDialog(null, "A soma dos dois números: " + soma, "Mensagem", JOptionPane.INFORMATION_MESSAGE);
			
		});
		
		btnCalcular.setBounds(223, 171, 100, 23);
		frmSoma.getContentPane().add(btnCalcular);
		
		JButton btnNewButton = new JButton("New button");
		btnNewButton.setToolTipText("Abrir segunda tela");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//esta abrindo uma segunda dela
				segundaTela st = new segundaTela();
				st.setVisible(true);
			}
		});
		btnNewButton.setBounds(349, 134, 89, 23);
		frmSoma.getContentPane().add(btnNewButton);
	}
}
