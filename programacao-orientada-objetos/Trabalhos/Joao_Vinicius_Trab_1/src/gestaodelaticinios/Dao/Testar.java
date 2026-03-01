package gestaodelaticinios.Dao;

public class Testar {
	public static void main (String[] args) {
		ProdutoDAO produtoDAO = new ProdutoDAO();
		produtoDAO.criarArquivo("teste.dat");
		produtoDAO.iniciarConexao("teste.dat");
		produtoDAO.inserir("Esfdds");
		produtoDAO.fecharConexao();
	}
}
