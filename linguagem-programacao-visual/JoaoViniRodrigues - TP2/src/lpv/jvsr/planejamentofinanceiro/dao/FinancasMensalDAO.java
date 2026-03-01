package lpv.jvsr.planejamentofinanceiro.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import lpv.jvsr.planejamentofinanceiro.modelo.Despesa;
import lpv.jvsr.planejamentofinanceiro.modelo.FinancasMensal;
import lpv.jvsr.planejamentofinanceiro.modelo.Receita;

public class FinancasMensalDAO {
	private Connection connection;
	
	public FinancasMensalDAO(Connection connection) {
		this.connection = connection;
	}
	
	public void adiciona(FinancasMensal financaMensal) {
		String sql = "insert into financamensal "
				+ "(mes, saldo, totalapagar, totaldespesas, totalpago, totalreceita, id_orcamento, id_financamensal)" 
				+ "values (?,?,?,?,?,?,?,?)";

		
		try (PreparedStatement stmt = connection.prepareStatement(sql)){
			financaMensal.setId_financaMensal(gerarIdFinancasMensal());
			stmt.setString(1, financaMensal.getNomeMes());
			stmt.setDouble(2, financaMensal.getSaldo());
			stmt.setDouble(3, financaMensal.getTotalAPagar());
			stmt.setDouble(4, financaMensal.getTotalDespesas());
			stmt.setDouble(5, financaMensal.getTotalPago());
			stmt.setDouble(6, financaMensal.getTotalReceita());
			stmt.setInt(7, financaMensal.getId_orcamento());
			stmt.setInt(8, financaMensal.getId_financaMensal());
			stmt.execute();
			
			//Adicionar Despesas
			DespesaDAO despesaDAO = new DespesaDAO(connection);
			List<Despesa> despesaList = financaMensal.getDespesaList();
			for(Despesa despesa : despesaList) {
				despesa.setId_orcamento(financaMensal.getId_orcamento());
				despesa.setId_financaMensal(financaMensal.getId_financaMensal());
				despesaDAO.adiciona(despesa);
			}
			
			//Adicionar Despesas
			ReceitaDAO receitaDAO = new ReceitaDAO(connection);
			List<Receita> receitaList = financaMensal.getReceitaList();
			for(Receita receita : receitaList) {
				receita.setId_orcamento(financaMensal.getId_orcamento());
				receita.setId_financaMensal(financaMensal.getId_financaMensal());
				receitaDAO.adiciona(receita);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}		
	}
	
	public void altera(FinancasMensal financaMensal) {
		String sql = "update financamensal "
				+ "set mes=?, saldo=?, totalapagar=?, totaldespesas=?, totalpago=?, totalreceita=? " 
				+ "where id_financamensal=?";
		
		try (PreparedStatement stmt = connection.prepareStatement(sql)){
			stmt.setString(1, financaMensal.getNomeMes());
			stmt.setDouble(2, financaMensal.getSaldo());
			stmt.setDouble(3, financaMensal.getTotalAPagar());
			stmt.setDouble(4, financaMensal.getTotalDespesas());
			stmt.setDouble(5, financaMensal.getTotalPago());
			stmt.setDouble(6, financaMensal.getTotalReceita());
			stmt.setInt(7, financaMensal.getId_financaMensal());
			stmt.execute();
			
			//Adicionar Despesas
			DespesaDAO despesaDAO = new DespesaDAO(connection);
			for(Despesa despesa : financaMensal.getDespesaList()) {
				if(despesaDAO.recupera(despesa) == null) {
					despesa.setId_orcamento(financaMensal.getId_orcamento());
					despesa.setId_financaMensal(financaMensal.getId_financaMensal());
					despesaDAO.adiciona(despesa);
				}else 
					despesaDAO.altera(despesa);
			}
			
			//Adicionar Despesas
			ReceitaDAO receitaDAO = new ReceitaDAO(connection);
			for(Receita receita : financaMensal.getReceitaList()) {
				if(receitaDAO.recupera(receita) == null) {
					receita.setId_orcamento(financaMensal.getId_orcamento());
					receita.setId_financaMensal(financaMensal.getId_financaMensal());
					receitaDAO.adiciona(receita);
				}else 
					receitaDAO.altera(receita);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}		
	}
	
	public void remove (FinancasMensal financaMensal) {
		String sql = "delete from financamensal where id_financamensal=?";
		
		try (PreparedStatement stmt = connection.prepareStatement(sql)){
			stmt.setLong(1, financaMensal.getId_financaMensal());
			stmt.execute();
		} catch (SQLException e) {
		}		
	}
	
	public List<FinancasMensal> listaFinancasMensais(int id_orcamento){
		List<FinancasMensal> financasMensais = new ArrayList<>();
		String sql = "select * from financamensal where id_orcamento=?";
		
		try (PreparedStatement stmt = connection.prepareStatement(sql)){
			stmt.setInt(1, id_orcamento);
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				FinancasMensal financaMensal = new FinancasMensal("");
				financaMensal = new FinancasMensal("");
				financaMensal.setId_orcamento(rs.getInt("id_orcamento"));
				financaMensal.setId_financaMensal(rs.getInt("id_financamensal"));
				financaMensal.setNomeMes(rs.getString("mes"));
				financaMensal.setSaldo(rs.getDouble("saldo"));
				financaMensal.setTotalAPagar(rs.getDouble("totalapagar"));
				financaMensal.setTotalDespesas(rs.getDouble("totaldespesas"));
				financaMensal.setTotalPago(rs.getDouble("totalpago"));
				financaMensal.setTotalReceita(rs.getDouble("totalreceita"));
				financasMensais.add(financaMensal);
			}
			
			for(FinancasMensal financaMensal : financasMensais) {
				DespesaDAO despesaDAO = new DespesaDAO(connection);
				
				List<Despesa> despesasList = despesaDAO.listaDespesas(financaMensal.getId_financaMensal());
				
				for(Despesa despesa: despesasList)
					financaMensal.adicionarDespesa(despesa);
				
				ReceitaDAO receitaDAO = new ReceitaDAO(connection);
				List<Receita> receitaList = receitaDAO.listaReceita(financaMensal.getId_financaMensal());
				for(Receita receita : receitaList)
					financaMensal.adicionarReceita(receita);
			}
				
		} catch (SQLException e) {
		}	
		
		return financasMensais;
	}

	public FinancasMensal recupera(FinancasMensal fm) {
		String sql = "select * from financamensal where id_financaMensal=?";
		FinancasMensal financaMensal = null;
		try (PreparedStatement stmt = connection.prepareStatement(sql)){
			stmt.setLong(1,fm.getId_financaMensal());
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				financaMensal = new FinancasMensal("");
				financaMensal.setId_orcamento(rs.getInt("id_orcamento"));
				financaMensal.setId_financaMensal(rs.getInt("id_financamensal"));
				financaMensal.setNomeMes(rs.getString("mes"));
				financaMensal.setSaldo(rs.getDouble("saldo"));
				financaMensal.setTotalAPagar(rs.getDouble("totalapagar"));
				financaMensal.setTotalDespesas(rs.getDouble("totaldespesas"));
				financaMensal.setTotalPago(rs.getDouble("totalpago"));
				financaMensal.setTotalReceita(rs.getDouble("totalreceita"));
				
				DespesaDAO despesaDAO = new DespesaDAO(connection);
				List<Despesa> despesasList = despesaDAO.listaDespesas(financaMensal.getId_financaMensal());
				for(Despesa despesa: despesasList)
					financaMensal.adicionarDespesa(despesa);
				
				ReceitaDAO receitaDAO = new ReceitaDAO(connection);
				List<Receita> receitaList = receitaDAO.listaReceita(financaMensal.getId_financaMensal());
				for(Receita receita : receitaList)
					financaMensal.adicionarReceita(receita);
					
			}
		} catch (SQLException e) {}	
		return financaMensal;
	}
	
	public Integer gerarIdFinancasMensal() {
		String sql = "SELECT nextval('seq_financamensal')";
		try (PreparedStatement stmt = connection.prepareStatement(sql)){
			ResultSet rs = stmt.executeQuery();
			rs.next();
			return  rs.getInt(1);
		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		}
	}
}
