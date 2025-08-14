package GUI;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JButton;
import java.awt.BorderLayout;
import javax.swing.JTextField;
import javax.swing.JLabel;
import java.awt.Color;
import javax.swing.SwingConstants;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.*;

public class Principal {

	private JFrame frmPrincipal;
	private JTextField txtNome;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Principal window = new Principal();
					window.frmPrincipal.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Principal() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmPrincipal = new JFrame();
		frmPrincipal.setTitle("Tela principal");
		frmPrincipal.getContentPane().setBackground(new Color(255, 128, 192));
		frmPrincipal.setBounds(100, 100, 450, 300);
		frmPrincipal.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmPrincipal.getContentPane().setLayout(null);
		
		JButton btnClique = new JButton("OK");
		btnClique.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.out.println("Botão Clicado");
				JOptionPane.showMessageDialog(null, txtNome.getText(), "Para meu",0);
			}
		});
		btnClique.setForeground(new Color(0, 0, 0));
		btnClique.setBackground(new Color(128, 0, 255));
		btnClique.setBounds(254, 113, 95, 23);
		frmPrincipal.getContentPane().add(btnClique);
		
		txtNome = new JTextField();
		txtNome.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		txtNome.setBounds(201, 79, 148, 23);
		frmPrincipal.getContentPane().add(txtNome);
		txtNome.setColumns(10);
		
		JLabel lbNome = new JLabel("Mensagem");
		lbNome.setHorizontalAlignment(SwingConstants.RIGHT);
		lbNome.setForeground(new Color(0, 0, 0));
		lbNome.setBackground(new Color(64, 128, 128));
		lbNome.setBounds(126, 83, 51, 14);
		frmPrincipal.getContentPane().add(lbNome);
	}
}
