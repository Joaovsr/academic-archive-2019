package lvp.senha.gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JLabel;
import javax.swing.JPasswordField;
import static javax.swing.JOptionPane.*;
import java.awt.Rectangle;

public class IgLerSenha extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JPasswordField senhaField;

	/**
	 * Create the dialog.
	 */
	public IgLerSenha() {
		setBounds(new Rectangle(0, 0, 180, 100));
		setVisible(true);
		addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) {
				System.exit(0);
			}
		});
		
		setBounds(100, 100, 335, 300);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setLayout(new FlowLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		
		JLabel msgLabel = new JLabel("O documento est\u00E1 protegido. Forne\u00E7a a senha para abri-lo.");
		contentPanel.add(msgLabel);
		
		JLabel senhaLabel = new JLabel("Senha:");
		contentPanel.add(senhaLabel);
		
		senhaField = new JPasswordField();
		senhaField.setEchoChar('*');
		senhaField.setColumns(10);
		senhaField.setEditable(true);
		senhaField.setText("");
		contentPanel.add(senhaField);

		JPanel buttonPane = new JPanel();
		buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
		getContentPane().add(buttonPane, BorderLayout.SOUTH);

		JButton okButton = new JButton("OK");
		okButton.setActionCommand("OK");
		buttonPane.add(okButton);
		getRootPane().setDefaultButton(okButton);

		JButton cancelButton = new JButton("Cancelar");
		cancelButton.setActionCommand("Cancel");
		buttonPane.add(cancelButton);
		
		cancelButton.addActionListener((e) -> System.exit(0));
		
		okButton.addActionListener((e) -> validarSenha());
		
		senhaField.addActionListener((e) -> validarSenha());
		
		setTitle("Ler Senha");
		setBounds(100, 100, 450, 300);
	}

	private void validarSenha() {
		String senha = new String( senhaField.getPassword() );
		if (senha.equals("segredo")) 
			showMessageDialog(this, "A senha está correta. O documento será aberto", "Ler Senha", INFORMATION_MESSAGE);
		else 
			showMessageDialog(this, "A senha está incorreta", "Ler Senha", ERROR_MESSAGE);

	}

}
