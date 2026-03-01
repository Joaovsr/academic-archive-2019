package br.tsi.daw.teste;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import br.tsi.daw.modelo.Departamento;
import br.tsi.daw.modelo.Funcionario;

public class TesteOneToMany {
	public static void main(String[] args) {
		EntityManagerFactory factory = 
				Persistence.createEntityManagerFactory("biblioteca");
		EntityManager manager = factory.createEntityManager();
		
		Funcionario funcionario1 = new Funcionario();
		funcionario1.setNome("Paulo");
		
		Funcionario funcionario2 = new Funcionario();
		funcionario2.setNome("Maria");
		
		Departamento departamento = new Departamento();
		departamento.setNome("Financeiro");
		List<Funcionario> funcs = new ArrayList<Funcionario>();
		funcs.add(funcionario1);
		funcs.add(funcionario2);
		departamento.setFuncionarios(funcs);
		
		manager.getTransaction().begin();
		manager.persist(departamento);
		manager.getTransaction().commit();
		
		manager.close();
		factory.close();
		
		
	}
}
