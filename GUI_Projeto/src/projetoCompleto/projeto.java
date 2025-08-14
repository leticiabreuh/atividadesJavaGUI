package projetoCompleto;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.event.AncestorEvent;
import javax.swing.event.AncestorListener;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.JSeparator;
import javax.swing.JCheckBox;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JList;
import javax.swing.JOptionPane;

import java.awt.Color;
import javax.swing.AbstractListModel;
import javax.swing.JRadioButton;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;

public class projeto {

	private JFrame frm;
	private JTextField txtMensagem;
	private JTable table;
	private JFrame frame;
	private JTable table_1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					projeto window = new projeto();
					window.frm.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public projeto() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frm = new JFrame();
		frm.setBounds(100, 100, 506, 571);
		frm.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frm.getContentPane().setLayout(null);
		
		JLabel lblMensagem = new JLabel("Digite uma Mensagem:");
		lblMensagem.setBounds(10, 122, 108, 14);
		frm.getContentPane().add(lblMensagem);
		
		txtMensagem = new JTextField();
		txtMensagem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
			}
		});
		txtMensagem.setBounds(10, 144, 192, 20);
		frm.getContentPane().add(txtMensagem);
		txtMensagem.setColumns(10);
		
		JButton btnMensagem = new JButton("Mostra Mensagem");
		btnMensagem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				JOptionPane.showMessageDialog(null, txtMensagem.getText(), "Para meu",0);
			}
		});
		btnMensagem.setBounds(10, 175, 131, 23);
		frm.getContentPane().add(btnMensagem);
		
		JSeparator separator = new JSeparator();
		separator.setBounds(10, 198, 470, 2);
		frm.getContentPane().add(separator);
		
		JCheckBox cbkJornal = new JCheckBox("Jornal");
		cbkJornal.setBounds(10, 213, 97, 23);
		frm.getContentPane().add(cbkJornal);
		
		JCheckBox cbkRevista = new JCheckBox("Revista");
		cbkRevista.setBounds(10, 239, 97, 23);
		frm.getContentPane().add(cbkRevista);
		
		JCheckBox cbkCd_Dvd = new JCheckBox("CD / DVD");
		cbkCd_Dvd.setBounds(10, 266, 97, 23);
		frm.getContentPane().add(cbkCd_Dvd);
		
		JButton btnNewButton = new JButton("Itens Selecionados");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnNewButton.setBounds(0, 294, 131, 23);
		frm.getContentPane().add(btnNewButton);
		
		JList list = new JList();
		list.setBackground(new Color(255, 255, 255));
		list.setBounds(463, 216, -123, 213);
		frm.getContentPane().add(list);
		
		JList list_nada = new JList();
		list_nada.setBounds(363, 202, 117, 179);
		frm.getContentPane().add(list_nada);
		
		JList list_itens = new JList();
		list_itens.setModel(new AbstractListModel() {
			String[] values = new String[] {"Teclado", "Mouse", "Monitor", "CPU"};
			public int getSize() {
				return values.length;
			}
			public Object getElementAt(int index) {
				return values[index];
			}
		});
		list_itens.setBounds(236, 202, 117, 179);
		frm.getContentPane().add(list_itens);
		
		JButton btnConfirmar = new JButton("Confirmar");
		btnConfirmar.setBounds(305, 392, 89, 23);
		frm.getContentPane().add(btnConfirmar);
		
		JRadioButton rdbtMasculino = new JRadioButton("Masculino");
		rdbtMasculino.setBounds(9, 392, 81, 23);
		frm.getContentPane().add(rdbtMasculino);
		
		JRadioButton rdbtFeminino = new JRadioButton("Feminino");
		rdbtFeminino.setBounds(9, 418, 81, 23);
		frm.getContentPane().add(rdbtFeminino);
		
		JButton btnInserir = new JButton("Inserir");
		btnInserir.setBounds(10, 448, 89, 23);
		frm.getContentPane().add(btnInserir);
		
		JList list_1 = new JList();
		list_1.setBounds(109, 395, 146, 75);
		frm.getContentPane().add(list_1);
		
		JSeparator separator_1 = new JSeparator();
		separator_1.setBounds(0, 482, 490, 1);
		frm.getContentPane().add(separator_1);
		
		JButton btnSair = new JButton("Sair");
		btnSair.setBounds(391, 482, 89, 23);
		frm.getContentPane().add(btnSair);
		
		JScrollPane scrollPane_1 = new JScrollPane();
		scrollPane_1.setBounds(236, 88, 244, 99);
		frm.getContentPane().add(scrollPane_1);
		
		table_1 = new JTable();
		scrollPane_1.setViewportView(table_1);
		table_1.setModel(new DefaultTableModel(
			new Object[][] {
				{null, null},
				{null, null},
				{null, null},
				{null, null},
				{null, null},
			},
			new String[] {
				"C\u00F3digo", "Nome"
			}
		) {
			Class[] columnTypes = new Class[] {
				Integer.class, String.class
			};
			public Class getColumnClass(int columnIndex) {
				return columnTypes[columnIndex];
			}
		});
		
		JMenuBar menuBar = new JMenuBar();
		frm.setJMenuBar(menuBar);
		
		JMenu mnNewMenu = new JMenu("New menu");
		menuBar.add(mnNewMenu);
		
		JMenuItem mntmNewMenuItem_1 = new JMenuItem("New menu item");
		mnNewMenu.add(mntmNewMenuItem_1);
		
		JMenuItem mntmNewMenuItem_2 = new JMenuItem("New menu item");
		mnNewMenu.add(mntmNewMenuItem_2);
		
		JMenu mnNewMenu_1 = new JMenu("New menu");
		menuBar.add(mnNewMenu_1);
		
		JMenuItem mntmNewMenuItem = new JMenuItem("New menu item");
		mnNewMenu_1.add(mntmNewMenuItem);
		
		table = new JTable();
		table.setModel(new DefaultTableModel(
			new Object[][] {
				{null, null},
				{null, null},
				{null, null},
				{null, null},
				{null, null},
			},
			new String[] {
				"C\u00F3digo", "Nome"
			}
		) {
			Class[] columnTypes = new Class[] {
				Integer.class, String.class
			};
			public Class getColumnClass(int columnIndex) {
				return columnTypes[columnIndex];
			}
		});
table.setBounds(671, 316, 271, 100);
		
		JScrollPane scrollPane = new JScrollPane(table);
		scrollPane.addAncestorListener(new AncestorListener() {
			public void ancestorAdded(AncestorEvent event) {
			}
			public void ancestorMoved(AncestorEvent event) {
			}
			public void ancestorRemoved(AncestorEvent event) {
			}
		});
		scrollPane.setBounds(10,267,293,139);
		
		frame.getContentPane().add(scrollPane);
		
	}
}
