package br.tsi.daw.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import br.tsi.daw.bd.FabricaConexao;
import br.tsi.daw.modelo.Contato;

public class ContatoDAO {
	private Connection connection;
	
	public ContatoDAO() {
		this.connection = FabricaConexao.getConnection();
	}
	
	public void adiciona(Contato contato) {
		String sql = "insert into contato "
				+ "(nome, email, endereco, datanascimento)" 
				+ "values (?, ?, ?, ?)";
		
		try (PreparedStatement stmt = connection.prepareStatement(sql)){
			stmt.setString(1, contato.getNome());
			stmt.setString(2, contato.getEmail());
			stmt.setString(3, contato.getEndereco());
			Date data = new Date(contato.getDatanascimento().getTimeInMillis());
			stmt.setDate(4, data);
			stmt.execute();
		} catch (SQLException e) {
			
			e.printStackTrace();
		}		
	}
	
	public void altera(Contato contato) {
		String sql = "update contato set nome=?, email=?, endereco=?, datanascimento=?"
				+ "where id=?";
		
		try (PreparedStatement stmt = connection.prepareStatement(sql)){
			stmt.setString(1, contato.getNome());
			stmt.setString(2, contato.getEmail());
			stmt.setString(3, contato.getEndereco());
			stmt.setDate(4, new Date(contato.getDatanascimento().
					getTimeInMillis()));
			stmt.setLong(5, contato.getId());
			stmt.execute();

		} catch (SQLException e) {
			
			e.printStackTrace();
		}		
	}
	
	public void remove (Contato  contato) {
		String sql = "delete from contato where id=?";
		
		try (PreparedStatement stmt = connection.prepareStatement(sql)){
			stmt.setLong(1, contato.getId());
			stmt.execute();
		} catch (SQLException e) {
		}		
	}
	
	public List<Contato> listaContatos(){
		List<Contato> contatos = new ArrayList<>();
		String sql = "select * from contato";
		
		try (PreparedStatement stmt = connection.prepareStatement(sql)){
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				Contato contato = new Contato();
				contato.setId(rs.getLong("id"));
				contato.setNome(rs.getString("nome"));
				contato.setEmail(rs.getString("email"));
				contato.setEndereco(rs.getString("endereco"));
				Calendar data = Calendar.getInstance();
				data.setTime(rs.getDate("datanascimento"));
				contato.setDatanascimento(data);
				contatos.add(contato);
			}
		} catch (SQLException e) {
		
		}	
		
		return contatos;
	}
}
