package jvsr.clubedaleitura.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jvsr.clubedaleitura.bd.FabricaConexao;
import jvsr.clubedaleitura.modelo.Revista;

public class RevistaDAO {
	private Connection connection;
	
	public RevistaDAO() {
		this.connection = FabricaConexao.getConnection();
	}
	
	public void adiciona(Revista revista) {
		String sql = "insert into revista "
				+ "(idcaixa, colecao, num_edicao, ano_revista, disponibilidade )" 
				+ "values (?,?,?,?,?)";
		try (PreparedStatement stmt = connection.prepareStatement(sql)){
			stmt.setInt(1, revista.getIdcaixa());
			stmt.setString(2, revista.getColecao());
			stmt.setString(3, revista.getNum_edicao());
			stmt.setString(4, revista.getAno_revista());
			stmt.setBoolean(5, revista.isDisponibilidade());
			stmt.execute();
		} catch (SQLException e) {
			e.printStackTrace();
		}		
	}
	
	public void altera(Revista revista) {
		String sql = "update revista set colecao=?, num_edicao=?, ano_revista=?, disponibilidade=?"
				+ "where idrevista=?";
		
		try (PreparedStatement stmt = connection.prepareStatement(sql)){
			stmt.setString(1, revista.getColecao());
			stmt.setString(2, revista.getNum_edicao());
			stmt.setString(3, revista.getAno_revista());
			stmt.setBoolean(4, revista.isDisponibilidade());
			stmt.setInt(5, revista.getIdrevista());
			stmt.execute();
		} catch (SQLException e) {
			e.printStackTrace();
		}		
	}
	
	
	public void remove (Revista revista) {
		String sql = "delete from revista where idrevista=?";
		
		try (PreparedStatement stmt = connection.prepareStatement(sql)){
			stmt.setInt(1, revista.getIdrevista());
			stmt.execute();
		} catch (SQLException e) {
		}		
	}
	
	public List<Revista> listaRevistas(){
		List<Revista> revistas = new ArrayList<>();
		String sql = "select * from revista";
		
		try (PreparedStatement stmt = connection.prepareStatement(sql)){
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				Revista revista = new Revista();
				revista.setIdrevista(rs.getInt("idrevista"));
				revista.setIdcaixa(rs.getInt("idcaixa"));
				revista.setColecao(rs.getString("colecao"));
				revista.setAno_revista(rs.getString("ano_revista"));
				revista.setNum_edicao(rs.getString("num_edicao"));
				revista.setDisponibilidade(rs.getBoolean("disponibilidade"));
				revistas.add(revista);
			}
		} catch (SQLException e) {
		
		}	
		
		return revistas;
	}
	
	public List<Revista> listaRevistasDisponiveis(){
		return listaRevistas(true);
	}
	public List<Revista> listaRevistasIndisponiveis(){
		return listaRevistas(false);
	}
	
	private List<Revista> listaRevistas(boolean disponibilidade){
		List<Revista> revistas = new ArrayList<>();
		String sql = "select * from revista";
		
		try (PreparedStatement stmt = connection.prepareStatement(sql)){
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				boolean d = rs.getBoolean("disponibilidade");
				if (d == disponibilidade){
					Revista revista = new Revista();
					revista.setIdrevista(rs.getInt("idrevista"));
					revista.setIdcaixa(rs.getInt("idcaixa"));
					revista.setColecao(rs.getString("colecao"));
					revista.setAno_revista(rs.getString("ano_revista"));
					revista.setNum_edicao(rs.getString("num_edicao"));
					revista.setDisponibilidade(d);
					revistas.add(revista);
				}
			}
		} catch (SQLException e) {
		
		}	
		return revistas;
	}
	
	public Revista recuperaRevista(Revista r) {
		String sql = "select * from revista where idrevista=?";
		Revista revista = null;
		try (PreparedStatement stmt = connection.prepareStatement(sql)){
			stmt.setLong(1,r.getIdrevista());
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				revista = new Revista();
				revista.setIdrevista(rs.getInt("idrevista"));
				revista.setIdcaixa(rs.getInt("idcaixa"));
				revista.setColecao(rs.getString("colecao"));
				revista.setAno_revista(rs.getString("ano_revista"));
				revista.setNum_edicao(rs.getString("num_edicao"));
				revista.setDisponibilidade(rs.getBoolean("disponibilidade"));
			}
		} catch (SQLException ex) {

		}	
		return revista;
	}
}
