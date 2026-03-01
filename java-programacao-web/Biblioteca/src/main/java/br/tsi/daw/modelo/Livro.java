package br.tsi.daw.modelo;

import java.math.BigDecimal;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Transient;

@Entity
public class Livro {
	@Id
	@SequenceGenerator(
			name="livro_id", 
			sequenceName="livro_seq",
			allocationSize=1)
	@GeneratedValue(
			strategy=GenerationType.SEQUENCE, 
			generator="livro_id")
	private Long id;
	
	@Column(length=30, nullable=false, unique=true)
	private String titulo;
	
	@Column(precision=3, scale =2)
	private BigDecimal preco;
	
	@Transient
	private String naoPersiste;
	
	@ManyToMany(cascade = CascadeType.ALL)
	private List<Autor> autores;
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getTitulo() {
		return titulo;
	}
	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}
	public BigDecimal getPreco() {
		return preco;
	}
	public void setPreco(BigDecimal preco) {
		this.preco = preco;
	}
	public String getNaoPersiste() {
		return naoPersiste;
	}
	public void setNaoPersiste(String naoPersiste) {
		this.naoPersiste = naoPersiste;
	}
	public List<Autor> getAutores() {
		return autores;
	}
	public void setAutores(List<Autor> autores) {
		this.autores = autores;
	}
	
	
}
