package lpv.list.gui;

import static java.awt.Color.BLACK;
import static java.awt.Color.BLUE;
import static java.awt.Color.GREEN;
import static java.awt.Color.ORANGE;
import static java.awt.Color.RED;
import static java.awt.Color.WHITE;
import static java.awt.Color.YELLOW;

import java.awt.Color;
import java.awt.FlowLayout;

import javax.swing.AbstractListModel;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JList;
import javax.swing.ListSelectionModel;
import javax.swing.JScrollPane;
import javax.swing.ScrollPaneConstants;
import javax.swing.event.ListSelectionListener;
import javax.swing.event.ListSelectionEvent;
public class IgList extends JFrame {
	public IgList() {
		Color colors[] = { YELLOW, BLUE, WHITE, ORANGE, BLACK, GREEN, RED };
		
		JPanel contentPane = new JPanel();
		setContentPane(contentPane);
		contentPane.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
		scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
		contentPane.add(scrollPane);
		
		JList<String> corList = new JList<>();

		corList.setVisibleRowCount(5);
		scrollPane.setViewportView(corList);
		corList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		corList.setModel(new AbstractListModel<String>() {
			String cores[] = new String[] {"Amarelo","Azul", "Branco", "Laranja", "Preto", "Verde", "Vermelho" };

			@Override
			public int getSize() {
				return cores.length;
			}

			@Override
			public String getElementAt(int index) {
				return cores[index];
			}
		
		});
		corList.setSelectedIndex(2);
		
		contentPane.setBackground(colors[corList.getSelectedIndex()]);
		
		corList.addListSelectionListener(new ListSelectionListener() {
			public void valueChanged(ListSelectionEvent e) {
				contentPane.setBackground(colors[corList.getSelectedIndex()]);
			}
		});
		
		setTitle("JList test");
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		setVisible(true);
	}//Contrutor
}//IgList
