package jvsr.clubedaleitura.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jvsr.clubedaleitura.bd.FabricaConexao;
import jvsr.clubedaleitura.modelo.Caixa;

public class CaixaDAO {
	private Connection connection;
	
	public CaixaDAO() {
		this.connection = FabricaConexao.getConnection();
	}
	
	public void adiciona(Caixa caixa) {
		String sql = "insert into caixa "
				+ "(cor)" 
				+ "values (?)";
		try (PreparedStatement stmt = connection.prepareStatement(sql)){
			stmt.setString(1, caixa.getCor());
			stmt.execute();
		} catch (SQLException e) {
			e.printStackTrace();
		}		
	}
	
	public void altera(Caixa caixa) {
		String sql = "update caixa set cor=?"
				+ "where idcaixa=?";
		
		try (PreparedStatement stmt = connection.prepareStatement(sql)){
			stmt.setString(1, caixa.getCor());
			stmt.setInt(2, caixa.getIdcaixa());
			stmt.execute();
		} catch (SQLException e) {
			e.printStackTrace();
		}		
	}
	
	public void remove (Caixa caixa) {
		String sql = "delete from caixa where idcaixa=?";
		
		try (PreparedStatement stmt = connection.prepareStatement(sql)){
			stmt.setLong(1, caixa.getIdcaixa());
			stmt.execute();
		} catch (SQLException e) {
		}		
	}
	
	public List<Caixa> listaCaixas(){
		List<Caixa> caixas = new ArrayList<>();
		String sql = "select * from caixa";
		
		try (PreparedStatement stmt = connection.prepareStatement(sql)){
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				Caixa caixa = new Caixa();
				caixa.setIdcaixa(rs.getInt("idcaixa"));
				caixa.setCor(rs.getString("cor"));
				caixas.add(caixa);
			}
		} catch (SQLException e) {
		
		}	
		
		return caixas;
	}
	public Caixa recuperaCaixa(Caixa c) {
		String sql = "select * from caixa where idcaixa=?";
		Caixa caixa = null;
		try (PreparedStatement stmt = connection.prepareStatement(sql)){
			stmt.setInt(1,c.getIdcaixa());
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				caixa = new Caixa();
				caixa.setIdcaixa(rs.getInt("id"));
				caixa.setCor(rs.getString("cor"));
			}
		} catch (SQLException e) {

		}	
		return caixa;
	}
}
