package ti.poo.ctrlestoque.modelo;

/**
 * Esta classe representa uma lista de produtos que estão armazenados no estoque. Ela fornece vários serviços (métodos) para manipulação do estoque. 
 */ 
public class Estoque {
	private Produto estoque[]; // Representa a relação de produtos do estoque (array de objetos da classe Produto).
	private int tamanho; // Indica o número atual de produtos armazenados no estoque.
	private final int CAPACIDADE; // Indica a capacidade máxima de armazenagem do estoque.
	          
	// Define a capacidade padrão de armazenagem dos estoque criados pelo construtor default.
	public static final int CAPACIDADE_PADRAO = 100;
	
	/**
	 * Cria um estoque com capacidade máxima de armazenamento definida por CAPACIDADE_PADRAO.
	 */
	public Estoque() {
		this(CAPACIDADE_PADRAO);
	}

	/**
	 * Cria um estoque com capacidade máxima de armazenamento definida por capacidade.
	 */
	public Estoque(int capacidade) {
		CAPACIDADE = capacidade;
		estoque = new Produto[CAPACIDADE];
	}

	/**
	 * Obtém o número atual de produtos cadastrados no estoque.
	 */
	public int getTamanho() {
		return tamanho;
	}

	/**
	 * Obtém o número máximo de produtos que podem ser armazenados no estoque.
	 */
	public int getCAPACIDADE() {
		return CAPACIDADE;
	}

	@Override
	public String toString() {
		return String.format("Estoque com %d produtos armazenados e com capacidade máxima de armazenamento de %d produtos.", tamanho, CAPACIDADE);
	}
	
	/**
	 * Adiciona um produto no estoque.
	 * Retorna true se o produto foi cadastrado, caso contrário retorna false.
	 */
	public boolean adicionarProduto(Produto produto) {
		// Verifica se há espaço disponível no estoque.
		if (tamanho < CAPACIDADE) {
			estoque[tamanho++] = produto; // Armazena o produto e contabiliza o número atual de produtos cadastrados.
			return true;
		}
		return false;
	}
	
	/**
	 * Pesquisa um produto no estoque usando o seu código.
	 * Retorna o produto se o seu código estiver cadastrado no estoque, se não retorna null.
	 */
	public Produto pesquisarProduto(int codigo) {
		int indice = 0;
		
		// Percorre o estoque para procurar o código do produto.
		for (Produto produto : estoque)
			if (codigo == produto.getCodigo())
				return produto; // Código de produto cadastrado.
			else 
				// Verifica se busca já testou todos os produtos cadastrados. Se sim, encerra a busca. 
				if (indice++ == tamanho - 1) 
					break;
		
		return null; // Código de produto não cadastrado.
	}
	
	/**
	 * Pesquisa um produto no estoque usando o seu nome.
	 * Retorna o produto se o seu nome estiver cadastrado no estoque, se não retorna null.
	 */
	public Produto pesquisarProduto(String nome) {
		int indice = obterLocalizacaoProduto(nome);
		
		//  Verifica se o nome do produto foi localizado no estoque.
		return (indice != -1) ? estoque[indice] : null; 
	}
	
	/**
	 * Exclui um produto do estoque. 
	 * Retorna true se o produto foi excluído ou false se não.
	 */
	public boolean excluirProduto(String nome) {
		// Obtém o produto a ser removido do estoque.
		Produto produto = pesquisarProduto(nome);
		
		// Verifica se o índice é válido, ou seja, se os dados do produto foram recuperados.
		if (produto != null) {
			// Exclui o produto sobrescrevendo-o com a referência do último produto do estoque. 
			estoque[obterLocalizacaoProduto(nome)] = estoque[tamanho - 1];
			
			// Marca a última posição do estoque como nula para manter apenas uma única referência para o último produto do estoque.
			estoque[tamanho - 1] = null;
			
			// Registra que um produto foi removido.
			tamanho--;
			return true;
		}
		return false;
	}
	
	/**
	 * Obtém uma cópia da relação de produtos do estoque.
	 */
	public Produto[] relatorio() {
		/*
		 *  O comando abaixo retorna a referência do array de objetos estoque, o que permite alterar diretamente os produtos
		 *  do array fora da classe. Isso quebra o encapsulamento, por isso não será feito.
		 *  
		 *  return estoque; 
		 *  
		 *  A solução para manter o encapsulamento será criar um novo array para receber a cópia de cada objeto Produto do estoque. 
		 *  Assim o código cliente conseguirá alterar diretamente somente os dados das cópias dos produtos e não os dados armazenados no array estoque,
		 *  ou seja, os dados originais. Este tipo de cópia é chamado de cópia profunda.
		 */
		Produto[] estoqueTemporario = new Produto[tamanho]; 
		
		// Copia os produtos para o novo estoque.
		for (int indice = 0; indice < tamanho; indice++) 
			estoqueTemporario[indice] = new Produto(estoque[indice].getCodigo(), estoque[indice].getNome(), estoque[indice].getQuantidade(), estoque[indice].getPreco());
		
		return estoqueTemporario;
	}
	
	/**
	 * Obtém a localização do produto no estoque.
	 * Retorna a posição do produto no estoque se o seu nome estiver cadastrado no estoque, caso contrário retorna -1.
	 */
	private int obterLocalizacaoProduto(String nome) {
		// Percorre o estoque para procurar o nome do produto.
		for (int indice = 0; indice < tamanho; indice++)
			// Verifica se o nome pesquisado é igual ao nome do produto armazenado no estoque na posição indicada.
			if (nome.equalsIgnoreCase(estoque[indice].getNome()))
				return indice;  
		return -1; 
	}
} // class Estoque
