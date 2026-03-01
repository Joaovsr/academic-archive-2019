package lpv.jvsr.gui;

import static javax.swing.JOptionPane.ERROR_MESSAGE;
import static javax.swing.JOptionPane.INFORMATION_MESSAGE;
import static javax.swing.JOptionPane.showMessageDialog;
import static lpv.jvsr.arquivo.Arquivo.abrir;
import static lpv.jvsr.arquivo.Arquivo.obterExtensao;

import java.awt.BorderLayout;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.border.TitledBorder;

import lpv.jvsr.gui.graficos.JPanelGraficoColunas;
import lpv.jvsr.gui.graficos.JPanelGraficoLinhas;
import lpv.jvsr.modelo.Grafico;
import lpv.jvsr.modelo.GraficoList;
import lpv.jvsr.modelo.Serie;

public class IgControleGrafico extends JFrame{
	private JTextArea textArea;
	private GraficoList graficoList;
	
	public IgControleGrafico(GraficoList graficoList) {
		this.graficoList = graficoList;
		
		JPanel opcoesJPanel = new JPanel();
		opcoesJPanel.setBorder(new TitledBorder(null,"Importar", TitledBorder.LEADING, TitledBorder.TOP, null,null));
		getContentPane().add(opcoesJPanel, BorderLayout.NORTH);
		
		JButton salvarButton = new JButton("Salvar");
		opcoesJPanel.add(salvarButton);
		salvarButton.addActionListener((e) -> salvarGrafico());
		
		JButton importarButton = new JButton("Importar...");
		opcoesJPanel.add(importarButton);
		importarButton.addActionListener((e) -> importarArquivo());
		
		JButton pesquisarButton = new JButton("Pesquisar");
		opcoesJPanel.add(pesquisarButton);
		pesquisarButton.addActionListener((e) -> pesquisarGrafico());
		
		JPanel textoJPanel = new JPanel();
		textoJPanel.setBorder(new TitledBorder(null,"Gráfico texto", TitledBorder.LEADING, TitledBorder.TOP, null,null));
		getContentPane().add(textoJPanel, BorderLayout.CENTER);
		textoJPanel.setLayout(new BorderLayout(0, 0));
		
		textArea = new JTextArea();
		textoJPanel.add(textArea);
		
		JScrollPane scroll = new JScrollPane(textArea);
        scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        textoJPanel.add(scroll);
		
		JPanel opcoesGraficoJPanel = new JPanel();
		opcoesGraficoJPanel.setBorder(new TitledBorder(null,"Gerar Gráfico", TitledBorder.LEADING, TitledBorder.TOP, null,null));
		getContentPane().add(opcoesGraficoJPanel, BorderLayout.SOUTH);
		
		JButton graficoColunasButton = new JButton("Gráfico Colunas ...");
		opcoesGraficoJPanel.add(graficoColunasButton);
		graficoColunasButton.addActionListener((e) -> verGraficoColunas());
		
		JButton graficoLinhasButton = new JButton("Gráfico Linhas ...");
		opcoesGraficoJPanel.add(graficoLinhasButton);
		graficoLinhasButton.addActionListener((e) -> verGraficoLinhas());
		
		setTitle("Geração de gráficos");
		setBounds(100, 100, 350, 500);
		setResizable(false);
		setVisible(true);
	}
	
	//
	private void salvarGrafico() {
		try {
			 Grafico grafico = obterGraficoDoTexto();
			 grafico.toString();
			 if (grafico != null) {
				 if (!graficoList.atualizar(grafico) ) {
					 graficoList.adicionar(grafico);
					 showMessageDialog(this, String.format("O gráfico %s foi cadastrado com sucesso.", grafico.getTitulo()), "Controle de Gráficos | Salvar", INFORMATION_MESSAGE);
				 }else
					showMessageDialog(this, String.format("Os dados de gráfico %s foram atualizados com sucesso.", grafico.getTitulo()), "Controle de Gráficos | Salvar", INFORMATION_MESSAGE);
			 }
			 
		}catch(Exception e) {
			e.printStackTrace();
			mostrarMensagemExemploGrafico();
		}
	}
	
	private void importarArquivo() {
		String nomeArquivo = IgArquivo.dialogoAbrirArquivo(this, "Importar Arquivo");
		if (nomeArquivo !=null) {
			String extensao = obterExtensao(nomeArquivo);
			nomeArquivo = String.format("%s%s", nomeArquivo,extensao != null ? "": ".txt");
						
			try { 
				String texto = abrir(nomeArquivo);
				textArea.setText(texto);
			}catch(IOException e) {
				showMessageDialog(this, String.format("Erro ao importar o arquivo.\n\n%s", nomeArquivo), "Abrir Arquivo", ERROR_MESSAGE);
			}
		}
	}
	
