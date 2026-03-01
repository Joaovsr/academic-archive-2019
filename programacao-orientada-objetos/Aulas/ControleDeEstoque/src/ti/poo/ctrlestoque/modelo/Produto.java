package ti.poo.ctrlestoque.modelo;

/**
 * Esta classe representa as propriedades (atributos e métodos) de um produto. 
 */
public class Produto {
	private String nome;
	private int quantidade; // Quantidade em estoque do produto.		
	private int codigo; 
	private float preco; // Preço unitário do produto.
	
	// Variável de classe usada para gerar um código para cada produto.
	private static int geraCodigo;   
	
	/**
	 * Inicia os dados do produto com valores default e gera o código do produto.
	 */
	public Produto() {
		codigo = ++geraCodigo;
	}

	/**
	 * Inicia os dados do produto com valores especificados e gera o código do produto.
	 */
	public Produto(String nome, int quantidade, float preco) {
		this(); // Chama o construtor default da classe Produto.
		
		this.nome = nome;
		this.quantidade = quantidade;
		this.preco = preco;
	}

	/**
	 * Inicia os dados do produto com valores especificados.
	 */
	public Produto(int codigo, String nome, int quantidade, float preco) {
		this.codigo = codigo;
		this.nome = nome;
		this.quantidade = quantidade;
		this.preco = preco;
	}
	
	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public int getQuantidade() {
		return quantidade;
	}

	public void setQuantidade(int quantidade) {
		this.quantidade = quantidade;
	}

	public float getPreco() {
		return preco;
	}

	public void setPreco(float preco) {
		this.preco = preco;
	}

	public int getCodigo() {
		return codigo;
	}

	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}

	@Override
	public String toString() {
		return String.format("Código: %d\nNome: %s\nQuantidade: %d\nPreço: R$ %1.2f", codigo, nome, quantidade, preco);
	}
} // class Produto
