package ti.poo.cap4.produto;

public class TestarProduto {

	public static void main(String[] args) {
		testarProduto();
	}

	public static void testarProduto() {
		// Cria referências para objetos da classe Produto.
		Produto arroz, feijao = null;
		
		// Cria (instancia) objetos da classe Produto usando o construtor
		 arroz = new Produto(); // default
		 feijao = new Produto("Feijão Carioca", 2, 12.89F); // e sobrecarregado.
	
		 // Exibe os dados do objeto Produto referenciado por arroz via chamada explícita ao método toString da classe Produto.
		System.out.printf("\n%s", arroz.toString());
		
		 /* Exibe os dados do feijao via chamada implícita ao método toString da classe Produto.
		  *  Sempre que a referência de um objeto é concatenada com uma string literal, o Java invoca o método toString desse objeto para obter sua representação string. 
		  */
		System.out.println("\n" + feijao);
		
		/* Define os dados do produto arroz.
		 * 
		 *	arroz.nome = "Arroz"; // ERRO: porque a variável de instância nome possui acesso privado, ela não pode ser acessada fora da classe Produto.
		 */
		arroz.setNome("Arroz");
		arroz.setQuantidade(1);
		arroz.setPreco(19.89f);
		
		// Exibe os dados do objeto Produto referenciado por arroz via os métodos de consulta get.
		System.out.printf("\nNome: %s\nQuantidade: %d\nPreço: R$ %1.2f\n", arroz.getNome(), arroz.getQuantidade(), arroz.getPreco());
	}
} // class TestarProduto