	private void pesquisarGrafico() {
		try {
			String tituloGrafico = obterTituloDoTexto(textArea.getText());

			Grafico grafico = graficoList.pesquisar(tituloGrafico);
			if (grafico != null) {
				textArea.setText(grafico.toString());
				showMessageDialog(this, String.format("Gráfico recuperado com sucesso!!"), "Controle de Gráficos | Pesquisar", INFORMATION_MESSAGE);
			}else
				showMessageDialog(this, String.format("Gráfico não existe!!\n"), "Controle de Gráficos | Pesquisar", ERROR_MESSAGE);
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	private void verGraficoColunas() {
		Grafico grafico = null;
		try {
			grafico = obterGraficoDoTexto();
			new IgVerGrafico( new JPanelGraficoColunas(grafico), grafico.getTitulo() );
		}catch(Exception e) {
			e.printStackTrace();
			mostrarMensagemExemploGrafico();
		}
	}
	
	private void verGraficoLinhas() {
		Grafico grafico = null;
		try {
			grafico = obterGraficoDoTexto();
			new IgVerGrafico( new JPanelGraficoLinhas(grafico), grafico.getTitulo() );
		}catch(Exception e) {
			mostrarMensagemExemploGrafico();
		}
	}

	private void mostrarMensagemExemploGrafico() {
		String exemplo = "Titulo Gráfico\r\n"
				+ "Nome Serie\r\n"
				+ "Nome Coluna ; Nome Valor\r\n"
				+ "elemento1 ; 250\r\n"
				+ "elemento2 ; 260\r\n"
				+ "elemento3 ; 240\r\n"
				+ "\r\n"
				+ "Nome Serie\r\n"
				+ "Nome Coluna ; Nome Valor\r\n"
				+ "elemento1 ; 250\r\n"
				+ "elemento2 ; 10\r\n"
				+ "elemento3 ; 295\r\n".trim();
		showMessageDialog(this, String.format("Erro ao Gerar gráfico\nExemplo:\n%s",exemplo), "Gerar Gráfico", ERROR_MESSAGE);
	}
	
	private String obterTituloDoTexto(String graficoTexto) {
		int ultimoIndexDaLinha = graficoTexto.indexOf('\n') == -1 ? graficoTexto.length() : graficoTexto.indexOf('\n');
		
		return graficoTexto.substring(0, ultimoIndexDaLinha).trim();
	}
	
	private Grafico obterGraficoDoTexto() {
		//Obtém a string e já a formata removendo \r \t e espaços vázios
		String graficoTexto = textArea.getText().replaceAll("\r", "").replaceAll("\t", "").trim();
		
		//Valida graficoTexto
		if (graficoTexto == null || graficoTexto.isBlank())
			return null;
		
		//Obtém título do grafico
		String titulo = obterTituloDoTexto(graficoTexto);
		if (titulo == null || titulo.isBlank())
			return null;
		
		//Cria objeto Grafico
		Grafico grafico =  new Grafico(titulo);
		
		//Obtém series
		int posicaoInicioSerie, posicaoFinalSerie = 0;
		do {
			Serie serie;
			
			// Atualiza posições da serie
			posicaoInicioSerie = graficoTexto.indexOf('\n', posicaoFinalSerie) + 1;
			if(graficoTexto.substring(posicaoInicioSerie).contains("\n\n"))
				posicaoFinalSerie = graficoTexto.indexOf("\n\n", posicaoInicioSerie);
			else 
				posicaoFinalSerie = graficoTexto.length();
				
			// Contrói objeto
			serie = obterSerie(graficoTexto.substring(posicaoInicioSerie, posicaoFinalSerie).trim());
			
			//
			grafico.addSerie(serie);
			
		}while(graficoTexto.length() != posicaoFinalSerie); //a posicaoFinal não for diferente do tamanho do arquivo
		
		return grafico;
	}
	//Construida para ser chamada pelo obterGraficoDoTexto que passa a string contendo somente dados de uma serie e retornando um objeto Serie do texto.
	private Serie obterSerie(String serieTexto) {
		
		String nomeDaSerie, nomeColunaTipo, nomeColunaValor;
		String dadosColunaTipo[];
		double[] dadosColunaValor;
		
		List<Double> dadosColunaValorList = new ArrayList<>();
		List<String> dadosColunaTipoList = new ArrayList<>();

		
		int posInicioLinha = 0;
		int posFinalLinha = serieTexto.indexOf('\n');
		
		//Obtém nome da Série
		nomeDaSerie = serieTexto.substring(posInicioLinha, posFinalLinha).trim();
		
		//Atualiza valores das posicões
		posInicioLinha = posFinalLinha+1;
		posFinalLinha = serieTexto.indexOf('\n', posInicioLinha);
		
		//Obtém nome colunaTipo e nome colunaValor
		String linhaNomesColunas = serieTexto.substring(posInicioLinha, posFinalLinha).trim();
		nomeColunaTipo = linhaNomesColunas.substring(0, linhaNomesColunas.indexOf(';')).trim();
		nomeColunaValor = linhaNomesColunas.substring(linhaNomesColunas.indexOf(';')+1).trim();
		
		//Obtém Dados e valores da série
		do {
			String tipo, valorString;
			double valor;
			posInicioLinha = posFinalLinha+1;
			if(serieTexto.indexOf('\n',posInicioLinha) == -1)
				posFinalLinha = serieTexto.length();
			else
				posFinalLinha = serieTexto.indexOf('\n', posInicioLinha);
			
			String linhaString = serieTexto.substring(posInicioLinha, posFinalLinha).trim();
			tipo = linhaString.substring(0, linhaString.indexOf(';')).trim();
			valorString = linhaString.substring(linhaString.indexOf(';')+1).trim();
			valor = Float.parseFloat(valorString);
			dadosColunaValorList.add(valor);
			dadosColunaTipoList.add(tipo);
			
		}while(posFinalLinha < serieTexto.length());
		
		//Itera o vetor dadosColunaTipo com os dadosColunaTipoList
		dadosColunaTipo = new String[ dadosColunaTipoList.size() ];
		for(int i=0; i<dadosColunaTipo.length ;i++)
			dadosColunaTipo[i] = dadosColunaTipoList.get(i);
		//Itera o vetor dadosColunaValor com os dadosColunaValorList
		dadosColunaValor = new double[ dadosColunaValorList.size() ];
		for(int i=0; i<dadosColunaValor.length; i++)
			dadosColunaValor[i] = dadosColunaValorList.get(i);

		return new Serie(nomeDaSerie, nomeColunaTipo, nomeColunaValor, dadosColunaTipo, dadosColunaValor);
	}
	
}
