package poupanca;

import java.awt.EventQueue;

import javax.swing.JFrame;
import java.awt.Color;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Principal {

	private JFrame frmPoupanca;
	private JTextField txtJuros;
	private JTextField textAnos;
	private JTextField txtDeposito;
	private JTextField txtPoupado;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Principal window = new Principal();
					window.frmPoupanca.setVisible(true);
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
		
		this.frmPoupanca.setTitle("Novo nome");
		// this.fmmPoupanca.getContentPane().setBackground(Color.green);
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmPoupanca = new JFrame();
		frmPoupanca.getContentPane().setBackground(new Color(192, 192, 192));
		frmPoupanca.getContentPane().setForeground(new Color(192, 192, 192));
		frmPoupanca.setBounds(100, 100, 450, 300);
		frmPoupanca.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmPoupanca.getContentPane().setLayout(null);
		
		txtJuros = new JTextField();
		txtJuros.setBounds(210, 60, 214, 25);
		frmPoupanca.getContentPane().add(txtJuros);
		txtJuros.setColumns(10);
		
		JLabel lbJuros = new JLabel("Juros ao mês %:");
		lbJuros.setBounds(10, 65, 99, 14);
		frmPoupanca.getContentPane().add(lbJuros);
		
		JLabel lbAnos = new JLabel("Num. de anos:");
		lbAnos.setBounds(10, 96, 99, 14);
		frmPoupanca.getContentPane().add(lbAnos);
		
		JLabel lbDepsito = new JLabel("Depósito mensal R$:");
		lbDepsito.setBounds(10, 125, 99, 14);
		frmPoupanca.getContentPane().add(lbDepsito);
		
		JLabel lbTotal = new JLabel("Total poupado R$:");
		lbTotal.setBounds(10, 163, 99, 14);
		frmPoupanca.getContentPane().add(lbTotal);
		
		textAnos = new JTextField();
		textAnos.setColumns(10);
		textAnos.setBounds(210, 91, 214, 25);
		frmPoupanca.getContentPane().add(textAnos);
		
		txtDeposito = new JTextField();
		txtDeposito.setColumns(10);
		txtDeposito.setBounds(210, 120, 214, 25);
		frmPoupanca.getContentPane().add(txtDeposito);
		
		txtPoupado = new JTextField();
		txtPoupado.setEnabled(false);
		txtPoupado.setEditable(false);
		txtPoupado.setColumns(10);
		txtPoupado.setBounds(210, 158, 214, 25);
		frmPoupanca.getContentPane().add(txtPoupado);
		
		JButton btnOk = new JButton("OK");
		btnOk.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				double juros = Double.parseDouble(txtJuros.getText());
				int anos = Integer.parseInt(textAnos.getText());
				double deposito = Double.parseDouble(txtDeposito.getText());
				double total = 0;
				
				double taxa = juros / 100;
				int meses = anos * 12;
				for(int m = 1; m <= meses; m++) {
					total = total * (1 + taxa);
					total += deposito;
				}
				txtPoupado.setText(String.format("%.2f",total));
				 
				
				 
			}
		});
		btnOk.setBounds(210, 222, 214, 28);
		frmPoupanca.getContentPane().add(btnOk);
		
		JButton btnNewButton = new JButton("Soma");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				double num1, num2, num3, soma;
				
				num1 = Double.parseDouble(JOptionPane.showInputDialog("Digite o primeiro numero:"));
				num2 = Double.parseDouble(JOptionPane.showInputDialog("Digite o primeiro numero:"));
				
				soma = num1 + num2;
				
				JOptionPane.showMessageDialog(null,"Resultado"+soma, "Soma", 1);
			}
		});
		btnNewButton.setBounds(20, 225, 89, 23);
		frmPoupanca.getContentPane().add(btnNewButton);
	}
}
