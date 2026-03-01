package daw.mb;

import java.io.Serializable;
import java.util.List;

import javax.faces.bean.ManagedBean;

import daw.dao.DAO;
import daw.modelo.Paciente;

@ManagedBean
public class ListaPacientesBean implements Serializable {
	private Paciente paciente = new Paciente();
	private List<Paciente> pacientes;
	
	public List<Paciente> getPacientes(){
		System.out.println("entrei aqui");
		if(pacientes==null) {
			pacientes = new DAO<Paciente>(Paciente.class).listaTodos();
		}
		System.out.println(pacientes.toString());
		return pacientes;
	}

}
