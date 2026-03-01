package lpv.exercicio4.gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.KeyEvent;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class IgGrafico extends JDialog {

	public IgGrafico(String titulo, JPanel graficoPanel) {
		getContentPane().setLayout(new BorderLayout());
		graficoPanel.setLayout(new FlowLayout());
		graficoPanel.setBorder(new EmptyBorder(5,5,5,5));
		getContentPane().add(graficoPanel, BorderLayout.CENTER);
		
		JPanel buttonPane = new JPanel();
		buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
		getContentPane().add(buttonPane, BorderLayout.SOUTH);
		
		JButton fecharButton = new JButton("Fechar");
		fecharButton.setMnemonic(KeyEvent.VK_F);
		buttonPane.add(fecharButton);
		fecharButton.addActionListener((e) -> IgGrafico.this.dispose());
		
		getRootPane().setDefaultButton(fecharButton);
		setTitle(titulo);
		setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		setBounds(200, 200, 600, 480);
		setModal(true);
		setResizable(false);
		setVisible(true);
	}
}
