package br.tsi.daw.teste;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import br.tsi.daw.modelo.Cliente;
import br.tsi.daw.modelo.Departamento;
import br.tsi.daw.modelo.Funcionario;
import br.tsi.daw.modelo.Pedido;

public class TesteManyToOne {
	public static void main(String[] args) {
		EntityManagerFactory factory = 
				Persistence.createEntityManagerFactory("biblioteca");
		EntityManager manager = factory.createEntityManager();

		Cliente cliente = new Cliente();
		cliente.setNome("Maria");
		
		Cliente cliente1 = new Cliente();
		cliente1.setNome("Ana");
		
		Pedido pedido1 = new Pedido();
		pedido1.setCliente(cliente);
		
		Pedido pedido2 = new Pedido();
		pedido2.setCliente(cliente);
		
		Pedido pedido3 = new Pedido();
		pedido3.setCliente(cliente1);

		manager.getTransaction().begin();
		manager.persist(pedido1);
		manager.persist(pedido2);
		manager.persist(pedido3);
		manager.getTransaction().commit();

		manager.close();
		factory.close();


	}
}
