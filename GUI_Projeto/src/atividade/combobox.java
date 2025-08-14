package atividade;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.Color;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JFormattedTextField;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class combobox {

	private JFrame frmModelos;
	private JTextField txtMontadora;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					combobox window = new combobox();
					window.frmModelos.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public combobox() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmModelos = new JFrame();
		frmModelos.setBounds(100, 100, 450, 300);
		frmModelos.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmModelos.getContentPane().setLayout(null);
		
		JLabel lblFrase = new JLabel("Modelos Poupulares Brasileiros");
		lblFrase.setForeground(new Color(0, 64, 128));
		lblFrase.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblFrase.setBounds(91, 22, 223, 14);
		frmModelos.getContentPane().add(lblFrase);
		
		JLabel lblModelo = new JLabel("Modelo:");
		lblModelo.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblModelo.setForeground(new Color(255, 0, 0));
		lblModelo.setBounds(91, 47, 57, 14);
		frmModelos.getContentPane().add(lblModelo);
		
		JComboBox cmbModelo = new JComboBox();
		cmbModelo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(cmbModelo.getSelectedItem()=="Gol") {
					txtMontadora.setText("Volkswagem");
				}
				if(cmbModelo.getSelectedItem()=="Corsa") {
					txtMontadora.setText("Chetvrolet");
				}
				if(cmbModelo.getSelectedItem()=="Palio") {
					txtMontadora.setText("Fiat");
				}
			}
		});
		cmbModelo.setModel(new DefaultComboBoxModel(new String[] {"--", "Gol", "Corsa", "Palio"}));
		cmbModelo.setBounds(91, 72, 223, 22);
		frmModelos.getContentPane().add(cmbModelo);
		
		JLabel lblMontadora = new JLabel("Montadora:");
		lblMontadora.setForeground(Color.RED);
		lblMontadora.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblMontadora.setBounds(91, 124, 71, 14);
		frmModelos.getContentPane().add(lblMontadora);
		
		txtMontadora = new JTextField();
		txtMontadora.setEditable(false);
		txtMontadora.setBounds(91, 141, 223, 20);
		frmModelos.getContentPane().add(txtMontadora);
		txtMontadora.setColumns(10);
		
		JButton bntLimpar = new JButton("Limpar");
		bntLimpar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				txtMontadora.setText("");
				
			}
		});
		bntLimpar.setBounds(91, 189, 89, 23);
		frmModelos.getContentPane().add(bntLimpar);
		
		JButton btnSair = new JButton("Sair");
		btnSair.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});
		btnSair.setBounds(205, 189, 89, 23);
		frmModelos.getContentPane().add(btnSair);
	}
}
