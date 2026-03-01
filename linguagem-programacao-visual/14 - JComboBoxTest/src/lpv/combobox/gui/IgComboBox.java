package lpv.combobox.gui;

import java.awt.FlowLayout;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import java.awt.event.ItemListener;
import java.awt.event.ItemEvent;

public class IgComboBox extends JFrame {
	/**
	 * Cria e exibe a GUI.
	 */
	public IgComboBox() {
		final String URL_ICONES = "/lpv/combobox/gui/icones/";
		String icones[] = {"Spider-Man 2A.gif", "Spider-Man 2B.gif", "Spider-Man 2C.gif", "Spider-Man 2D.gif", "Spider-Man 3A.gif", "Spider-Man 3B.gif", "Spider-Man 3C.gif"};
		
		JPanel  contentPane = new JPanel();
		setContentPane(contentPane);
		contentPane.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
		
		JComboBox<String> iconesComboBox = new JComboBox<>();
		iconesComboBox.setModel(new DefaultComboBoxModel<>(icones));
		iconesComboBox.setSelectedIndex(0);
		iconesComboBox.setMaximumRowCount(5);
		contentPane.add(iconesComboBox);
		
		JLabel iconeLabel = new JLabel("");
		iconeLabel.setIcon(new ImageIcon(IgComboBox.class.getResource(URL_ICONES + icones[0])));
		contentPane.add(iconeLabel);
		
		iconesComboBox.addItemListener(new ItemListener() {
			public void itemStateChanged(ItemEvent e) {
				if(e.getStateChange() == ItemEvent.SELECTED)
					iconeLabel.setIcon(new ImageIcon(IgComboBox.class.getResource( URL_ICONES + icones[iconesComboBox.getSelectedIndex()] )));
			}
		});
		
		setTitle("JComboBox Test");
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 358, 219);

		setVisible(true);
	} // construtor
} // class IgComboBox 