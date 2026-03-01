package br.tsi.daw.modelo;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;

@Entity
public class Pedido {
	
	@Id
	@SequenceGenerator(//necess�rio pois o postgresql trabalha com sequ�ncia
			name="pedido_id", sequenceName = "pedido_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "pedido_id")
	private Long id;
	/**
	 * cascade=CascadeType.PERSIST: Ao persistir  uma entidade, 
	 * tamb�m persista as entidades mantidas em seus campos. 
	 */
	@ManyToOne(cascade=CascadeType.PERSIST)
	private Cliente cliente;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}
	
	

}
