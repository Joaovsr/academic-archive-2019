package jvsr.lpv.filmoteca.gui;

import static javax.swing.JOptionPane.DEFAULT_OPTION;
import static javax.swing.JOptionPane.ERROR_MESSAGE;
import static javax.swing.JOptionPane.INFORMATION_MESSAGE;
import static javax.swing.JOptionPane.QUESTION_MESSAGE;
import static javax.swing.JOptionPane.showMessageDialog;
import static javax.swing.JOptionPane.showOptionDialog;
import static jvsr.lpv.filmoteca.utils.FilmotecaConfig.LOOK_AND_FEEL;
import static jvsr.lpv.filmoteca.utils.FilmotecaConfig.NOME_PROGRAMA;
import static jvsr.lpv.filmoteca.utils.FilmotecaTexto.ARTISTA;
import static jvsr.lpv.filmoteca.utils.FilmotecaTexto.AUTOR;
import static jvsr.lpv.filmoteca.utils.FilmotecaTexto.DIRETOR;
import static jvsr.lpv.filmoteca.utils.FilmotecaTexto.EXTENSAO_IMAGEM;
import static jvsr.lpv.filmoteca.utils.FilmotecaTexto.NOME_IMAGEM;
import static lpv.jvsr.arquivo.Arquivo.abrir;
import static lpv.jvsr.arquivo.Arquivo.obterExtensao;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.InputEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;
import javax.swing.JSpinner;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.JTextPane;
import javax.swing.KeyStroke;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

import jvsr.lpv.filmoteca.modelo.Filme;
import jvsr.lpv.filmoteca.modelo.FilmeList;
import jvsr.lpv.filmoteca.modelo.Pessoa;
import jvsr.lpv.filmoteca.utils.FilmotecaArquivoTextoException;
import jvsr.lpv.filmoteca.utils.FilmotecaTexto;

public class IgFilmoteca extends JFrame {

	private HintTextField pesquisaTextField;
	private JTextField diretorTextField;
	private JTextField AutoresTextField;
	private JTextField imdbTextField;
	private JTable elencoTable;
	private FilmeList listaDeFilmes;
	private String url;
	private List<Filme> filmesCarregados;
	private int indexFilmeAtual;
	private JButton proximoButton;
	private JButton anteriorButton;
	private JLabel tituloDoFilmeLabel;
	private JLabel anoLabel;
	private JLabel duracaoLabel;
	private JLabel faixaEtariaLabel;
	private JLabel posterLabel;
	private JSpinner avaliacaoPessoalSpinner;
	private JRadioButton blurayRadioButton;
	private JRadioButton dvdRadioButton;
	private JTextPane sinopseTextPane;
	private JPanel generosPanel;

