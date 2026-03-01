package lpv.curso.gui;

import javax.swing.JDialog;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JLabel;
import javax.swing.JTextField;

import lpv.curso.CadastrarCurso;
import lpv.curso.Curso;

import javax.swing.JButton;
import java.awt.event.KeyEvent;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

/**
 * @author Prof. Márlon Oliveira da Silva
 *
 */
public class IgCadastrarCurso extends JDialog {
	private JTextField cursoTextField;
	private JTextField cargaHorariaTextField;

	/**
	 * Cria e exibe a GUI Cadastrar Curso.
	 */
	public IgCadastrarCurso() {
		
		addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) {
				System.exit(0);
			}
		});
		
		setTitle("Cadastrar Curso");
		setBounds(100, 100, 399, 163);
		setResizable(false);
		getContentPane().setLayout(null);
		
		JLabel cursoLabel = new JLabel("Curso:");
		cursoLabel.setDisplayedMnemonic(KeyEvent.VK_U);
		cursoLabel.setBounds(10, 11, 46, 14);
		getContentPane().add(cursoLabel);
		
		cursoTextField = new JTextField();
		cursoTextField.setToolTipText("Nome do curso.");
		cursoLabel.setLabelFor(cursoTextField);
		cursoTextField.setBounds(98, 8, 261, 20);
		getContentPane().add(cursoTextField);
		cursoTextField.setColumns(10);
		
		JLabel cargaHorariaLabel = new JLabel("Carga horária:");
		cargaHorariaLabel.setDisplayedMnemonic(KeyEvent.VK_H);
		cargaHorariaLabel.setBounds(10, 40, 86, 16);
		getContentPane().add(cargaHorariaLabel);
		
		cargaHorariaTextField = new JTextField();
		cargaHorariaTextField.setToolTipText("Carga horária do curso.");
		cargaHorariaLabel.setLabelFor(cargaHorariaTextField);
		cargaHorariaTextField.setBounds(98, 39, 51, 20);
		getContentPane().add(cargaHorariaTextField);
		cargaHorariaTextField.setColumns(10);
		
		JButton cadastrarButton = new JButton("Cadastrar");
		cadastrarButton.setToolTipText("Cadastra os dados do curso.");
		cadastrarButton.setMnemonic(KeyEvent.VK_C);
		cadastrarButton.setBounds(265, 85, 98, 26);
		getContentPane().add(cadastrarButton);
		
		JButton relatorioButton = new JButton("Relatório");
		relatorioButton.setToolTipText("Exibe todos os cursos cadastrados.");
		relatorioButton.setMnemonic(KeyEvent.VK_R);
		relatorioButton.setBounds(157, 85, 98, 26);
		getContentPane().add(relatorioButton);

		cadastrarButton.addActionListener(new ActionListener() {
			/**
			 * Solicita o cadastro do curso.
			 */
			public void actionPerformed(ActionEvent e) {
				cadastrarCurso();
			}
		});

		relatorioButton.addActionListener(new ActionListener() {
			/**
			 * Exibe os cursos cadastrados em uma caixa de diálogo.
			 */
			public void actionPerformed(ActionEvent e) {
				relatorio();
			}
		});

		setVisible(true);
	} // construtor

	/**
	 * Obter os dados das caixas de texto, criar o objeto Curso, definir os seus atributos e solicitar o cadastro do curso.
	 */
	private void cadastrarCurso() {
		CadastrarCurso.cadastrarCurso(new Curso(cursoTextField.getText(), Integer.parseInt(cargaHorariaTextField.getText())));
		
		// Limpa as caixas de texto para o usuário digitar os dados do novo curso.
		cursoTextField.setText("");
		cargaHorariaTextField.setText("");
		
		// Coloca o cursor na caixa de texto curso para o usuário digitar o nome do novo curso.
		cursoTextField.requestFocus();
	}
	
	/**
	 * Exibe os cursos cadastrados em uma caixa de diálogo.
	 */
	private void relatorio() {
		CadastrarCurso.relatorio();
		
		// Coloca o cursor na caixa de texto curso para o usuário digitar o nome do novo curso.
		cursoTextField.requestFocus();
	}

} // class IgCadastrarCurso
