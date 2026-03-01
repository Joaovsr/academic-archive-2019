package jvsr.clubedaleitura.logica;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jvsr.clubedaleitura.dao.AmigoDAO;
import jvsr.clubedaleitura.modelo.Amigo;

public class RecuperaEmprestimoAmigo implements Logica {
	@Override
	public String service(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String id = request.getParameter("idamigo");
		Amigo amigo = new Amigo();
		amigo.setIdamigo(Integer.parseInt(id));
		
		AmigoDAO dao = new AmigoDAO();
		amigo = dao.recuperaAmigo(amigo);
		
		String url;
		if (amigo != null) {
			request.setAttribute("amigo", amigo);
			url = "lista-emprestimos-amigo.jsp";
		}else url = "lista-emprestimos-amigo.jsp";
		
		return url;
	}
}
