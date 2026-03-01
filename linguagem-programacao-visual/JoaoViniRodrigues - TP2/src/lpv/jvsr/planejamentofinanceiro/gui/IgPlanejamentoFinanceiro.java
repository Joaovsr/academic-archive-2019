package lpv.jvsr.planejamentofinanceiro.gui;

import static javax.swing.JOptionPane.INFORMATION_MESSAGE;
import static javax.swing.JOptionPane.showConfirmDialog;
import static javax.swing.JOptionPane.showInputDialog;
import static javax.swing.JOptionPane.showMessageDialog;
import static lpv.jvsr.planejamentofinanceiro.helpers.Helpers.mesesString;
import static lpv.jvsr.planejamentofinanceiro.helpers.Helpers.tiposReceitaString;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.event.InputEvent;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.List;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.KeyStroke;
import javax.swing.border.TitledBorder;
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import javax.swing.table.DefaultTableModel;

import lpv.jvsr.planejamentofinanceiro.bd.Database;
import lpv.jvsr.planejamentofinanceiro.dao.OrcamentoDAO;
import lpv.jvsr.planejamentofinanceiro.modelo.Despesa;
import lpv.jvsr.planejamentofinanceiro.modelo.FinancasMensal;
import lpv.jvsr.planejamentofinanceiro.modelo.Orcamento;
import lpv.jvsr.planejamentofinanceiro.modelo.Receita;

public class IgPlanejamentoFinanceiro extends JFrame {

	private FinancasMensal financasMensal;
	private Orcamento orcamento;

