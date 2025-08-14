package componetes;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;

import java.awt.BorderLayout;
import javax.swing.AbstractListModel;
import javax.swing.DefaultListModel;

import java.awt.Color;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.util.Iterator;
import java.awt.event.ActionEvent;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.ButtonGroup;
import javax.swing.JPanel;
import javax.swing.border.EtchedBorder;
import javax.swing.JCheckBox;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.event.AncestorListener;
import javax.swing.event.AncestorEvent;

public class novos_componentes {

	private JFrame frame;
	private final ButtonGroup buttonGroup = new ButtonGroup();
	private final ButtonGroup buttonGroup_1 = new ButtonGroup();
	private JTable table;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					novos_componentes window = new novos_componentes();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public novos_componentes() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 981, 600);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JList list_2 = new JList();
		list_2.setModel(new AbstractListModel() {
			String[] values = new String[] {"Monitor", "Teclado", "Notebook"};
			public int getSize() {
				return values.length;
			}
			public Object getElementAt(int index) {
				return values[index];
			}
		});
		list_2.setBounds(10, 23, 115, 202);
		frame.getContentPane().add(list_2);
		
		JList list_3 = new JList();
		list_3.setBounds(209, 23, 107, 202);
		frame.getContentPane().add(list_3);
		
		JButton btnNewButton = new JButton("Confirmar");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				DefaultListModel dlm = new DefaultListModel();
				list_3.setModel(dlm);
				
				list_2.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
				for(Iterator it = list_2.getSelectedValuesList().iterator(); it.hasNext();) {
					String itemSelecionado = (String) it.next();
					if(!dlm.contains(itemSelecionado)) {
						dlm.addElement(itemSelecionado);
					}
					
				}
				
			}
		});
		btnNewButton.setBounds(121, 87, 89, 23);
		frame.getContentPane().add(btnNewButton);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(128, 64, 64));
		panel.setBorder(new EtchedBorder(EtchedBorder.LOWERED, null, null));
		panel.setBounds(326, 23, 145, 133);
		frame.getContentPane().add(panel);
		panel.setLayout(null);
		
		JRadioButton rdbtnNewRadioButton_1 = new JRadioButton("Tarde");
		buttonGroup.add(rdbtnNewRadioButton_1);
		rdbtnNewRadioButton_1.setBounds(20, 51, 109, 23);
		panel.add(rdbtnNewRadioButton_1);
		
		JRadioButton rdbtnNewRadioButton = new JRadioButton("Manhã");
		buttonGroup.add(rdbtnNewRadioButton);
		rdbtnNewRadioButton.setBounds(20, 25, 109, 23);
		panel.add(rdbtnNewRadioButton);
		
		JRadioButton rdbtnNewRadioButton_2 = new JRadioButton("Noite");
		buttonGroup.add(rdbtnNewRadioButton_2);
		rdbtnNewRadioButton_2.setBounds(20, 81, 109, 23);
		panel.add(rdbtnNewRadioButton_2);
		
		JPanel panel_1 = new JPanel();
		panel_1.setLayout(null);
		panel_1.setBorder(new EtchedBorder(EtchedBorder.LOWERED, null, null));
		panel_1.setBackground(new Color(128, 64, 64));
		panel_1.setBounds(493, 23, 145, 133);
		frame.getContentPane().add(panel_1);
		
		JRadioButton rdTarde = new JRadioButton("Tarde");
		buttonGroup.add(rdTarde);
		rdTarde.setBounds(20, 51, 109, 23);
		panel_1.add(rdTarde);
		
		JRadioButton rdManha = new JRadioButton("Manhã");
		buttonGroup.add(rdManha);
		rdManha.setBounds(20, 25, 109, 23);
		panel_1.add(rdManha);
		
		JRadioButton rdbtnNewRadioButton_2_1 = new JRadioButton("Noite");
		buttonGroup.add(rdbtnNewRadioButton_2_1);
		rdbtnNewRadioButton_2_1.setBounds(20, 81, 109, 23);
		panel_1.add(rdbtnNewRadioButton_2_1);
		
		JButton btnSelecionar = new JButton("Selecione");
		btnSelecionar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(rdManha.isSelected() == true) {
					JOptionPane.showMessageDialog(null,"A Manha foi selecionado");
				}
				if(rdTarde.isSelected() == true) {
					JOptionPane.showMessageDialog(null,"A Tarde foi selecionado");
				}
				
			}
		});
		btnSelecionar.setBounds(503, 159, 89, 23);
		frame.getContentPane().add(btnSelecionar);
		
		JPanel panel_2 = new JPanel();
		panel_2.setBackground(new Color(255, 0, 0));
		panel_2.setBounds(675, 33, 169, 133);
		frame.getContentPane().add(panel_2);
		panel_2.setLayout(null);
		
		JCheckBox ckbInstagram = new JCheckBox("Instagram");
		ckbInstagram.setBounds(23, 30, 97, 23);
		panel_2.add(ckbInstagram);
		
		JCheckBox ckbYouTube = new JCheckBox("YouTube");
		ckbYouTube.setBounds(23, 56, 97, 23);
		panel_2.add(ckbYouTube);
		
		JCheckBox ckbTiktok = new JCheckBox("Tiktok");
		ckbTiktok.setBounds(23, 92, 97, 23);
		panel_2.add(ckbTiktok);
		
		table = new JTable();
		table.setModel(new DefaultTableModel(
			new Object[][] {
				{null, null, null, null},
				{null, null, null, null},
				{null, null, null, null},
				{null, null, null, null},
				{null, null, null, null},
				{null, null, null, null},
				{null, null, null, null},
			},
			new String[] {
				"ID", "Nome", "Idade", "Email"
			}
		) {
			Class[] columnTypes = new Class[] {
				Integer.class, String.class, Integer.class, String.class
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