	/**
	 * Create the frame.
	 */
	public IgFilmoteca() {

		listaDeFilmes = new FilmeList();

		pesquisaTextField = new HintTextField("Pesquise por filme, artista, autor ou diretor", 15);
		getContentPane().add(pesquisaTextField, BorderLayout.NORTH);

		//Menu Bar
		JMenuBar menuBar = new JMenuBar();
		setJMenuBar(menuBar);

		JMenu filmotecaMenu = new JMenu("Filmoteca");
		filmotecaMenu.setMnemonic(KeyEvent.VK_F);
		menuBar.add(filmotecaMenu);

		JMenuItem obterFilmesMenuItem = new JMenuItem("Obter filmes...");
		filmotecaMenu.add(obterFilmesMenuItem);

		JMenuItem pesquisarMenuItem = new JMenuItem("Pesquisar");
		pesquisarMenuItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_P, InputEvent.CTRL_DOWN_MASK));
		filmotecaMenu.add(pesquisarMenuItem);

		JMenuItem melhoresFilmesMenuItem = new JMenuItem("Melhores filmes");
		melhoresFilmesMenuItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_M, InputEvent.CTRL_DOWN_MASK));
		filmotecaMenu.add(melhoresFilmesMenuItem);

		JSeparator separator = new JSeparator();
		filmotecaMenu.add(separator);

		JMenuItem sairMenuItem = new JMenuItem("Sair");
		filmotecaMenu.add(sairMenuItem);

		JMenu ajudaMenu = new JMenu("Ajuda");
		ajudaMenu.setMnemonic(KeyEvent.VK_U);
		menuBar.add(ajudaMenu);

		JMenuItem sobreMenuItem = new JMenuItem("Sobre a Filmoteca");
		ajudaMenu.add(sobreMenuItem);

		//Tabs
		JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.TOP);
		tabbedPane.setFont(new Font("SansSerif", Font.PLAIN, 13));
		getContentPane().add(tabbedPane, BorderLayout.CENTER);

		//Tab Filme
		JPanel filmePanel = new JPanel();
		tabbedPane.addTab("Filme", null, filmePanel, "Sobre o filme");
		filmePanel.setLayout(null);

		JPanel posterPanel = new JPanel();
		posterPanel.setBounds(6, 6, 250, 370);
		filmePanel.add(posterPanel);
		posterPanel.setLayout(new BorderLayout(0, 0));

		posterLabel = new JLabel("");
		posterPanel.add(posterLabel, BorderLayout.CENTER);

		JPanel infoPanel = new JPanel();
		infoPanel.setBounds(268, 6, 513, 141);
		filmePanel.add(infoPanel);
		infoPanel.setLayout(null);
		
		tituloDoFilmeLabel = new JLabel("");
		tituloDoFilmeLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
		tituloDoFilmeLabel.setBounds(6, 0, 501, 24);
		infoPanel.add(tituloDoFilmeLabel);

		anoLabel = new JLabel("");
		anoLabel.setFont(new Font("SansSerif", Font.BOLD, 12));
		anoLabel.setBounds(6, 34, 55, 16);
		infoPanel.add(anoLabel);
		
		faixaEtariaLabel = new JLabel("");
		faixaEtariaLabel.setFont(new Font("SansSerif", Font.BOLD, 12));
		faixaEtariaLabel.setBounds(76, 34, 55, 16);
		infoPanel.add(faixaEtariaLabel);
		
		duracaoLabel = new JLabel("");
		duracaoLabel.setFont(new Font("SansSerif", Font.BOLD, 12));
		duracaoLabel.setBounds(146, 34, 55, 16);
		infoPanel.add(duracaoLabel);
		
		generosPanel = new JPanel();
		generosPanel.setBounds(0, 50, 314, 24);
		infoPanel.add(generosPanel);
		generosPanel.setLayout(null);
		
		JLabel diretorLabel = new JLabel("Diretor:");
		diretorLabel.setBounds(6, 86, 55, 16);
		infoPanel.add(diretorLabel);

		diretorTextField = new JTextField();
		diretorTextField.setEditable(false);
		diretorTextField.setBounds(63, 80, 143, 28);
		infoPanel.add(diretorTextField);
		diretorTextField.setColumns(10);

		JLabel autoresLabel = new JLabel("Autores:");
		autoresLabel.setBounds(6, 117, 55, 16);
		infoPanel.add(autoresLabel);

		AutoresTextField = new JTextField();
		AutoresTextField.setEditable(false);
		AutoresTextField.setBounds(63, 114, 399, 28);
		infoPanel.add(AutoresTextField);
		AutoresTextField.setColumns(10);

		JPanel avaliacaoPanel = new JPanel();
		avaliacaoPanel.setBorder(new TitledBorder(null, "Avaliação", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		avaliacaoPanel.setBounds(268, 300, 250, 70);
		filmePanel.add(avaliacaoPanel);
		avaliacaoPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));

		JLabel imdbLabel = new JLabel("IMDB:");
		avaliacaoPanel.add(imdbLabel);

		imdbTextField = new JTextField();
		imdbTextField.setEditable(false);
		avaliacaoPanel.add(imdbTextField);
		imdbTextField.setColumns(2);

		JLabel avaliacaoPessoalLabel = new JLabel("Pessoal:");
		avaliacaoPessoalLabel.setDisplayedMnemonic(KeyEvent.VK_P);
		avaliacaoPanel.add(avaliacaoPessoalLabel);

		avaliacaoPessoalSpinner = new JSpinner();
		avaliacaoPessoalSpinner.setModel(new SpinnerNumberModel(0, 0, 10, 1));
		avaliacaoPanel.add(avaliacaoPessoalSpinner);

		JPanel midiaPanel = new JPanel();
		midiaPanel.setBorder(new TitledBorder(null, "Mídia", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		midiaPanel.setBounds(530, 300, 251, 70);
		filmePanel.add(midiaPanel);

		blurayRadioButton = new JRadioButton("Blu-ray");
		blurayRadioButton.setMnemonic(KeyEvent.VK_B);
		midiaPanel.add(blurayRadioButton);

		dvdRadioButton = new JRadioButton("DVD");
		dvdRadioButton.setMnemonic(KeyEvent.VK_D);
		midiaPanel.add(dvdRadioButton);

		JPanel sinopsePanel = new JPanel();
		sinopsePanel.setBorder(new TitledBorder(null, "Sinopse", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		sinopsePanel.setBounds(267, 159, 514, 129);
		filmePanel.add(sinopsePanel);
		sinopsePanel.setLayout(new BorderLayout(0, 0));

		sinopseTextPane = new JTextPane();
		sinopseTextPane.setEditable(false);
		sinopsePanel.add(new JScrollPane(sinopseTextPane));

		JPanel botoesPanel = new JPanel();
		FlowLayout flowLayout = (FlowLayout) botoesPanel.getLayout();
		flowLayout.setAlignment(FlowLayout.RIGHT);
		getContentPane().add(botoesPanel, BorderLayout.SOUTH);

		anteriorButton = new JButton("< Anterior");
		anteriorButton.setEnabled(false);
		botoesPanel.add(anteriorButton);

		proximoButton = new JButton("Próximo >");
		proximoButton.setEnabled(false);
		proximoButton.setMnemonic(KeyEvent.VK_P);
		botoesPanel.add(proximoButton);

		//Tab Elenco
		JPanel elencoPanel = new JPanel();		
		tabbedPane.addTab("Elenco", null, elencoPanel, "Sobre o elenco" );
		elencoPanel.setLayout(new BorderLayout(0, 0));

		elencoTable = new JTable();
		elencoTable.setEnabled(false);
		elencoTable.setShowVerticalLines(true);
		elencoPanel.add( new JScrollPane(elencoTable), BorderLayout.CENTER);

		elencoTable.setSurrendersFocusOnKeystroke(true);
		elencoTable.setModel(new DefaultTableModel(new String[] {"Nº","Artista" }, 0));
		elencoTable.getColumnModel().getColumn(0).setPreferredWidth(29);
		elencoTable.getColumnModel().getColumn(1).setPreferredWidth(573);

		//Listeners
		sobreMenuItem.addActionListener((e) -> new IgSobre(IgFilmoteca.this));
		sairMenuItem.addActionListener((e) -> System.exit(0));
		obterFilmesMenuItem.addActionListener((e) -> obterFilmes());
		pesquisarMenuItem.addActionListener((e) -> pesquisaTextField.requestFocus());
		melhoresFilmesMenuItem.addActionListener((e) -> melhoresFilmes());
		proximoButton.addActionListener((e) -> proximoFilme());
		anteriorButton.addActionListener((e) -> anteriorFilme());
		avaliacaoPessoalSpinner.addChangeListener( (e) -> mudarAvaliacaoPessoal(avaliacaoPessoalSpinner.getValue().toString())) ;

		pesquisaTextField.addKeyListener(new KeyAdapter() {
			@Override
			public void keyReleased(KeyEvent event) {
				if(event.getKeyCode()==KeyEvent.VK_ENTER) //Faz pesquisa somente se digitar ENTER
					pesquisaFilmes();
			}
		});

		blurayRadioButton.addItemListener((e) -> mudarValorBluray(blurayRadioButton.isSelected()));
		dvdRadioButton.addItemListener((e) -> mudarValorDVD(dvdRadioButton.isSelected()));

		//Define o Look And Feel
		try { UIManager.setLookAndFeel(LOOK_AND_FEEL); 
		SwingUtilities.updateComponentTreeUI(this);
		} catch (Exception e) {}

		setResizable(false);
		setTitle(NOME_PROGRAMA);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 805, 541);
		setVisible(true);
	}

	private void mudarValorBluray(boolean selected) {
		if(filmesCarregados == null)
			return;
		listaDeFilmes.pesquisar(filmesCarregados.get(indexFilmeAtual)).setBluray(selected);
	}

	private void mudarValorDVD(boolean selected) {
		if(filmesCarregados == null)
			return;
		listaDeFilmes.pesquisar(filmesCarregados.get(indexFilmeAtual)).setDvd(selected);
	}

	private void mudarAvaliacaoPessoal(String value) {
		float valor = Float.parseFloat(value);
		if(filmesCarregados == null)
			return;
		listaDeFilmes.pesquisar(filmesCarregados.get(indexFilmeAtual)).setAvaliacao_pessoal(valor);
	}

	private void melhoresFilmes() {
		String opcoes[] = {"IMDB", "Pessoal"};

		//Exibe menu com opções.
		int opcao = showOptionDialog(this, "Deseja ordenar Filmes por Avaliação:", 
				String.format("%s | Melhores Filmes",NOME_PROGRAMA), DEFAULT_OPTION, 
				QUESTION_MESSAGE, null, opcoes , opcoes[0]);

		switch (opcao) {
		case 0:
			filmesCarregados = listaDeFilmes.obterFilmesOrdenadoPorAvaliacaoIMDB();
			break;
		case 1:
			filmesCarregados = listaDeFilmes.obterFilmesOrdenadoPorAvaliacaoPessoal();
			break;
		default:
			return;
		}
		indexFilmeAtual = 0;
		atualizaGUI();
	}

	private void anteriorFilme() {
		indexFilmeAtual--;

		atualizaGUI();
	}

	private void proximoFilme() {
		indexFilmeAtual++;

		atualizaGUI();
	}

	private void atualizaGUI() {
		if(filmesCarregados.size() == 0) 
			return;
		
		if(indexFilmeAtual > filmesCarregados.size())
			return;

		if(indexFilmeAtual >= filmesCarregados.size()-1) {
			proximoButton.setEnabled(false);
		}else {
			proximoButton.setEnabled(true);
		}

		if(indexFilmeAtual > 0) {
			anteriorButton.setEnabled(true);
		}else {
			anteriorButton.setEnabled(false);
		}

		Filme filme = filmesCarregados.get(indexFilmeAtual);

		String url_img = url + File.separatorChar + NOME_IMAGEM + filme.getId() + EXTENSAO_IMAGEM;

		StringBuilder diretorSB = new StringBuilder();
		List<String> elencoList = new ArrayList<String>();
		StringBuilder autoresSB = new StringBuilder();

		for(Pessoa p : filme.getPessoaList()) {
			String separador;
			if ( p.getProfissao().equalsIgnoreCase(DIRETOR) ){
				separador = diretorSB.isEmpty() ? "" : ",";
				diretorSB.append(String.format("%s %s", separador, p.getNome()));
			} else if ( p.getProfissao().equalsIgnoreCase(ARTISTA) ){
				elencoList.add(p.getNome());
			} else if ( p.getProfissao().equalsIgnoreCase(AUTOR)){
				separador = autoresSB.isEmpty() ? "" : ",";
				autoresSB.append(String.format("%s %s", separador, p.getNome()));
			}
		}

		posterLabel.setIcon(new ImageIcon(url_img));
		diretorTextField.setText(diretorSB.toString().trim());
		AutoresTextField.setText(autoresSB.toString().trim());
		imdbTextField.setText(String.format("%.1f", filme.getAvaliacao_imdb()));
		tituloDoFilmeLabel.setText(filme.getTitulo());
		anoLabel.setText(filme.getAno());
		anoLabel.setToolTipText(filme.getData_lancamento());
		duracaoLabel.setText(filme.getDuracao());
		faixaEtariaLabel.setText(filme.getClassificacao_indicativa());
		sinopseTextPane.setText(filme.getSinopse());
		elencoTable.setModel(new DefaultTableModel(new String[] {"Nº","Artista" }, elencoList.size()));
		for(int i=0; i<elencoList.size(); i++) {
			elencoTable.setValueAt(i+1, i, 0);
			elencoTable.setValueAt(elencoList.get(i), i, 1);
		}
		avaliacaoPessoalSpinner.setValue(filme.getAvaliacao_pessoal());
		dvdRadioButton.setSelected(filme.isDvd());
		blurayRadioButton.setSelected(filme.isBluray());
		
		generosPanel.removeAll();
		for(int i=0, x=6; i<filme.getGeneroList().size(); i++, x+=70) {
			JLabel categoria = new JLabel(filme.getGeneroList().get(i));
			categoria.setBounds(x, 6, 55, 16);
			generosPanel.add(categoria);
			generosPanel.updateUI();;
		}
		
	}

	private void pesquisaFilmes() {
		if(listaDeFilmes.tamanho() == 0) {
			showMessageDialog(this, "Não existe nenhum filme cadastrado.", 
					String.format("%s | Pesquisa", NOME_PROGRAMA), ERROR_MESSAGE);
			return;
		}

		String termo_pesquisado = pesquisaTextField.getText();
		if(termo_pesquisado.isBlank())
			return;

		filmesCarregados = listaDeFilmes.pesquisarFilmes(termo_pesquisado);

		indexFilmeAtual = 0;
		atualizaGUI();
	}

	private void obterFilmes() {
		String texto = importarArquivoTexto();
		if(texto == null) return;

		try {
			FilmotecaTexto.obterListaDeFilmes(texto, listaDeFilmes);
			showMessageDialog(this, String.format("Lista de Filmes foi importada \nVocê tem %d filmes ao todo.", listaDeFilmes.tamanho()), String.format("%s | Obter Filmes...", NOME_PROGRAMA), INFORMATION_MESSAGE);
		}catch(FilmotecaArquivoTextoException e) {
			showMessageDialog(this, e.getMessage(), String.format("%s | Obter Filmes...", NOME_PROGRAMA), ERROR_MESSAGE);
		}
		melhoresFilmes();
	}

	private String importarArquivoTexto() {
		String nomeArquivo = IgArquivo.dialogoAbrirArquivo(this, String.format("%s | Importar Arquivo", NOME_PROGRAMA) );
		if (nomeArquivo !=null) {
			String extensao = obterExtensao(nomeArquivo);
			nomeArquivo = String.format("%s%s", nomeArquivo,extensao != null ? "": ".txt");

			//Obtém o caminho das imagens
			url = nomeArquivo.substring(0, nomeArquivo.lastIndexOf(File.separatorChar));
			try { 
				return abrir(nomeArquivo);
			}catch(IOException e) {
				showMessageDialog(this, String.format("Erro ao importar o arquivo.\n\n%s", nomeArquivo), String.format("%s | Importar Arquivo", NOME_PROGRAMA), ERROR_MESSAGE);
			}
		}
		return null;
	}
}
