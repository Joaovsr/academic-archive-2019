package jvsr.clubedaleitura.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jvsr.clubedaleitura.bd.FabricaConexao;
import jvsr.clubedaleitura.modelo.Emprestimo;

public class EmprestimoDAO {
	private Connection connection;
	
	public EmprestimoDAO() {
		this.connection = FabricaConexao.getConnection();
	}
	
	public void adiciona(Emprestimo emprestimo) {
		String sql = "insert into emprestimo "
				+ "(idamigo, idrevista, dataemprestimo, datadevolucao)" 
				+ "values (?, ?, ?, ?)";
		
		try (PreparedStatement stmt = connection.prepareStatement(sql)){
			stmt.setInt(1, emprestimo.getIdamigo());
			stmt.setInt(2, emprestimo.getIdrevista());
			stmt.setString(3, emprestimo.getDataEmprestimo());
			stmt.setString(4, emprestimo.getDataDevolucao());
			stmt.execute();
		} catch (SQLException e) {
			e.printStackTrace();
		}		
	}
	
	public void altera(Emprestimo emprestimo) {
		String sql = "update emprestimo set idamigo=?, idrevista=?, dataemprestimo=?, datadevolucao=?"
				+ "where id=?";
		
		try (PreparedStatement stmt = connection.prepareStatement(sql)){
			stmt.setInt(1, emprestimo.getIdamigo());
			stmt.setInt(2, emprestimo.getIdrevista());
			stmt.setString(3, emprestimo.getDataEmprestimo());
			stmt.setString(4, emprestimo.getDataDevolucao());
			stmt.execute();

		} catch (SQLException e) {
			
			e.printStackTrace();
		}		
	}
	
	public void remove (Emprestimo  emprestimo) {
		String sql = "delete from emprestimo where idemprestimo=?";
		
		try (PreparedStatement stmt = connection.prepareStatement(sql)){
			stmt.setLong(1, emprestimo.getIdemprestimo());
			stmt.execute();
		} catch (SQLException e) {
		}		
	}
	
	public List<Emprestimo> listaEmprestimos(){
		List<Emprestimo> emprestimos = new ArrayList<>();
		String sql = "select * from emprestimo";
		
		try (PreparedStatement stmt = connection.prepareStatement(sql)){
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				Emprestimo emprestimo = new Emprestimo();
				emprestimo.setIdemprestimo(rs.getInt("idemprestimo"));
				emprestimo.setIdamigo(rs.getInt("idamigo"));
				emprestimo.setIdrevista(rs.getInt("idrevista"));
				emprestimo.setDataDevolucao(rs.getString("datadevolucao"));
				emprestimo.setDataEmprestimo(rs.getString("dataemprestimo"));
				emprestimos.add(emprestimo);
			}
		} catch (SQLException e) {
		
		}	
		
		return emprestimos;
	}
	
	public List<Emprestimo> listaEmprestimos(Integer idamigo){
		List<Emprestimo> emprestimos = new ArrayList<>();
		String sql = "select * from emprestimo";
		
		try (PreparedStatement stmt = connection.prepareStatement(sql)){
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				int i = rs.getInt("idamigo");
				if (i == idamigo) {
					Emprestimo emprestimo = new Emprestimo();
					emprestimo.setIdemprestimo(rs.getInt("idemprestimo"));
					emprestimo.setIdamigo(i);
					emprestimo.setIdrevista(rs.getInt("idrevista"));
					emprestimo.setDataDevolucao(rs.getString("datadevolucao"));
					emprestimo.setDataEmprestimo(rs.getString("dataemprestimo"));
					emprestimos.add(emprestimo);
				}
			}
		} catch (SQLException e) {
		
		}	
		
		return emprestimos;
	}
	
	public Emprestimo recuperaEmprestimo(Emprestimo e) {
		String sql = "select * from emprestimo where idemprestimo=?";
		Emprestimo emprestimo = null;
		try (PreparedStatement stmt = connection.prepareStatement(sql)){
			stmt.setLong(1,e.getIdemprestimo());
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				emprestimo = new Emprestimo();
				emprestimo.setIdemprestimo(rs.getInt("idemprestimo"));
				emprestimo.setIdamigo(rs.getInt("idamigo"));
				emprestimo.setIdrevista(rs.getInt("idrevista"));
				emprestimo.setDataDevolucao(rs.getString("datadevolucao"));
				emprestimo.setDataEmprestimo(rs.getString("dataemprestimo"));
			}
		} catch (SQLException ex) {

		}	
		return emprestimo;
	}
}
