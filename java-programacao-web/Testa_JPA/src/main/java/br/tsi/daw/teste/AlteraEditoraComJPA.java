package br.tsi.daw.teste;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import br.tsi.daw.modelo.Editora;

public class AlteraEditoraComJPA {
	public static void main(String[] args) {
		//Cria instância da Unidade de Persistência "biblioteca"
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("biblioteca");
		//Cria as tabelas no banco de dados se não existir e criar gerenciador de entidades 
		EntityManager manager = factory.createEntityManager();
		
		Editora editora = manager.find(Editora.class, 2L);
		editora.setNome("Mudando o nome da editora");

		manager.getTransaction().begin();
		manager.merge(editora);
		manager.getTransaction().commit();

		factory.close();
	}
}