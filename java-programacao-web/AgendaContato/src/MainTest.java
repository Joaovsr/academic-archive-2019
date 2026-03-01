import java.util.Calendar;

import br.tsi.daw.dao.ContatoDAO;
import br.tsi.daw.modelo.Contato;

public class MainTest {
	public static void main(String[] args) {
		Contato contato = new Contato();
		contato.setNome("Priscila");
		contato.setEmail("pri@email.com");
		contato.setEndereco("Rua A, 390");
		contato.setDatanascimento(Calendar.getInstance());
		
		ContatoDAO dao = new ContatoDAO();
		dao.adiciona(contato);
		
	}

}
