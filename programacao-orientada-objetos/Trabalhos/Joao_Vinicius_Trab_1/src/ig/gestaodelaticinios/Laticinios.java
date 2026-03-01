package ig.gestaodelaticinios;

import static gestaodelaticinios.componentes.EntradaESaida.*;
import static gestaodelaticinios.modelo.produto.Estoque.lerDadosProduto;
import static javax.swing.JOptionPane.CLOSED_OPTION;

import gestaodelaticinios.Dao.Arquivo;
import gestaodelaticinios.componentes.EntradaESaida;
import gestaodelaticinios.modelo.produto.Estoque;
import gestaodelaticinios.modelo.produto.Leite;
import gestaodelaticinios.modelo.produto.Queijo;
import gestaodelaticinios.modelo.venda.ItemDaVenda;
import gestaodelaticinios.modelo.venda.Venda;

public class Laticinios {
  public final String 
    NOME_PROGRAMA = "Gestão de Laticínios", 
	ALTERAR = "Alterar", 
	EXCLUIR = "Excluir", 
	RELATORIOS = "Relatórios",
	ESCOLHA = "Escolha uma opção";
  
  private Estoque estoque;
  
  private final int CAPACIDADE_ESTOQUE = 1000;
  
  
  public static void main (String[] args) {
	new Laticinios();
  }
  
  public Laticinios() {
	estoque = new Estoque(CAPACIDADE_ESTOQUE);
	menu();
  }
  
  public void menu() {
	int opcao;
	String[] opcoes = {"Vendas", "Adionar Leite", "Fazer Queijo", RELATORIOS, "demo"};
	// MOSTRA MENU COM OPÇÕES
	do {
	  opcao = EntradaESaida.menu(NOME_PROGRAMA, "Bem-Vindo!! O que deseja fazer ?", opcoes);
	  switch (opcao) {
	    case 0: vendas();break;
	    case 1: adicionarLeite(); break;
	    case 2: adicionarQueijo(); break;
	    case 3: relatorios();break;
	    case 4: mostrarEstoque();
	  }
	}while (opcao != CLOSED_OPTION);
	// FINALIZA O PROGRAMA
	System.exit(0);
  }
  
  public void mostrarEstoque() {
	estoque.relatorio();
  }
  
  public void adicionarLeite() {
	Leite leite = new Leite();
	String prompt[] = {"Tipo:", "Quantidade: ", "Data De Recebimento: ", "Preço: "};
	if(estoque.adicionarProduto(leite, prompt, "Adicionar Leite" )) {
	  msgInfo("Sucesso!", "Leite Cadastrado no estoque");
	}else
	  msgErro("Erro", "Operação cancelada");
  }

  public void adicionarQueijo() {
	float quantidadeLeiteEmEstoque = estoque.getQuantidadeEmEstoque("Leite", getDataAtual());
	//Validando se Existe leite no estoque para fabricar queijo
	if (quantidadeLeiteEmEstoque < Queijo.LEITE_NECESSARIO_PARA_FABRICACAO) {
	  msgErro("Erro", "Você não tem leite suficiente em estoque");
	  return; //Não existe Leite suficiente. Retorna pro menu principal.
	}	  
	Queijo queijo = new Queijo();
	String prompt[] = {"Você tem "+quantidadeLeiteEmEstoque+" Litros de Leite em estoque", "Quantidade: ", "Data de Fabricação: ", "Preço: "};
	
	//ler dados o produto queijo
	if(lerDadosProduto(queijo, prompt, "Lendo Dados de Queijo")) {
	  float quantidadeLeiteNecessarioFabricacao = queijo.getQuantidade() * Queijo.LEITE_NECESSARIO_PARA_FABRICACAO;
	  //verifica se quantidade passada é suportada
	  if ( quantidadeLeiteNecessarioFabricacao > quantidadeLeiteEmEstoque || queijo.getQuantidade() == 0) {
		msgErro("Erro", "Quantidade De Queijo não suportada. Para fabricar 1Kg Queijo você precisa de " +Queijo.LEITE_NECESSARIO_PARA_FABRICACAO+" Litros de Leite" );
		return; //Quantidade não suportada. Retorna pro menu inicial.
	  }
	  //Caso quantidade de queijo seja suportada adiciona queijo no estoque. Remove quantidade de leite usado.
	  estoque.adicionarProduto(queijo); 
	  msgInfo("Sucesso!", "Queijo Cadastrado no estoque");
	  estoque.removeQuantidade("Leite", quantidadeLeiteNecessarioFabricacao);
	}else
	  msgErro("Erro", "Operação cancelada");
  }
  
  public void vendas() {
	String nome; 
	int opcao;
	String[] opcoes = {Queijo.opcoes[0], Queijo.opcoes[1],Queijo.opcoes[2], Queijo.opcoes[3], Queijo.opcoes[4], "Finalizar Compra"};
	int numeroDeItens = 0;
	Venda venda = new Venda();
	
	nome = lerString("Bem vindo a vendas!", "Nome:", false);
	if (nome == null) return; //caso o usuario cancelar
	
    //	new Venda(tipo, quantidade, Data)
	do {
	  String mensagem;
	  ItemDaVenda item;
	  // menu personalizado para cliente
	  mensagem = (numeroDeItens == 0) 
		  		? String.format("Olá %s, adicione itens ao carrinho" , nome)
		  		: String.format("Olá %s, adicione itens ao carrinho (%d)", nome, numeroDeItens);
	  opcao = EntradaESaida.menu("Vendas", mensagem, opcoes);
	  
	  //Adiciona itens 
	  if (opcao > 0 && opcao < 5) {
		float quantidade = lerNumeroReal("Quantidade:", "Por favor, digite a quantidade.");
		float preco = lerNumeroReal("Preço:", "Por favor, digite a preço.");
		item = new ItemDaVenda(Queijo.opcoes[opcao], quantidade, preco);
		System.out.println(item);
		venda.inserirItemDaVenda(item);
	  }else if (opcao == 5) {
		msgAlerta("compra finalizada", mensagem);
	  }
	  
	  numeroDeItens++;
	} while (opcao != CLOSED_OPTION);
  }
  
  //RELATORIOS
  public void relatorios() {
	int opcao;
	String[] opcoes = {"Relatório Geral de Produção", "Relatório Diário de Produção", "Relatório de Vendas", "TODOS", "VOLTAR"};
	// MOSTRA MENU COM OPÇÕES
	do {
	  opcao = EntradaESaida.menu(RELATORIOS, ESCOLHA, opcoes);
	  switch (opcao) {
		case 0: System.out.println("gerando relatorio geral de producao...");break;
		case 1: System.out.println("gerando relatorio diario de producao");break;
		case 2: System.out.println("gerando relatorio de vendas...");break;
		case 3: System.out.println("gerando todos os relatorios...");
		case 4: opcao = CLOSED_OPTION;
	  }
	}while (opcao != CLOSED_OPTION);
  }
  
}//Fim classe Gestao de Laticinios
