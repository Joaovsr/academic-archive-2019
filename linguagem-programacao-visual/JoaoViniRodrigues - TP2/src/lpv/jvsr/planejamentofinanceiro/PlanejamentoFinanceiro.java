package lpv.jvsr.planejamentofinanceiro;

import java.sql.SQLException;

import lpv.jvsr.planejamentofinanceiro.bd.Database;
import lpv.jvsr.planejamentofinanceiro.gui.IgPlanejamentoFinanceiro;

public class PlanejamentoFinanceiro {
	
	final String BD_NOME = "jdbc:postgresql:orcamentos", USUARIO_BD = "admin", SENHA_BD = "pf@orcamento";
	
	private Database planejamentoFinanceiroBD;
	
	public static void main(String[] args) {
		new PlanejamentoFinanceiro();
	}
	
	public PlanejamentoFinanceiro() {
		conectarBD();
		new IgPlanejamentoFinanceiro(planejamentoFinanceiroBD);
	}

	private void conectarBD() {
		try {
			planejamentoFinanceiroBD = new Database(BD_NOME, USUARIO_BD, SENHA_BD);
		}catch (SQLException err) {
			System.exit(1);
		}
	}
}
