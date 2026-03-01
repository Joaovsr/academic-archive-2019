package lpv.jvsr.planejamentofinanceiro.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import lpv.jvsr.planejamentofinanceiro.modelo.Receita;

public class ReceitaDAO {
	private Connection connection;
	
	public ReceitaDAO(Connection connection) {
		this.connection = connection;
	}
	
	public void adiciona(Receita receita) {
		String sql = "insert into receita"
				+ "(id_receita, id_orcamento, id_financamensal, tipo, valor)" 
				+ "values (?,?,?,?,?)";
		
		try (PreparedStatement stmt = connection.prepareStatement(sql)){
			receita.setId_receita(gerarIdReceita());
			
			stmt.setInt(1, receita.getId_receita());
			stmt.setInt(2, receita.getId_orcamento());
			stmt.setInt(3, receita.getId_financaMensal());
			stmt.setString(4, receita.getTipo());
			stmt.setDouble(5, receita.getValor());
			stmt.execute();
		} catch (SQLException e) {
			e.printStackTrace();
		}		
	}
	
	public void altera(Receita receita) {
		
		String sql = "update receita set tipo=?, valor=? where id_receita=?";
		
		try (PreparedStatement stmt = connection.prepareStatement(sql)){
			stmt.setString(1, receita.getTipo());
			stmt.setDouble(2, receita.getValor());
			stmt.setDouble(3, receita.getId_receita());
			stmt.execute();
		} catch (SQLException e) {
			e.printStackTrace();
		}	
	}
	
	public void remove (Receita receita) {
		String sql = "delete from receita where id_receita=?";
		
		try (PreparedStatement stmt = connection.prepareStatement(sql)){
			stmt.setInt(1, receita.getId_receita());
			stmt.execute();
		} catch (SQLException e) {
		}		
	}
	
	public List<Receita> listaReceita(int id_financaMensal){
		List<Receita> receitas = new ArrayList<>();
		String sql = "select * from receita where id_financaMensal=?";
		
		try (PreparedStatement stmt = connection.prepareStatement(sql)){
			stmt.setInt(1, id_financaMensal);
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				Receita receita = new Receita();
				receita.setId_receita(rs.getInt("id_despesa"));
				receita.setId_orcamento(rs.getInt("id_orcamento"));
				receita.setId_financaMensal(rs.getInt("id_orcamento"));
				receita.setTipo(rs.getString("tipo"));
				receita.setValor(rs.getDouble("valor"));
				receitas.add(receita);
			}
		} catch (SQLException e) {
		
		}	
		
		return receitas;
	}

	public Receita recupera(Receita d) {
		String sql = "select * from orcamento where id_receita=?";
		Receita receita = null;
		try (PreparedStatement stmt = connection.prepareStatement(sql)){
			stmt.setInt(1,d.getId_receita());
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				receita = new Receita();
				receita.setId_receita(rs.getInt("id_despesa"));
				receita.setId_orcamento(rs.getInt("id_orcamento"));
				receita.setId_financaMensal(rs.getInt("id_orcamento"));
				receita.setTipo(rs.getString("tipo"));
				receita.setValor(rs.getDouble("valor"));
			}
		} catch (SQLException e) {}	
		return receita;
	}
	
	public Integer gerarIdReceita() {
		String sql = "SELECT nextval('seq_receita')";
		try (PreparedStatement stmt = connection.prepareStatement(sql)){
			ResultSet rs = stmt.executeQuery();
			rs.next();
			return  rs.getInt(1);
		} catch (SQLException e) {
			return null;
		}	
	}
}
