package br.tsi.daw.teste;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import br.tsi.daw.modelo.Editora;

public class InsereEditoraJPA {

	public static void main(String[] args) {
		//Cria instância da Unidade de Persistência "biblioteca"
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("biblioteca");
		//Cria as tabelas no banco de dados se não existir e criar gerenciador de entidades 
		EntityManager manager = factory.createEntityManager();

		Editora editora = new Editora();
		editora.setNome("Abril");
		editora.setEmail("contato@editoraabril.com");

		//abre a transação
		manager.getTransaction().begin();
		//persiste o objeto
		manager.persist(editora);
		//commita a transação
		manager.getTransaction().commit();
		
		manager.close();
		factory.close();
	}

}
