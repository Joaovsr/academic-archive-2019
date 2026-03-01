package lpv.jvsr.planejamentofinanceiro.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import lpv.jvsr.planejamentofinanceiro.modelo.FinancasMensal;
import lpv.jvsr.planejamentofinanceiro.modelo.Orcamento;


public class OrcamentoDAO {
	private Connection connection;
	
	public OrcamentoDAO(Connection connetion) {
		this.connection = connetion;
	}
	
	public void adiciona(Orcamento orcamento) {
		String sql = "insert into orcamento "
				+ "(titulo, id_orcamento)" 
				+ "values (?,?)";
		
		
		orcamento.setId_orcamento(gerarIdOrcamento());
		
		try (PreparedStatement stmt = connection.prepareStatement(sql)){
			stmt.setString(1, orcamento.getTitulo());
			stmt.setInt(2, orcamento.getId_orcamento());
			stmt.execute();

			FinancasMensalDAO financasMensalDAO = new FinancasMensalDAO(connection);
			
			for(FinancasMensal financasMensal :  orcamento.getFinancasMesList()) {
				financasMensal.setId_orcamento(orcamento.getId_orcamento());
				financasMensalDAO.adiciona(financasMensal);
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public void altera(Orcamento orcamento) {
		String sql = "update orcamento set titulo=? where id_orcamento=?";
		
		try (PreparedStatement stmt = connection.prepareStatement(sql)){
			stmt.setString(1, orcamento.getTitulo());
			stmt.setLong(2, orcamento.getId_orcamento());
			stmt.execute();
			
			FinancasMensalDAO financasMensalDAO = new FinancasMensalDAO(connection);
			
			for(FinancasMensal financasMensal : orcamento.getFinancasMesList()) {
				if(financasMensalDAO.recupera(financasMensal) == null) {
					financasMensal.setId_orcamento(orcamento.getId_orcamento());
					financasMensalDAO.adiciona(financasMensal);
				}else 
					financasMensalDAO.altera(financasMensal);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}		
	}
	
	public void remove (Orcamento orcamento) {
		String sql = "delete from orcamento where id_orcamento=?";
		
		try (PreparedStatement stmt = connection.prepareStatement(sql)){
			stmt.setLong(1, orcamento.getId_orcamento());
			stmt.execute();
		} catch (SQLException e) {
		}		
	}
	
	public List<Orcamento> listaOrcamentos(){
		List<Orcamento> orcamentos = new ArrayList<>();
		String sql = "select * from orcamento";
		
		try (PreparedStatement stmt = connection.prepareStatement(sql)){
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				Orcamento orcamento = new Orcamento("");
				orcamento.setId_orcamento(rs.getInt("id_orcamento"));
				orcamento.setTitulo(rs.getString("titulo"));
				
				orcamentos.add(orcamento);
			}
			for(Orcamento o : orcamentos) {
				FinancasMensalDAO finanMensalDAO = new FinancasMensalDAO(connection);
				List<FinancasMensal> financasMensais = finanMensalDAO.listaFinancasMensais(o.getId_orcamento());
				for(FinancasMensal financaMensal : financasMensais)
					o.adicionarFinanca(financaMensal);
			}
				
		} catch (SQLException e) {}	
		
		return orcamentos;
	}

	public Orcamento recuperaOrcamento(Orcamento o) {
		String sql = "select * from orcamento where id_orcamento=?";
		Orcamento orcamento = null;
		try (PreparedStatement stmt = connection.prepareStatement(sql)){
			stmt.setInt(1,o.getId_orcamento());
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				orcamento = new Orcamento("");
				orcamento.setId_orcamento(rs.getInt("id_orcamento"));
				orcamento.setTitulo(rs.getString("titulo"));
				
				FinancasMensalDAO finanMensalDAO = new FinancasMensalDAO(connection);
				List<FinancasMensal> financasMensais = finanMensalDAO.listaFinancasMensais(orcamento.getId_orcamento());
				for(FinancasMensal financaMensal : financasMensais)
					orcamento.adicionarFinanca(financaMensal);
			}
		} catch (SQLException e) {}	
		return orcamento;
	}
	
	public Integer gerarIdOrcamento() {
		String sql = "SELECT nextval('seq_orcamento')";
		int id;
		try (PreparedStatement stmt = connection.prepareStatement(sql)){
			ResultSet rs = stmt.executeQuery();
			rs.next();
			id = rs.getInt(1);
		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		}
		return id;
	}
}
