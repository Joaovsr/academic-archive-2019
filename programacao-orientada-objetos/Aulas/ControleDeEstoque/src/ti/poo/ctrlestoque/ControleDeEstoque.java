package ti.poo.ctrlestoque;

import static javax.swing.JOptionPane.YES_OPTION;
import static javax.swing.JOptionPane.CLOSED_OPTION;

import static tsi.too.es.EntradaESaida.*; 

import java.awt.Dimension;

import javax.swing.JScrollPane;
import javax.swing.JTable;

import ti.poo.ctrlestoque.modelo.Estoque;
import ti.poo.ctrlestoque.modelo.Produto;
import tsi.too.es.EntradaESaida;

/**
 * Permite o usuário gerenciar (cadastrar, consultar, alterar, excluir e exibir um relatório) os dados de todos os produtos do estoque. Esse programa gerencia somente um estoque.  
 */
public class ControleDeEstoque {
	private Estoque estoque; // Relação de produtos do estoque.
	
	private final String NOME_PROGRAMA = "Controle de Estoque", CADASTRAR = "Cadastrar", CONSULTAR = "Consultar", ALTERAR = "Alterar", EXCLUIR = "Excluir", RELATORIO = "Relatório";
	
	/**
	 * Cria o estoque e exibe o menu do programa.
	 */
	public ControleDeEstoque() {
		estoque = new Estoque();
		menu();
	}

	/**
	 * Inicia o aplicativo Java GUI.
	 */
	public static void main(String[] args) {
		new ControleDeEstoque();
	}
	
	/**
	 * Exibe o menu de comandos do programa. Lê, valida e executa a opção do usuário. 
	 */
	public void menu() {
		int opcao;
		
		// Fornece as opções do menu do programa. 
		String[] opcoes = {CADASTRAR, CONSULTAR, ALTERAR, EXCLUIR, RELATORIO};
		
		// Finaliza o programa quando o usuário clicar no botão Fechar.
		do { // Exibe o menu do programa e lê a opção escolhida pelo usuário.
		       opcao = EntradaESaida.menu(NOME_PROGRAMA, "Escolha um comando abaixo.", opcoes);
		       
		       // Valida e executa a opção do usuário.
		       switch (opcao) {
		       case 0: cadastrar(); break;
		       case 1: consultar(CONSULTAR); break;
		       case 2: alterar(); break;
		       case 3: excluir(); break;
		       case 4: relatorio(); break;
		       }
		} while (opcao != CLOSED_OPTION);
		
		// Finaliza o programa Java GUI.
		System.exit(0);
	} 

	/**
	 * Lê os dados do produto e cadastra no estoque.
	 */
	public void cadastrar() { 
		String[] prompt = {"Nome do produto:", "Quantidade em estoque:", "Preço unitário: R$"};
		Produto produto = new Produto(); 
		
		// Lê os dados do produto e verifica se os dados foram lidos. Se sim, realiza o cadastro.
		if (lerDadosProduto(produto, prompt, CADASTRAR, false)) {
			// Armazena o produto no estoque.
			estoque.adicionarProduto(produto); 
			
			// Exibe mensagem de confirmação de cadastro.
			msgInfo("Produto cadastrado com sucesso.", CADASTRAR); 
		}
	} 
	
	/**
	 * Lê o nome do produto, pesquisa no estoque e, se estiver cadastrado, exibe os seus dados; caso contrário, exibe mensagem de erro. O parâmetro modulo deve receber o nome do módulo. 
	 * Os nomes válidos são CONSULTAR, ALTERAR e EXCLUIR. Exibe os dados do produto somente se modulo for CONSULTAR e EXCLUIR. 
	 * Este método retorna null se o usuário cancelar a operação de leitura, caso contrário, será retornado a referência do objeto Produto.
	 */
	public Produto consultar(String modulo) { 
		// Lê e valida o nome do produto. Verifica se o usuário cancelou a operação.
		String nome = lerString("Nome do Produto:", modulo, "Você deve fornecer o nome do produto.", false);
		if (nome == null) return null;
		
		// Pesquisa o nome do produto.
		Produto produto = estoque.pesquisarProduto(nome);
		
		// Verifica se o produto foi encontrado. Exibe os dados do produto somente se modulo for CONSULTAR ou EXCLUIR. 
		if (produto != null) {
			if (modulo.equals(CONSULTAR) || modulo.equals(EXCLUIR)) 
				msgTexto(produto.toString(), modulo);
		}
		else
			msgErro("O produto " + nome + " não está cadastrado no estoque.", modulo);
		return produto;
	}

