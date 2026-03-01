package br.tsi.daw.teste;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.Query;

import br.tsi.daw.modelo.Editora;

public class ListaEditorasComJPA {

	public static void main(String[] args) {
		//Cria instância da Unidade de Persistência "biblioteca"
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("biblioteca");
		//Cria as tabelas no banco de dados se não existir e criar gerenciador de entidades 
		EntityManager manager = factory.createEntityManager();
		
		Editora editora = new Editora();

		Query query = manager.createQuery(" SELECT e FROM Editora e ");
		List<Editora> editoras = query.getResultList();

		for (Editora e : editoras) {
			System.out.println("Editora: " + e.getNome() + " - "+ e.getEmail());
		}

	}
}

