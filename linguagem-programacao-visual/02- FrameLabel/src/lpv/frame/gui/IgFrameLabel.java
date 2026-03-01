package lpv.frame.gui;

import static javax.swing.JOptionPane.INFORMATION_MESSAGE;
import static javax.swing.JOptionPane.showInternalMessageDialog;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;

/**
 * @author Prof. Márlon Oliveira da Silva
 */
public class IgFrameLabel extends JFrame {

	/**
	 * Cria e exibe a GUI.
	 */
	public IgFrameLabel() {
		final String URL_FRACTAL = "/lpv/frame/gui/imagem/Fractal.jpg";
		
		// Registra o tratador de eventos (listener) da janela. 
		addWindowListener(
				new WindowAdapter() 
				{ // Início do corpo da classe interna anônima. 
					// Finaliza o programa quando o botão Fechar da janela for clicado.
					@Override
					public void windowClosing(WindowEvent e) {
						System.exit(0);
					}
			
					// Exibe uma mensagem de saudação ao usuário.
					@Override
					public void windowOpened(WindowEvent e) {
						showInternalMessageDialog(getContentPane(), "Bem-vindo(a) a programação visual com Java. ", "Saudação", INFORMATION_MESSAGE);
					}
				}  // Fim do corpo da classe interna anônima.
		); // Fim da chamada ao método addWindowListener.
		
		setTitle("JFrame e JLabel");
		
		// Não define nenhum leiaute específico para a janela, isso permite colocar o componente GUI em qualquer posição.
		getContentPane().setLayout(null);
		
		// Cria um rótulo para exibir uma imagem como papel de parede no fundo da janela. 
		JLabel imagemLabel = new JLabel();
		
		// Define o ícone do rótulo usando a imagem especificada em URL_FRACTAL.
		Icon imagemIcon = new ImageIcon(IgFrameLabel.class.getResource(URL_FRACTAL));
		imagemLabel.setIcon(imagemIcon);
		
		// Define a posição e o tamanho do rótulo baseado nas dimensões da imagem especificada em URL_FRACTAL.
		imagemLabel.setBounds(0, 0, imagemIcon.getIconWidth(), imagemIcon.getIconHeight());
		
		// Define a posição e o tamanho da janela baseado nas dimensões da imagem especificada em URL_FRACTAL.
		setBounds(0, 0, imagemIcon.getIconWidth(), imagemIcon.getIconHeight());
		
		// Adiciona o rótulo na janela
		getContentPane().add(imagemLabel);
		
		setVisible(true);
	} // construtor
} // class IgFrameLabel 