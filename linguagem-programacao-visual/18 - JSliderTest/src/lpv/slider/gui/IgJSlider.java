package lpv.slider.gui;

import java.awt.BorderLayout;
import java.awt.Font;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.border.TitledBorder;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

public class IgJSlider extends JFrame {

	/**
	 * Cria e exibe a GUI.
	 */
	public IgJSlider() {
		JPanel amostraPanel = new JPanel();
		amostraPanel.setBorder(new TitledBorder(null, "Amostra", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		getContentPane().add(amostraPanel, BorderLayout.NORTH);
		
		final JLabel textoLabel = new JLabel("Texto");
		textoLabel.setFont(new Font("Dialog", Font.BOLD, 24));
		amostraPanel.add(textoLabel);
		
		JPanel sliderPanel = new JPanel();
		getContentPane().add(sliderPanel, BorderLayout.CENTER);
		sliderPanel.setLayout(null);
		
		// Cria o JSlider.
		final JSlider slider = new JSlider();
		
		// Registra o tratador de eventos do JSlider.
		slider.addChangeListener(new ChangeListener() {
			/**
			 * Muda o tamanho do texto.
			 */
			public void stateChanged(ChangeEvent e) {
				textoLabel.setFont(new Font(Font.DIALOG, Font.BOLD, slider.getValue()));
			}
		});
		
		// Sempre posiciona o marcador em uma marca mais próxima da posição que o usuário deixou o marcador. 
		slider.setSnapToTicks(true);
		
		// Define posição e tamanho do JSlider.
		slider.setBounds(12, 24, 364, 43);
		
		// Exibe as marcas verticais no JSlider.
		slider.setPaintTicks(true);
		
		// Define o menor espaçamento entre os número do JSlider.
		slider.setMinorTickSpacing(1);
		
		// Define o maior espaçamento entre os número do JSlider.
		slider.setMajorTickSpacing(2);
		
		// Exibe os números no JSlider.
		slider.setPaintLabels(true);
		
		// Define o valor máximo exibido pelo JSlider.
		slider.setMaximum(32);
		
		// Define o valor mínimo exibido pelo JSlider.
		slider.setMinimum(8);
		
		// Define o valor atual do JSlider.
		//slider.setValue(textoLabel.getFont().getSize());
		sliderPanel.add(slider);
		
		setTitle("JSlider Test");
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 405, 205);
		setVisible(true);
	} // construtor

} // class IgJSlider