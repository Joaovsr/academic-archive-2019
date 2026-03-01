package daw.modelo;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.validation.constraints.Pattern;

import org.hibernate.validator.constraints.NotBlank;

@Entity
public class Medico {
	public Medico() {}
	@Id
	@SequenceGenerator(
			name="medico_id", 
			sequenceName="medico_seq",
			allocationSize=1)
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="medico_id")
	
	@NotBlank(message = "Médico deve ter um nome válido")
	private String nome;
	private String crm;
	@Pattern(regexp = "\\d{2}\\-\\d{9}", message ="Celular Inválido")	
	private String telefone;
	private String area;
	private double salario;
	
	public Medico(String nome) {
		this.nome = nome;
	}
	
	private Long id;

	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	
	public String getCrm() {
		return crm;
	}
	public void setCrm(String crm) {
		this.crm = crm;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getTelefone() {
		return telefone;
	}
	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}
	public String getArea() {
		return area;
	}
	public void setArea(String area) {
		this.area = area;
	}
	public double getSalario() {
		return salario;
	}
	public void setSalario(double salario) {
		this.salario = salario;
	}
	@Override
	public String toString() {
		return String.format("Medico [crm=%s, nome=%s, telefone=%s, area=%s, salario=%s]", crm, nome, telefone, area,
				salario);
	}
	
}
