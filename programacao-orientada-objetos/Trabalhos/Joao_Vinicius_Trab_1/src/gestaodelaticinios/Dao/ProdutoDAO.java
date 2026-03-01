package gestaodelaticinios.Dao;

import java.io.FileNotFoundException;
import java.io.IOException;

public class ProdutoDAO {
	Arquivo arquivo =  new Arquivo();
	
	public boolean criarArquivo (String nome) {
		try {
			arquivo.criar(nome);
			return true;
		}catch(FileNotFoundException exception) {
			System.out.println("Não criado");
		}
		return false;
	}
	
	public boolean iniciarConexao(String nome) {
		try {
			arquivo.abrir(nome);
			return true;
		}catch (FileNotFoundException expetion){
			System.out.println("arquivo não aberto");
		}
		return false;
	}

	public boolean fecharConexao() {
		try {
			arquivo.fechar();
		}catch (IOException exception) {
			System.out.println("Não foi fechado a conexão");
		}
		return false;
	}

	public boolean inserir(String conteudo) {
		try {
			arquivo.escrever(conteudo);
		} catch (IOException e) {
			System.out.println("Não escrito");
		}
		return false;
	}

	public boolean listar(Object objeto) {
		// TODO Auto-generated method stub
		return false;
	}

	public boolean atualizar() {
		// TODO Auto-generated method stub
		return false;
	}

	public boolean excluir() {
		// TODO Auto-generated method stub
		return false;
	}

	public boolean recuperar() {
		// TODO Auto-generated method stub
		return false;
	}

	public int obterNumeroDeObjetos() {
		// TODO Auto-generated method stub
		return 0;
	}

	public String[] obterTodosObjetos() {
		// TODO Auto-generated method stub
		return null;
	}
}
