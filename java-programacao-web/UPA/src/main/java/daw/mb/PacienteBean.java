package daw.mb;

import java.io.Serializable;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;

import daw.dao.DAO;
import daw.modelo.Atendimento;
import daw.modelo.Medico;
import daw.modelo.Paciente;

@ViewScoped
@ManagedBean
public class PacienteBean implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private Paciente paciente = new Paciente();
	private Long idMedico;
	private Atendimento atendimento= new Atendimento();
	
	public void gravar() {
		DAO<Paciente> dao = new DAO<Paciente>(Paciente.class);
		dao.adiciona(paciente);
		this.paciente = new Paciente();
	}	
	
	public void guardaAtendimento() {
		DAO<Medico> dao = new DAO<Medico>(Medico.class);
		Medico medico = dao.buscaPorld(idMedico);
		atendimento.setMedico(medico);
		paciente.getAtendimentos().add(atendimento);
		atendimento.setPaciente(paciente);
		//Lógica adicional para setar os atributos do atendimento
		atendimento = new Atendimento();
	}
	
	public Atendimento getAtendimento() {
		return atendimento;
	}

	public void setAtendimento(Atendimento atendimento) {
		this.atendimento = atendimento;
	}

	public Long getIdMedico() {
		return idMedico;
	}
	public void setIdMedico(Long idMedico) {
		this.idMedico = idMedico;
	}
	public void setPaciente(Paciente paciente) {
		this.paciente = paciente;
	}

	public Paciente getPaciente() {
		return paciente;
	}
}