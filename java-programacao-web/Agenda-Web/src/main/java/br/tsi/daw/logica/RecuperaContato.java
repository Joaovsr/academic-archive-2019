package br.tsi.daw.logica;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import br.tsi.daw.dao.ContatoDAO;
import br.tsi.daw.modelo.Emprestimo;

public class RecuperaContato implements Logica{
	
	@Override
	public String service(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		String id = request.getParameter("id");
		Emprestimo contato = new Emprestimo();
		contato.setId(Long.parseLong(id));
		
		ContatoDAO dao = new ContatoDAO();
		contato = dao.recuperaContato(contato);
		
		
		String url;
		if (contato != null) {
			request.setAttribute("contato", contato);
			url = "editadadoscontato.jsp";
		}else url = "lista-contato-elegante.jsp";
		
		return url;
	}

}
