package lpv.jvsr.planejamentofinanceiro.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import lpv.jvsr.planejamentofinanceiro.modelo.Despesa;

public class DespesaDAO {
	private Connection connection;
	
	public DespesaDAO(Connection connection) {
		this.connection = connection;
	}
	
	public void adiciona(Despesa despesa) {
		String sql = "insert into despesa "
				+ "(id_despesa, id_orcamento, id_financamensal, data, index, descricao, valor, situacao)" 
				+ "values (?,?,?,?,?,?,?,?)";
		
		try (PreparedStatement stmt = connection.prepareStatement(sql)){
			despesa.setId_despesa(gerarIdDespesa());
			stmt.setInt(1, despesa.getId_despesa());
			stmt.setInt(2, despesa.getId_orcamento());
			stmt.setInt(3, despesa.getId_financaMensal());
			stmt.setString(4, despesa.getData());
			stmt.setInt(5, despesa.getIndex());
			stmt.setString(6, despesa.getDescricao());
			stmt.setDouble(7, despesa.getValor());
			stmt.setString(8, despesa.getSituacao());
			stmt.execute();
		} catch (SQLException e) {
			e.printStackTrace();
		}		
	}
	
	public void altera(Despesa despesa) {
		String sql = "update despesa set data=?, index=?, descricao=?, valor=?, situacao=? where id_despesa=?";
		
		try (PreparedStatement stmt = connection.prepareStatement(sql)){
			stmt.setString(1, despesa.getData());
			stmt.setInt(2, despesa.getIndex());
			stmt.setString(3, despesa.getDescricao());
			stmt.setDouble(4, despesa.getValor());
			stmt.setString(5, despesa.getSituacao());
			stmt.setInt(6, despesa.getId_despesa());
			stmt.execute();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public void remove (Despesa despesa) {
		String sql = "delete from despesa where id_despesa=?";
		
		try (PreparedStatement stmt = connection.prepareStatement(sql)){
			stmt.setInt(1, despesa.getId_despesa());
			stmt.execute();
		} catch (SQLException e) {
		}		
	}
	
	public List<Despesa> listaDespesas(int id_financaMensal){
		List<Despesa> despesas = new ArrayList<>();
		String sql = "select * from despesa where id_financaMensal=?";
		
		try (PreparedStatement stmt = connection.prepareStatement(sql)){
			stmt.setInt(1, id_financaMensal);
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				Despesa despesa = new Despesa(0);
				despesa.setId_despesa(rs.getInt("id_despesa"));
				despesa.setId_orcamento(rs.getInt("id_orcamento"));
				despesa.setId_financaMensal(rs.getInt("id_orcamento"));
				despesa.setIndex(rs.getInt("index"));
				despesa.setData(rs.getString("data"));
				despesa.setDescricao(rs.getString("descricao"));
				despesa.setValor(rs.getDouble("valor"));
				despesa.setSituacao(rs.getString("situacao"));
				despesas.add(despesa);
			}
		} catch (SQLException e) {
		
		}	
		return despesas;
	}

	public Despesa recupera(Despesa d) {
		String sql = "select * from orcamento where id_despesa=?";
		Despesa despesa = null;
		try (PreparedStatement stmt = connection.prepareStatement(sql)){
			stmt.setInt(1,d.getId_despesa());
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				despesa = new Despesa(0);
				despesa.setId_despesa(rs.getInt("id_despesa"));
				despesa.setId_orcamento(rs.getInt("id_orcamento"));
				despesa.setId_financaMensal(rs.getInt("id_orcamento"));
				despesa.setIndex(rs.getInt("index"));
				despesa.setData(rs.getString("data"));
				despesa.setDescricao(rs.getString("descricao"));
				despesa.setValor(rs.getDouble("valor"));
				despesa.setSituacao(rs.getString("situacao"));
			}
		} catch (SQLException e) {}	
		return despesa;
	}
	
	public Integer gerarIdDespesa() {
		String sql = "SELECT nextval('seq_despesa')";
		try (PreparedStatement stmt = connection.prepareStatement(sql)){
			ResultSet rs = stmt.executeQuery();
			rs.next();
			return  rs.getInt(1);
		} catch (SQLException e) {
			return null;
		}	
	}
}
