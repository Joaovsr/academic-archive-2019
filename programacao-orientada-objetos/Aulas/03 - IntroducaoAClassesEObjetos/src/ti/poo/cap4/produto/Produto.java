package ti.poo.cap4.produto;

/**
 * Representa as propriedades (atributos e métodos) de um produto.
 */
public class Produto {
		/* As variáveis de instância (objeto) representam os atributos (dados) que são comuns aos objetos de 
		 * uma classe.  Os atributos de acesso privado só podem ser acessados dentro da classe, ou seja, apenas
		 * pelos métodos (funções membro) da classe.
		 */
		private String nome;
		private int quantidade;
		private float preco;

		// Construtor default ou padrão. Esse tipo de construtor é gerado automaticamente pela linguagem Java.
		public Produto() { 
		  	System.out.println("Construtor da classe Produto executado automaticamente na criação do objeto.");
		  	nome = "Produto";
		}

		 /* Métodos com o mesmo nome e diferentes parâmetros determinado pelo número, tipos de dados ou ordem dos parâmetros são chamados de métodos
		  * sobrecargados. A assinatura de um método define o nome e sua lista de parâmetros, o tipo de retorno não faz parte da assinatura. Portanto, métodos 
		  * sobrecarregados devem ter assinaturas diferentes.  
		  */
		
		// Exemplos de sobrecarga (overload):  
	 	 int maximo(int x, int y, int z) { return 0; }
		 int maximo(int x, int y) { return 0; }  
		 float maximo(float x, float y, float z) { return 0; }
		 char maximo(char x, char y, char z) { return 0; }

		 boolean pesquisar(int[] vetor, int numero) { return true; } 
		 boolean pesquisar(int numero, int[] vetor) { return true; }
		 
		 /* Exemplos de definições de métodos que não representam uma sobrecarga.
		   * 
		   * 		int maximo(int x, int y) { return 0; }
		   * 		float maximo(int x, int y) { return 0; }
		   */

		// Construtor sobrecarregado para iniciar o objeto com valores especificados na criação (instanciação) do objeto. 
		public Produto(String nome, int quantidade, float preco) {
			setNome(nome);
			setQuantidade(quantidade);
			setPreco(preco);
		}

		public String getNome() {
			return nome;
		}

		/**
		 * Modifica o nome do produto. O nome deve possuir no máximo 40 caracteres. Se exceder será 
		 * armazenado somente os primeiros 40 caracteres.
		 */
		public void setNome(String nome) {
			this.nome = (nome.length() <= 40) ? nome : nome.substring(0, 40);
		}

		public int getQuantidade() {
			return quantidade;
		}

		/**
		 * Modifica a quantidade. Se a quantidade for negativa atribui zero. 
		 */
		public void setQuantidade(int quantidade) {
			this.quantidade = (quantidade > 0) ? quantidade : 0;
		}

		public float getPreco() {
			return preco;
		}

		/**
		 * Modifica o preço. Se o preço for negativo não altera o preço. 
		 */
		public void setPreco(float preco) {
			if (preco >= 0)
				this.preco = preco;
		}

		@Override
		public String toString() {
			return String.format("Produto: %s, Quantidade: %d, Preço: R$ %1.2f", nome, quantidade, preco);
		}
} // class Produto