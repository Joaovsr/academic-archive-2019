package br.tsi.daw.teste;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import br.tsi.daw.modelo.Estado;
import br.tsi.daw.modelo.Governador;

public class TesteOneToOne {
	public static void main(String[] args) {
		EntityManagerFactory factory = 
				Persistence.createEntityManagerFactory("biblioteca");
		EntityManager manager = factory.createEntityManager();
		
		Governador governador = new Governador();
		governador.setNome("Zema");
		
		Estado estado = new Estado();
		estado.setNome("Minas Gerais");
		estado.setGovernador(governador);
		
		manager.getTransaction().begin();
		manager.persist(estado);
		manager.getTransaction().commit();
		
		manager.close();
		factory.close();
	}
}