	/**
	 * Lê o nome do produto, pesquisa no estoque e, se estiver cadastrado, exibe os seus dados e permite o usuário digitar os novos dados. 
	 * O código do produto não pode ser alterado. Se o produto não estiver cadastrado exibe mensagem de erro.
	 */
	public void alterar() { 
		// Lê o nome do produto e pesquisa no estoque. Se o nome não estiver cadastrado exibe a mensagem de erro.
		Produto produto = consultar(ALTERAR);
		
		// Se o produto está cadastrado permite a alteração dos dados.
		if (produto != null) {
			String[] prompt = {String.format("Nome do produto: %s\nNovo nome do produto:", produto.getNome()), 
							   String.format("Quantidade em estoque: %d\nNova quantidade em estoque:", produto.getQuantidade()),
							   String.format("Preço unitário: R$ %1.2f\nNovo preço unitário: R$ ", produto.getPreco())};
			
			Produto novoProduto = new Produto(produto.getNome(), produto.getQuantidade(), produto.getPreco()); 
			
			/* Lê os novos dados do produto e verifica se os dados do produto foram lidos. Se sim, realiza a alteração somente se os novos dados fornecidos pelo usuário realmente são diferentes dos dados atuais do produto. 
			 */
			if (lerDadosProduto(novoProduto, prompt, ALTERAR, true)) { 
				boolean alterou = false;
				
				if (!novoProduto.getNome().equals(produto.getNome())) { 
					produto.setNome(novoProduto.getNome()); alterou = true; 
				}
				
				if (novoProduto.getQuantidade() != produto.getQuantidade()) { 
					produto.setQuantidade(novoProduto.getQuantidade()); alterou = true; 
				}
				
				if (novoProduto.getPreco() != produto.getPreco()) { 
					produto.setPreco(novoProduto.getPreco()); alterou = true; 
				}
				
				if (alterou) 
					msgInfo("Alteração realizada com sucesso.", ALTERAR);
			}
		} 
	} // alterar()
	
	/**
	 * Lê o nome do produto, pesquisa no estoque e, se estiver cadastrado, exibe os seus dados; caso contrário, exibe mensagem de erro. 
	 * Exibe mensagem solicitando confirmação de exclusão ao usuário. Se a resposta for afirmativa exclui o produto do estoque, se não a operação é cancelada.
	 */
	public void excluir () { 
		// Lê o nome do produto e pesquisa no estoque. Se o nome não estiver cadastrado exibe a mensagem de erro.
		Produto produto = consultar(EXCLUIR);
		
		// Se o produto estiver cadastrado exibe mensagem solicitando uma confirmação de exclusão. Exclui os dados do produto se a resposta for afirmativa.
		if (produto != null && msgConfirma(String.format("Confirma a exclusão dos dados do(a) produto(a) %s?", produto.getNome()), EXCLUIR) == YES_OPTION) {
			estoque.excluirProduto(produto.getNome());
			msgInfo("Produto excluído com sucesso.", EXCLUIR); 
		}
	}
	
	/**
	 * Exibe os dados de todos os produtos do estoque.
	 */
	public void relatorio () {
		// Cria a matriz com o número de linhas igual ao número de produtos cadastrado no estoque.
		String estoque[][] = new String[this.estoque.getTamanho()][4], // Representa todos os dados dos produtos do estoque. 
		       nomeColunas[] = {"Código", "Nome", "Quantidade", "Preço"}; // Define os nomes das colunas da tabela.
		
		// Cria a tabela (componente GUI Swing) que exibirá os dados do relatório. 
		JTable relatorioTable = new JTable(estoque, nomeColunas);
		
		// Obtém os dados de todos os produtos do estoque para preencher as células da tabela (matriz estoque).
		Produto[] produtos = this.estoque.relatorio();
		for (int lin = 0; lin < produtos.length; lin++) {
			estoque[lin][0] = Integer.toString(produtos[lin].getCodigo()) ;
			estoque[lin][1] = produtos[lin].getNome();
			estoque[lin][2] = Integer.toString(produtos[lin].getQuantidade());
			estoque[lin][3] = "R$ " + Float.toString(produtos[lin].getPreco());
		}
		
		// Cria um painel rolável (JScrollPane) para exibir a tabela. A tabela é adicionada ao painel rolável.
		JScrollPane scrollPane = new JScrollPane(relatorioTable);
		
		// Define o tamanho (largura e altura), em pixels, do painel rolável.
		scrollPane.setPreferredSize(new Dimension(500, 200));
		
		// Exibe o relatório colocando o painel rolável na caixa de diálogo. 
		msgInfo(scrollPane, RELATORIO);
	}
	
