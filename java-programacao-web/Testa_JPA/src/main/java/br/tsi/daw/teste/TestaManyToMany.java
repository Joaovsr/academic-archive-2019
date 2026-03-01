package br.tsi.daw.teste;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import br.tsi.daw.modelo.Autor;
import br.tsi.daw.modelo.Livro;

public class TestaManyToMany {

	public static void main(String[] args) {
		EntityManagerFactory factory = 
				Persistence.createEntityManagerFactory("biblioteca");
		EntityManager manager = factory.createEntityManager();

		Autor autor1 = new Autor();
		autor1.setNome("João");
		
		Autor autor2 = new Autor();
		autor2.setNome("Maria");
		
		Autor autor3 = new Autor();
		autor3.setNome("Lia");
		
		Livro livro1 = new Livro();
		livro1.setTitulo("Java Web 3");
		livro1.setPreco(new BigDecimal(9.99));
		livro1.setNaoPersiste("não vai para o Banco de Dados");
		List<Autor> autores1 = new ArrayList<Autor>();
		autores1.add(autor1);
		autores1.add(autor2);
		livro1.setAutores(autores1);
		
		Livro livro2 = new Livro();
		livro2.setTitulo("Java para Web II");
		livro2.setPreco(new BigDecimal(16.99));
		livro2.setNaoPersiste("não vai para o Banco de Dados");
		List<Autor> autores2 = new ArrayList<Autor>();
		autores2.add(autor3);
		livro2.setAutores(autores2);
		
		manager.getTransaction().begin();
		manager.persist(livro1);
		manager.persist(livro2);
		manager.getTransaction().commit();

		manager.close();
		factory.close();
	}
}
