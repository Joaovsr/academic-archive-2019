package lpv.exercicio4.gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;

import lpv.exercicio4.Disciplina;
import lpv.exercicio4.DisciplinaList;

import static javax.swing.JOptionPane.ERROR_MESSAGE;
import static javax.swing.JOptionPane.INFORMATION_MESSAGE;
import static javax.swing.JOptionPane.showMessageDialog;

public class IgControleNota extends JDialog{
	
	private JTextField nomeTextField;
	private JTextArea notasTextArea;
	private DisciplinaList disciplinaList;
	private Disciplina disciplina;
	
	private boolean erroNotas;
	
	public IgControleNota(DisciplinaList disciplinaList) {
		this.disciplinaList = disciplinaList;
		
		addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) {
				System.exit(0);
			}

			@Override
			public void windowActivated(WindowEvent e) {
				if(erroNotas && !nomeTextField.getText().isBlank())
					notasTextArea.requestFocus();
				else
					nomeTextField.requestFocus();
			}
			
		});
		
		getContentPane().setLayout(new BorderLayout());

		JPanel contentPanel = new JPanel();
		contentPanel.setBorder(new EmptyBorder(5,5,5,5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		
		JPanel disciplinaPanel = new JPanel();
		disciplinaPanel.setBorder(new TitledBorder(null,"Disciplina", TitledBorder.LEADING, TitledBorder.TOP, null,null));
		disciplinaPanel.setBounds(12,12,410,53);
		contentPanel.add(disciplinaPanel);
		
		JLabel nomeLabel = new JLabel("Nome");
		nomeLabel.setDisplayedMnemonic(KeyEvent.VK_N);
		disciplinaPanel.add(nomeLabel);
		
		nomeTextField = new JTextField();
		nomeLabel.setLabelFor(nomeTextField);
		disciplinaPanel.add(nomeTextField);
		nomeTextField.setColumns(30);
		
		JPanel avaliacoesPanel = new JPanel();
		avaliacoesPanel.setBorder(new TitledBorder(new LineBorder(new Color(184,207,229)), "Avaliações", TitledBorder.LEADING, TitledBorder.TOP, null, new Color(51,51,51)));
		avaliacoesPanel.setBounds(12,77,410,136);
		contentPanel.add(avaliacoesPanel);
		avaliacoesPanel.setLayout(new BorderLayout(0,0));
		
		notasTextArea = new JTextArea();
		avaliacoesPanel.add(notasTextArea, BorderLayout.CENTER);
		
		JPanel buttonPanel = new JPanel();
		buttonPanel.setLayout(new FlowLayout(FlowLayout.RIGHT));
		getContentPane().add(buttonPanel, BorderLayout.SOUTH);
		
		JButton salvarButton = new JButton("Salvar");
		salvarButton.setMnemonic(KeyEvent.VK_S);
		buttonPanel.add(salvarButton);
		salvarButton.addActionListener((e) -> gravar());
		
		JButton pesquisarButton = new JButton("Pesquisar");
		pesquisarButton.setMnemonic(KeyEvent.VK_P);
		buttonPanel.add(pesquisarButton);
		pesquisarButton.addActionListener((e) -> pesquisar());
		
		JButton graficoButton = new JButton("Gráfico...");
		graficoButton.setMnemonic(KeyEvent.VK_G);
		buttonPanel.add(graficoButton);
		graficoButton.addActionListener((e) -> gerarGrafico());
		
		getRootPane().setDefaultButton(salvarButton);
		setTitle("Controle de Notas");
		setBounds(100,100,450, 300);
		setResizable(false);
		setVisible(true);
	}

	private void gerarGrafico() {
		try {
			disciplina = obterDadosDisciplina();
			new IgGrafico(String.format("Gráfico - %s", disciplina.getNome()), new GraficoDisciplina(disciplina));
			erroNotas = false;
		}catch (Exception e) {
			erroNotas = true;
			showMessageDialog(this, "Você deve digitar as notas da disciplina usando o formato abaixo.\n\nA 1 = N\nA 2 = N\nA 3 = N\n\nOnde A é nome da avaliação e N o valor da nota.", 
                    "Controle de Notas | Gráfico", ERROR_MESSAGE);
		}
	}

	private void pesquisar() {
		String nome = nomeTextField.getText();
		if(nome.isBlank())
			showMessageDialog(this, "Você deve fornece o nome da disciplina.", "Controle de Notas | Pesquisar", ERROR_MESSAGE);
		else {
			disciplina = disciplinaList.pesquisar(nome);
			
			if(disciplina != null) {
				nomeTextField.setText(disciplina.getNome());
				notasTextArea.setText(disciplina.obterAvaliacoes());
				nomeTextField.requestFocus();
			}else {
				showMessageDialog(this, String.format("A disciplina %s não está cadastrada.", nome), "Controle de Notas | Pesquisar", ERROR_MESSAGE);
				limparComponentesGui();
			}
		}
	}

	private void gravar() {
		if(verificarCampoVazio())
			showMessageDialog(this, "Você deve fornece o nome e as notas da disciplina.", "Controle de Notas | Salvar", ERROR_MESSAGE);
		else 
			try {
				disciplina = obterDadosDisciplina();
				if (!disciplinaList.atualizar(disciplina)) {
					disciplinaList.adicionar(disciplina);
					showMessageDialog(this, String.format("A disciplina %s foi cadastrada com sucesso.", disciplina.getNome()), "Controle de Notas | Salvar", INFORMATION_MESSAGE);
				}else
					showMessageDialog(this, String.format("Os dados da disciplina %s foram atualizados com sucesso.", disciplina.getNome()), "Controle de Notas | Salvar", INFORMATION_MESSAGE);
				
				limparComponentesGui();
				erroNotas = false;
			} catch(Exception e) {
				erroNotas = true;
				showMessageDialog(this, "Você deve digitar as notas da disciplina usando o formato abaixo.\n\nA 1 = N\nA 2 = N\nA 3 = N\n\nOnde A é nome da avaliação e N o valor da nota.", 
                        "Controle de Notas | Salvar", ERROR_MESSAGE);
			}
	}		
	
	private Disciplina obterDadosDisciplina() {
		String notasString = notasTextArea.getText(), 
				nome = nomeTextField.getText();
		float notas[] = obterNotas(notasString);
		String avaliacoes[] = obterAvaliacoes(notasString);
		
		return new Disciplina(nome, notas, avaliacoes);
	}

	private String[] obterAvaliacoes(String notasString) {
		int posicaoCaractereIgual;
		String[] avaliacoes = new String[3];
		
		for(int avaliacao = 0, posicao = 0; avaliacao < avaliacoes.length; avaliacao++) {
			posicaoCaractereIgual = notasString.indexOf('=', posicao);
			avaliacoes[avaliacao] = notasString.substring(posicao, posicaoCaractereIgual).trim();
			
			posicao = notasString.indexOf('\n', posicao) + 1;
			
			posicao = (posicao != -1) ? posicao : notasString.length();
		}
		return avaliacoes;
	}

	private float[] obterNotas(String notasString) {
		int posicaoCaractereIgual; 
		float[] notas = new float[3];
		
		for (int nota = 0, posicao = 0; nota < notas.length; nota++, posicao = posicaoCaractereIgual + 1) {
			posicaoCaractereIgual = notasString.indexOf('=', posicao);
			
			int posicaoFinal = notasString.indexOf('\n', posicaoCaractereIgual);
			
			notas[nota] = Float.parseFloat(notasString.substring(posicaoCaractereIgual + 1, posicaoFinal !=  -1 ? posicaoFinal : notasString.length()));
		}
		return notas;
	} 
		
	private void limparComponentesGui() {
		notasTextArea.setText("");
		nomeTextField.setText("");
		nomeTextField.requestFocus();
	}
	
	private boolean verificarCampoVazio() {
		return ( nomeTextField.getText().isBlank() || notasTextArea.getText().isBlank() );
	}
		
}
