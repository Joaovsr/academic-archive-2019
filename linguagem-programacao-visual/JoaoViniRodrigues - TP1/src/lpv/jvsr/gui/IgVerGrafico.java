package lpv.jvsr.gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.KeyEvent;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import lpv.jvsr.gui.graficos.JPanelGrafico;

public class IgVerGrafico extends JDialog {
	
	public IgVerGrafico(JPanelGrafico graficoJPanel, String titulo) {
		
		getContentPane().setLayout(new BorderLayout());
		getContentPane().add(graficoJPanel, BorderLayout.CENTER);
		graficoJPanel.setLayout(new FlowLayout());
		graficoJPanel.setBorder(new EmptyBorder(5,5,5,5));
		
		JPanel buttonPane = new JPanel();
		buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
		getContentPane().add(buttonPane, BorderLayout.SOUTH);
		
		JButton fecharButton = new JButton("Fechar");
		fecharButton.setMnemonic(KeyEvent.VK_F);
		buttonPane.add(fecharButton);
		fecharButton.addActionListener((e) -> IgVerGrafico.this.dispose());
				
		getRootPane().setDefaultButton(fecharButton);
		setTitle(titulo);
		setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		setLocationByPlatform(true);
		setResizable(false);
		setVisible(true);
		setSize(1000,600);
	}
	
}
