package jvsr.exercicio1.gui;

import java.awt.BorderLayout;
import java.awt.Cursor;
import java.awt.Desktop;
import java.awt.FlowLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.net.URI;
import java.util.Properties;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

public class IgInfoSistema extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JTextField textField;

	/**
	 * Create the dialog.
	 */
	public IgInfoSistema() {
		setTitle("Sobre");
		
		setBounds(100, 100, 450, 300);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);

		JPanel buttonPane = new JPanel();
		buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
		getContentPane().add(buttonPane, BorderLayout.SOUTH);
		
		Properties p = System.getProperties();
		String texto = "Informações do Sistema" + System.lineSeparator();
		texto += String.format(" Sistema Operacional %s\nVersão: %s",  p.getProperty("os.name"),p.getProperty("os.version" ) );
		
		String link = "https://technet.microsoft.com/en-us/library/cc957818.aspx";
		JLabel linkLabel = new JLabel(link);
		buttonPane.add(linkLabel);
		linkLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));
		linkLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
            	try {
            		  Desktop desktop = java.awt.Desktop.getDesktop();
            		  URI oURL = new URI(link);
            		  desktop.browse(oURL);
            		} catch (Exception ex) {
            		  ex.printStackTrace();
            		}

            }

        });
		contentPanel.setLayout(new BorderLayout(0, 0));
		
		textField = new JTextField();
		textField.setBorder(null);
		textField.setEditable(false);
		contentPanel.add(textField);
		textField.setColumns(10);
		textField.setText(texto);
		
		JButton okButton = new JButton("OK");
		buttonPane.add(okButton);
		
		okButton.addActionListener((e) -> System.exit(0));
		
		getRootPane().setDefaultButton(okButton);
		setVisible(true);
	}

}
