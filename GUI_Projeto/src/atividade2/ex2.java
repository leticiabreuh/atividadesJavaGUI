package atividade2;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Font;
import java.awt.Color;
import javax.swing.JTextArea;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;

public class ex2 {

	private JFrame fmrCalculo;
	private JTextField txtValor1;
	private JTextField txtResultado;
	private JTextField txtValor2;

	//variaveis global, que se usa no program ao todo
	double num1, num2, calculo;
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ex2 window = new ex2();
					window.fmrCalculo.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public ex2() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		fmrCalculo = new JFrame();
		fmrCalculo.setBounds(100, 100, 450, 300);
		fmrCalculo.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		fmrCalculo.getContentPane().setLayout(null);
		
		JLabel lblN1 = new JLabel("Número 1 :");
		lblN1.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblN1.setBounds(10, 37, 99, 20);
		fmrCalculo.getContentPane().add(lblN1);
		
		JLabel lblN2 = new JLabel("Numero 2 :");
		lblN2.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblN2.setBounds(10, 88, 71, 19);
		fmrCalculo.getContentPane().add(lblN2);
		
		txtValor1 = new JTextField();
		txtValor1.setToolTipText("Digite o segundo valor");
		txtValor1.setBounds(117, 35, 140, 28);
		fmrCalculo.getContentPane().add(txtValor1);
		txtValor1.setColumns(10);
		
		JLabel lblResultado = new JLabel("Resultado da ");
		lblResultado.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblResultado.setBounds(23, 190, 86, 14);
		fmrCalculo.getContentPane().add(lblResultado);
		
		//Botão para somar
		JButton btnSoma = new JButton("SOMA");
		btnSoma.setToolTipText("Soma dos valores");
		btnSoma.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				num1 = Double.parseDouble(txtValor1.getText());
				num2 = Double.parseDouble(txtValor2.getText());
				calculo = num1 + num2;
				
				lblResultado.setText("Resultado da Soma:");
				txtResultado.setText(String.format("%.1f", calculo));
				
				
			}
		});
		btnSoma.setBounds(299, 14, 108, 23);
		fmrCalculo.getContentPane().add(btnSoma);
		
		//Botão para subtrair
		JButton btnSbtrair = new JButton("SUBTRAI");
		btnSbtrair.setToolTipText("Subtrai os valores");
		btnSbtrair.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				num1 = Double.parseDouble(txtValor1.getText());
				num2 = Double.parseDouble(txtValor2.getText());
				calculo = num1 - num2;
				
				lblResultado.setText("Resultado da Soma:");
				txtResultado.setText(String.format("%.2f", calculo));
			}
		});
		btnSbtrair.setBounds(299, 51, 108, 23);
		fmrCalculo.getContentPane().add(btnSbtrair);
		
		//Botão para multiplicar
		JButton btnMultiplica = new JButton("MULTIPLICA");
		btnMultiplica.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				num1 = Double.parseDouble(txtValor1.getText());
				num2 = Double.parseDouble(txtValor2.getText());
				calculo = num1 * num2;
				
				lblResultado.setText("Resultado da Soma:");
				txtResultado.setText(String.format("%.2f", calculo));
			}
		});
		btnMultiplica.setToolTipText("Multiplica os valores");
		btnMultiplica.setBounds(299, 88, 108, 23);
		fmrCalculo.getContentPane().add(btnMultiplica);
		
		//Botão para dividir
		JButton btnDivide = new JButton("DIVIDE");
		btnDivide.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				 num1 = Double.parseDouble(txtValor1.getText());
				num2 = Double.parseDouble(txtValor2.getText());
				calculo = num1 / num2;
				
				lblResultado.setText("Resultado da Soma:");
				txtResultado.setText(String.format("%.2f", calculo));
			}
		});
		btnDivide.setToolTipText("Divide os valores");
		btnDivide.setBounds(299, 125, 108, 23);
		fmrCalculo.getContentPane().add(btnDivide);
		
		//Botão para limpar
		JButton btnLimpar = new JButton("LIMPA");
		btnLimpar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				txtValor1.setText("");
				txtValor2.setText("");
				txtResultado.setToolTipText("");
				
			}
		});
		btnLimpar.setToolTipText("Limpa valores");
		btnLimpar.setBounds(299, 162, 108, 23);
		fmrCalculo.getContentPane().add(btnLimpar);
		
		JButton btnSair = new JButton("SAIR");
		btnSair.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
				
			}
		});
		btnSair.setForeground(new Color(0, 0, 0));
		btnSair.setBackground(new Color(255, 255, 255));
		btnSair.setToolTipText("Sair das telas");
		btnSair.setBounds(299, 199, 108, 42);
		fmrCalculo.getContentPane().add(btnSair);
		
		txtResultado = new JTextField();
		txtResultado.setEditable(false);
		txtResultado.setToolTipText("Resultado");
		txtResultado.setBounds(117, 203, 131, 45);
		fmrCalculo.getContentPane().add(txtResultado);
		txtResultado.setColumns(10);
		

		txtValor2 = new JTextField();
		txtValor2.setToolTipText("Digite o segundo valor");
		txtValor2.setColumns(10);
		txtValor2.setBounds(117, 79, 140, 28);
		fmrCalculo.getContentPane().add(txtValor2);
		
		JComboBox comboBox = new JComboBox();
		comboBox.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(comboBox.getSelectedItem()=="Somar") {
					fmrCalculo.getContentPane().setBackground(Color.BLUE);
					
				}
				if(comboBox.getSelectedItem()=="Dividir") {
					fmrCalculo.getContentPane().setBackground(Color.green);
				}
				if(comboBox.getSelectedItem()=="Subtrair") {
					fmrCalculo.getContentPane().setBackground(Color.YELLOW);
				}
				
			}
		});
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"Somar", "Subtrair", "Dividir"}));
		comboBox.setBounds(10, 125, 76, 22);
		fmrCalculo.getContentPane().add(comboBox);
		
		JButton btnMudar = new JButton("Mudar de Cor");
		btnMudar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(comboBox.getSelectedItem()=="Somar") {
					fmrCalculo.getContentPane().setBackground(Color.BLACK);
					
				}
				if(comboBox.getSelectedItem()=="Dividir") {
					fmrCalculo.getContentPane().setBackground(Color.green);
				}
				if(comboBox.getSelectedItem()=="Subtrair") {
					fmrCalculo.getContentPane().setBackground(Color.YELLOW);
				}
				
				
			}
		});
		btnMudar.setBounds(99, 125, 131, 23);
		fmrCalculo.getContentPane().add(btnMudar);
	}
}
