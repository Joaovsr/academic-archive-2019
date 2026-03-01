package daw.mb;


import java.util.List;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;

import daw.dao.DAO;
import daw.modelo.Medico;

@ViewScoped
@ManagedBean
public class MedicoBean {
	private Medico medico = new Medico();

	private List<Medico> medicos;

	public Medico getMedico() {
		return this.medico;
	}
	
	public void setMedico(Medico medico) {
		this.medico = medico;
	}
	
	public void cancela() {
		this.medico =  new Medico();
	}

	public void grava() {
		DAO<Medico> dao = new DAO<Medico>(Medico.class);
		
		if (medico.getId() == null) 
			dao.adiciona(medico);
		 else 
			dao.atualiza(medico);

		this.medico = new Medico();
		this.medicos = dao.listaTodos();
	}

	public List<Medico> getMedicos() {
		if (medicos == null) {
			System.out.println("Carregando médicos...");
			medicos = new DAO<Medico>(Medico.class).listaTodos();
		}
		return medicos;
	}
	public Double somaSalarios() {
		Double somaSalarios = (double) 0;
		for (Medico medico : medicos)
			somaSalarios += medico.getSalario();
		return somaSalarios;
	}
	
	public void remove(Medico medico) {
		DAO<Medico> dao = new DAO<Medico>(Medico.class);
		dao.remove(medico);
		this.medicos = dao.listaTodos();
	}
}