	private JComboBox<String> mesComboBox;
	private JComboBox<String> tipoReceitaComboBox;
	private JTextField valorReceitaTextField;
	private JTextField totalMensalTextField;
	private JTextField totalAPagarTextField;
	private JTextField totalPagoTextField;
	private JTextField saldoTextField;
	private JTable despesasTable;
	private Database database;
	private JLabel erroLabel;
	/**  
	 * Create the GUI.
	 */
	public IgPlanejamentoFinanceiro(Database db) {
		orcamento = new Orcamento("Planejamento Financeiro");
		financasMensal = new FinancasMensal(mesesString[0]);
		orcamento.adicionarFinanca(financasMensal);

		this.database = db;

		//Balanço Panel
		JPanel balancoPanel = new JPanel();
		balancoPanel.setBorder(new TitledBorder(null, "Balanço Mensal", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		getContentPane().add(balancoPanel, BorderLayout.SOUTH);

		JLabel totalMensalLabel = new JLabel("Total Mensal:");
		balancoPanel.add(totalMensalLabel);

		totalMensalTextField = new JTextField();
		totalMensalTextField.setEditable(false);
		balancoPanel.add(totalMensalTextField);
		totalMensalTextField.setColumns(10);

		JLabel totalAPagarLabel = new JLabel("Total a Pagar:");
		balancoPanel.add(totalAPagarLabel);

		totalAPagarTextField = new JTextField();
		totalAPagarTextField.setEditable(false);
		balancoPanel.add(totalAPagarTextField);
		totalAPagarTextField.setColumns(10);

		JLabel totalPagoLabel = new JLabel("Total Pago:");
		balancoPanel.add(totalPagoLabel);

		totalPagoTextField = new JTextField();
		totalPagoTextField.setEditable(false);
		balancoPanel.add(totalPagoTextField);
		totalPagoTextField.setColumns(10);

		JLabel saldoLabel = new JLabel("Saldo:");
		balancoPanel.add(saldoLabel);

		saldoTextField = new JTextField();
		saldoTextField.setEditable(false);
		balancoPanel.add(saldoTextField);
		saldoTextField.setColumns(10);

		//Despesas Mensais Panel
		JPanel despesasPanel = new JPanel();
		despesasPanel.setBorder(new TitledBorder(null, "Despesas Mensais", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		getContentPane().add(despesasPanel, BorderLayout.CENTER);

		despesasTable = new JTable();
		despesasTable.setSurrendersFocusOnKeystroke(true);
		despesasTable.setShowVerticalLines(true);
		despesasTable.setShowHorizontalLines(true);
		despesasTable.setModel(new DefaultTableModel(new String[] {"Data","Descrição","Valor", "Situação"}, 25));

		despesasTable.getColumnModel().getColumn(0).setPreferredWidth(79);
		despesasTable.getColumnModel().getColumn(1).setPreferredWidth(106);
		despesasTable.getColumnModel().getColumn(2).setPreferredWidth(238);
		despesasTable.getColumnModel().getColumn(3).setPreferredWidth(110);

		despesasPanel.setLayout(new BorderLayout(0, 0));
		despesasPanel.add( new JScrollPane(despesasTable), BorderLayout.CENTER);

		//Receita Panel

		JPanel receitaPanel = new JPanel();
		receitaPanel.setBorder(new TitledBorder(null, "Receita", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		receitaPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 5, 5));
		getContentPane().add(receitaPanel, BorderLayout.NORTH);

		JLabel mesLabel = new JLabel("Mês:");
		mesLabel.setDisplayedMnemonic(KeyEvent.VK_M);
		receitaPanel.add(mesLabel);

		mesComboBox = new JComboBox<>();
		mesComboBox.setModel(new DefaultComboBoxModel<String>(mesesString));
		receitaPanel.add(mesComboBox);

		JLabel tipoReceitaLabel = new JLabel("Tipo:");
		tipoReceitaLabel.setDisplayedMnemonic(KeyEvent.VK_T);
		receitaPanel.add(tipoReceitaLabel);

		tipoReceitaComboBox = new JComboBox<>();
		tipoReceitaComboBox.setModel(new DefaultComboBoxModel<String>(tiposReceitaString));
		receitaPanel.add(tipoReceitaComboBox);

		JLabel valorLabel = new JLabel("Valor:");
		valorLabel.setDisplayedMnemonic(KeyEvent.VK_V);
		receitaPanel.add(valorLabel);

		valorReceitaTextField = new JTextField();
		receitaPanel.add(valorReceitaTextField);
		valorReceitaTextField.setColumns(10);

		erroLabel = new JLabel("");
		erroLabel.setForeground(Color.RED);
		receitaPanel.add(erroLabel);

		//JMenuBar
		JMenuBar menuBar = new JMenuBar();
		setJMenuBar(menuBar);

		JMenu orcamentoMenu = new JMenu("Orçamento");
		JMenu pesquisarMenu = new JMenu("Pesquisar");
		JMenu ajudaMenu = new JMenu("Ajuda");

		orcamentoMenu.setMnemonic(KeyEvent.VK_O);
		pesquisarMenu.setMnemonic(KeyEvent.VK_P);
		ajudaMenu.setMnemonic(KeyEvent.VK_A);

		menuBar.add(orcamentoMenu);
		menuBar.add(pesquisarMenu);
		menuBar.add(ajudaMenu);

		JMenuItem novoMenuItem = new JMenuItem("Novo");
		novoMenuItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_N, InputEvent.CTRL_DOWN_MASK));
		JMenuItem abrirMenuItem = new JMenuItem("Abrir...");
		JMenuItem gravarMenuItem = new JMenuItem("Gravar...");
		JMenuItem sairMenuItem = new JMenuItem("Sair");
		sairMenuItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_X, InputEvent.CTRL_DOWN_MASK));
		JMenuItem pesquisarDespesasMenuItem = new JMenuItem("Despesas...");
		JMenuItem sobreMenuItem = new JMenuItem("Sobre o Planejamento Financeiro");

		abrirMenuItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_A, InputEvent.CTRL_DOWN_MASK));
		gravarMenuItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_G, InputEvent.CTRL_DOWN_MASK));
		pesquisarDespesasMenuItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_P, InputEvent.CTRL_DOWN_MASK));

		orcamentoMenu.add(novoMenuItem);
		orcamentoMenu.add(abrirMenuItem);
		orcamentoMenu.add(gravarMenuItem);

		JMenuItem salvarComoMenuItem = new JMenuItem("Salvar Como...");
		salvarComoMenuItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, InputEvent.CTRL_DOWN_MASK));
		orcamentoMenu.add(salvarComoMenuItem);

		JSeparator separator = new JSeparator();
		orcamentoMenu.add(separator);
		orcamentoMenu.add(sairMenuItem);
		pesquisarMenu.add(pesquisarDespesasMenuItem);
		ajudaMenu.add(sobreMenuItem);

		//Listeners
		mesComboBox.addItemListener(new ItemListener() {
			public void itemStateChanged(ItemEvent e) {
				if(e.getStateChange() == ItemEvent.SELECTED) {
					mudarFinancaMensal();
				}
			}
		});
		tipoReceitaComboBox.addItemListener(new ItemListener() {
			public void itemStateChanged(ItemEvent e) {
				if(e.getStateChange() == ItemEvent.SELECTED) {
					atualizarCamposGUIValorReceita();
				}
			}
		});
		valorReceitaTextField.addKeyListener(new KeyAdapter() {
			@Override
			public void keyReleased(KeyEvent event) {
				adicionarReceita();
			}

		});
		despesasTable.getModel().addTableModelListener(new TableModelListener() {
			public void tableChanged(TableModelEvent e) {
				adicionarDespesa();
			}
		});

		//Menu bar itens listeners
		pesquisarDespesasMenuItem.addActionListener((e) -> new IgPesquisarDespesa(despesasTable, this));
		sobreMenuItem.addActionListener((e) -> new IgSobrePlanejamentoFinanceiro(this));
		novoMenuItem.addActionListener((e) -> novoOrcamento());
		gravarMenuItem.addActionListener((e) -> gravarOrcamento());
		abrirMenuItem.addActionListener((e) -> abrirOrcamento());
		sairMenuItem.addActionListener((e) -> fecharPrograma());
		salvarComoMenuItem.addActionListener((e) -> salvarComo());

		atualizarTodosOsCamposGUI();
		
		addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) {
				fecharPrograma();
			}
		});
		
		
		setBounds(100, 100, 822, 484);
		setTitle("Planejamento Financeiro");
		setVisible(true);
	}

	private void novoOrcamento() {
		String titulo =  showInputDialog(this, "Digite o título do novo Planejamento Financeiro", "Planejamento Financeiro | Novo", INFORMATION_MESSAGE);
		setTitle(titulo);
		orcamento = new Orcamento(titulo);
		financasMensal = new FinancasMensal(mesesString[0]);
		orcamento.adicionarFinanca(financasMensal);

		atualizarTodosOsCamposGUI();
	}

	private void fecharPrograma() {
		int opcaofechar =  showConfirmDialog(this, "Deseja salvar?", "Planejamento Financeiro | Fechar", INFORMATION_MESSAGE);
		
		switch (opcaofechar) {
		case 0:
			gravarOrcamento();
			break;
		case 1:
			System.exit(0);
			break;
		case 2:
			return;
		default:
			return;
		}
	}
	
	private void abrirOrcamento() {
		JList<String> opcoesOrcamentoJList = new JList<String>();;

		OrcamentoDAO orcamentoDAO = new OrcamentoDAO(database.getConnection());

		List<Orcamento> orcamentos = orcamentoDAO.listaOrcamentos();
		
		if(orcamentos.size() == 0) {
			showMessageDialog(this, "Não existe orçamentos", "Planejamento Financeiro | Abrir", INFORMATION_MESSAGE);
			return;
		}

		new IgAbrirOrcamento(opcoesOrcamentoJList, orcamentos, this);

		int indexOrcamento = opcoesOrcamentoJList.getSelectedIndex();

		if(indexOrcamento == -1) // Usuário canceleou pesquisa
			return;

		orcamento = orcamentos.get(indexOrcamento);

		financasMensal = orcamento.pesquisar(mesesString[0]);

		if(financasMensal == null)
			financasMensal = new FinancasMensal(mesesString[0]);
		
		mesComboBox.setSelectedIndex(0);
		tipoReceitaComboBox.setSelectedIndex(0);
		
		atualizarTodosOsCamposGUI();
	}

	private void gravarOrcamento() {
		if(orcamento.getTitulo().equalsIgnoreCase("Planejamento Financeiro")) 
			if(!salvarComo())
				return;
		
		OrcamentoDAO orcamentoDAO = new OrcamentoDAO(database.getConnection());

		if(orcamentoDAO.recuperaOrcamento(orcamento) == null)
			orcamentoDAO.adiciona(orcamento);
		else 
			orcamentoDAO.altera(orcamento);
		
	}

	private boolean salvarComo() {
		if(renomearOrcamento()) {
			gravarOrcamento();
			return true;
		}
		return false;
	}

	private boolean renomearOrcamento() {
		String titulo = showInputDialog(this, "Escolha o título para orçamento:","Planejamento Financeiro | Renomear", INFORMATION_MESSAGE);
		
		if (titulo==null)
			return false;
		
		orcamento.setTitulo(titulo);
		setTitle(titulo);
		return true;
	}

	//Cadastra a financaMensal atual e muda para financaMensal requerida em mesComboBox
	private void mudarFinancaMensal() {
		adicionarFinancaMensal();//Salva a financaMensal antes de mudar para outra

		//Pesquisa na em orcamento se já existe
		financasMensal = orcamento.pesquisar(mesesString[mesComboBox.getSelectedIndex()]);

		//Se não existir cria uma nova
		if(financasMensal == null)
			financasMensal = new FinancasMensal(mesesString[mesComboBox.getSelectedIndex()]);

		atualizarTodosOsCamposGUI();
	}

	//Novo orcamento

	//Limpa todos os Campos da GUI
	
	private void limparTodosOsCamposGUI() {
		limparCamposTextField(valorReceitaTextField, totalMensalTextField, totalAPagarTextField, totalPagoTextField, saldoTextField);
		//Limpa A JTable
		for(int l = 0; l < despesasTable.getRowCount(); l++)
			for(int c = 0; c < despesasTable.getColumnCount(); c++)
				despesasTable.setValueAt("", l, c);
	}

	//Limpa os campos JTextfiled passados por parâmetro
	private void limparCamposTextField(JTextField... textfield ) {
		for(JTextField tf : textfield)
			tf.setText("");
	}

	//Atualiza Todos os campos de acordo com financasMensal atual
	private void atualizarTodosOsCamposGUI() {
		limparTodosOsCamposGUI();
		atualizarCamposGUIValorReceita();
		atualizarCamposGUIBanlancoGeral();
		atualizarCamposGUITabelaDespesa();
	}

	//Limpa os campos de despesa da tabela
	private void atualizarCamposGUITabelaDespesa() {
		for(int i=0; i<despesasTable.getRowCount(); i++) {
			Despesa despesa = financasMensal.pesquisarDespesa(i);
			if(despesa != null ) {
				despesasTable.setValueAt(despesa.getData(), i, 0);
				despesasTable.setValueAt(despesa.getDescricao(), i, 1);
				despesasTable.setValueAt(String.format("%.2f", despesa.getValor()), i, 2);
				despesasTable.setValueAt(despesa.getSituacao(), i, 3);

			}
		}	
	}

	//Atualiza os campos de balanco geral da GUI
	private void atualizarCamposGUIBanlancoGeral() {
		totalMensalTextField.setText(String.format("%.2f", financasMensal.getTotalDespesas()));
		totalAPagarTextField.setText(String.format("%.2f", financasMensal.getTotalAPagar()));
		totalPagoTextField.setText(String.format("%.2f", financasMensal.getTotalPago()));
		saldoTextField.setText(String.format("%.2f", financasMensal.getSaldo()));
	}

	//Atualiza os cmapos de valor recieta da GUI
	private void atualizarCamposGUIValorReceita() {
		Receita receita = financasMensal.pesquisarReceita(tiposReceitaString[tipoReceitaComboBox.getSelectedIndex()]);

		if(receita != null) {
			Double valor = receita.getValor();

			if (valor == 0.f)
				valorReceitaTextField.setText("");
			else
				valorReceitaTextField.setText(String.format("%.2f", valor));

		}else {
			valorReceitaTextField.setText("");
		}
	}


	//Atualiza/Cadastra a financaMensal
	private void adicionarFinancaMensal() {
		if(!orcamento.atualizarFinanca(financasMensal))
			orcamento.adicionarFinanca(financasMensal);
	}
	//Atualiza/Cadastra a despesa
	
	private void adicionarDespesa() {
		int linha = despesasTable.getEditingRow();
		int coluna = despesasTable.getEditingColumn();

		String valorDigitado;
		try {
			valorDigitado = despesasTable.getValueAt(linha, coluna).toString();
		}catch (Exception ex) {
			return;
		}

		Despesa despesa = financasMensal.pesquisarDespesa(linha);
		if(despesa == null)
			despesa = new Despesa(linha);

		switch (coluna) {
		case 0:
			despesa.setData(valorDigitado);
			break;
		case 1:
			despesa.setDescricao(valorDigitado);
			break;
		case 2:
		case 3:
			if(valorDigitado.length()>15 && coluna == 2) {
				erroLabel.setText("Valor muito alto não será considerado");
				return;
			}else
				erroLabel.setText("");
			valorDigitado = despesasTable.getValueAt(linha, 2).toString();
			Double valor;
			try { valor = Double.parseDouble(valorDigitado);}
			catch(NumberFormatException nfe) { valor = 0.;}
			despesa.setValor(valor);
			valorDigitado = despesasTable.getValueAt(linha, 3).toString();
			despesa.setSituacao(valorDigitado);
			break;
		default:
			break;
		}

		if(! financasMensal.atualizarDespesa(despesa))
			financasMensal.adicionarDespesa(despesa);
		
		if(coluna == 2 || coluna == 3) 
			financasMensal.atualizarValoresRelacionadosADespesa();

		adicionarFinancaMensal();

		atualizarCamposGUIBanlancoGeral();
	}

	//Atualiza/Cadastra a receita
	private void adicionarReceita() {
		String valorReceitaString = valorReceitaTextField.getText();
		Double valor = 0.;

		if(valorReceitaString.length()>15) {
			erroLabel.setText("Valor muito alto não será considerado");
			return;
		}
		else if (valorReceitaString.isBlank()) {
			erroLabel.setText("");
			valor = 0.;
		}
		else {
			try {
				valor = Double.parseDouble( valorReceitaString.replaceAll(",", ".") );
				erroLabel.setText("");
			}catch (NumberFormatException numberFormatException) {
				erroLabel.setText("valor inválido");
				return;
			}
		}
		String tipo = tiposReceitaString[tipoReceitaComboBox.getSelectedIndex()];

		if(!financasMensal.atualizarReceita(new Receita(tipo, valor)))
			financasMensal.adicionarReceita(new Receita(tipo, valor));
		
		financasMensal.atualizarValoresRelacionadosAReceita();

		adicionarFinancaMensal();
		atualizarCamposGUIBanlancoGeral();
	}

}//class IgPlanejamentoFinanceiro
