package jvsr.clubedaleitura.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jvsr.clubedaleitura.bd.FabricaConexao;
import jvsr.clubedaleitura.modelo.Amigo;
import jvsr.clubedaleitura.modelo.Emprestimo;
import jvsr.clubedaleitura.modelo.Revista;

public class AmigoDAO {
	private Connection connection;
	
	public AmigoDAO() {
		this.connection = FabricaConexao.getConnection();
	}
	
	public void adiciona(Amigo amigo) {
		String sql = "insert into amigo "
				+ "(nome, telefone)" 
				+ "values (?, ?)";
		
		try (PreparedStatement stmt = connection.prepareStatement(sql)){
			stmt.setString(1, amigo.getNome());
			stmt.setString(2, amigo.getTelefone());
			stmt.execute();
		} catch (SQLException e) {
			e.printStackTrace();
		}		
	}
	
	public void altera(Amigo amigo) {
		String sql = "update amigo set nome=?, telefone=?"
				+ "where idamigo=?";
		
		try (PreparedStatement stmt = connection.prepareStatement(sql)){
			stmt.setString(1, amigo.getNome());
			stmt.setString(2, amigo.getTelefone());
			stmt.setLong(3, amigo.getIdamigo());
			stmt.execute();
		} catch (SQLException e) {
			e.printStackTrace();
		}		
	}
	
	public void remove (Amigo amigo) {
		String sql = "delete from amigo where idamigo=?";
		
		try (PreparedStatement stmt = connection.prepareStatement(sql)){
			stmt.setLong(1, amigo.getIdamigo());
			stmt.execute();
		} catch (SQLException e) {
		}		
	}
	
	public List<Amigo> listaAmigos(){
		List<Amigo> amigos = new ArrayList<>();
		String sql = "select * from amigo";
		
		try (PreparedStatement stmt = connection.prepareStatement(sql)){
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				Amigo amigo = new Amigo();
				amigo.setIdamigo(rs.getInt("idamigo"));
				amigo.setNome(rs.getString("nome"));
				amigo.setTelefone(rs.getString("telefone"));
				amigos.add(amigo);
			}
		} catch (SQLException e) {
		
		}	
		
		return amigos;
	}
	public List<Amigo> listaAmigosComEmprestimos(){
		return listaAmigos(true);
	}
	public List<Amigo> listaAmigosSemEmprestimos(){
		return listaAmigos(true);
	}
	private List<Amigo> listaAmigos(boolean temEmprestimo){
		List<Amigo> amigos = new ArrayList<>();
		String sql = "select * from amigo";
		
		List<Revista> revistasEmprestadas = new RevistaDAO().listaRevistasIndisponiveis();
		List<Emprestimo> emprestimos = new EmprestimoDAO().listaEmprestimos();
		
		try (PreparedStatement stmt = connection.prepareStatement(sql)){
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				int idamigo = rs.getInt("idamigo");
				boolean temEmprestimoAux = false;
				
				for (Emprestimo e : emprestimos) {
					if (e.getIdamigo() == idamigo) 
						for (Revista revista : revistasEmprestadas) {
							temEmprestimoAux = (e.getIdrevista() == revista.getIdrevista());
							if (temEmprestimoAux == temEmprestimo) break;
						}
					
					if (temEmprestimoAux == temEmprestimo) break;
				}

				Amigo amigo = new Amigo();
				amigo.setIdamigo(idamigo);
				amigo.setNome(rs.getString("nome"));
				amigo.setTelefone(rs.getString("telefone"));
				amigos.add(amigo);
			}
		} catch (SQLException e) {
		
		}	
		
		return amigos;
	}
	public Amigo recuperaAmigo(Amigo a) {
		String sql = "select * from amigo where idamigo=?";
		Amigo amigo = null;
		try (PreparedStatement stmt = connection.prepareStatement(sql)){
			stmt.setInt(1,a.getIdamigo());
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				amigo = new Amigo();
				amigo.setIdamigo(rs.getInt("id"));
				amigo.setNome(rs.getString("nome"));
				amigo.setTelefone(rs.getString("telefone"));
			}
		} catch (SQLException e) {

		}	
		return amigo;
	}
}