	/**
	 * Lê os dados do produto. Os parâmetros são:
	 * 
	 * - produto: referência do objeto Produto onde os dados serão armazenados. 	
	 * - prompt: texto exibido na caixa de diálogo. São 3 prompts a serem usados pelo método, um para cada um dos dados 
	 * 			  a serem lidos: nome, quantidade e preço do produto. 
	 * - titulo: texto da barra de título da caixa de diálogo.
	 * - opcional: se true aceita que o valor fique vazio, se false o valor não pode ser vazio.
	 * 
	 * Este método retorna false se o usuário cancelar a operação de leitura, caso contrário retorna true.
	 * 
	 * ATENÇÃO: A solução de passar a referência do objeto Produto foi escolhida para possibilitar ao código cliente s
	 * 			        (p. ex., o método alterar) verificar se os dados atuais do produto foram realmente alterados pelo usuário. Essa 
	 * 			        alteração se baseia em verificar se os dados atuais são diferentes dos novos dados fornecidos pelo usuário, e não
	 * 			        comparando com valores constantes, como por exemplo, strings vazias ("") e -1. Essas constantes podem representar 
	 * 			        valores válidos em outros programas, sendo assim, a solução de comparar o atual com o novo é melhor para confirmar 
	 * 			        se de fato ocorreu alteração. Os dados do produto serão modificados apenas se os valores fornecidos pelo usuário não forem nulos.
	 * </p>   
	 */
	private boolean lerDadosProduto(Produto produto, String[] prompt, String titulo, boolean opcional) {
		Integer quantidade = -1;
		Float preco = -1f;
		
		// Lê o nome do produto.
		String nome = lerString(prompt[0], titulo, "Você deve fornecer o nome do produto.", opcional);
		
		// Verifica se o usuário cancelou a operação.
		if (nome == null) return false; 
		else if (!nome.equals("")) // Define o novo nome apenas se opcional é true e o valor lido não for vazio. 
				produto.setNome(nome);
		
		/* Lê a quantidade do produto em estoque. 
		 * 
		 * ATENÇÃO: Não foi utilizado o método lerNumeroInteiro porque seria necessário tratar exceção quando o usuário deixar o 
		 * 			         campo quantidade vazio e opcional for true. O tratamento de exceção será apresentado no futuro. 
		 */
		do { String quantidadeTemp = lerString(prompt[1], titulo, "Você deve fornecer um número inteiro.", opcional);
		
			// Verifica se o usuário cancelou a operação. Converte o valor lido somente se ele não for vazio.
			if (quantidadeTemp == null) 
				return false;
			else if (!quantidadeTemp.equals("")) 
					     quantidade = Integer.parseInt(quantidadeTemp);
			else 
				break; // Cancela a leitura somente se opcional é true e o valor lido estiver vazio.
			
			// Exibe mensagem de erro se quantidade negativa.
			if (quantidade < 0) 
				msgErro("A quantidade do produto em estoque deve ser um número inteiro positivo.", titulo);
			else 
				produto.setQuantidade(quantidade);
		} while (quantidade < 0);
		
		/* Lê o preço do produto em estoque. 
		 * 
		 * ATENÇÃO: Não foi utilizado o método lerNumeroReal porque seria necessário tratar exceção quando o usuário deixar o 
		 * 			         campo preço vazio e opcional for true. O tratamento de exceção será apresentado no futuro.
		 */ 
		do { String precoTemp = lerString(prompt[2], titulo, "Você deve fornecer um número real.", opcional);
		
			// Verifica se o usuário cancelou a operação. Converte o valor lido somente se ele não for vazio. 
			if (precoTemp == null) 
				return false;
			else if (!precoTemp.equals("")) 
				preco = Float.parseFloat(precoTemp);
			else break; // Cancela a leitura somente se opcional é true e o valor lido estiver vazio.
				
			// Exibe mensagem de erro se preço negativo.
			if (preco < 0) 
				msgErro("O preço do produto deve ser um número real positivo.", titulo);
			else 
				produto.setPreco(preco);
		} while (preco < 0);
		return true;
	} // lerDadosProduto()
} // class ControleDeEstoque

