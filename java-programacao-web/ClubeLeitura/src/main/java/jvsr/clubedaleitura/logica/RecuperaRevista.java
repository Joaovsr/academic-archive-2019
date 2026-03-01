package jvsr.clubedaleitura.logica;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jvsr.clubedaleitura.dao.RevistaDAO;
import jvsr.clubedaleitura.modelo.Revista;

public class RecuperaRevista implements Logica {
	@Override
	public String service(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String id = request.getParameter("idcaixa");
		Revista revista= new Revista();
		try {
			revista.setIdrevista(Integer.parseInt(id));
		}catch(NumberFormatException e){
		}
		RevistaDAO dao = new RevistaDAO();
		revista = dao.recuperaRevista(revista);
		
		String url;
		if (revista != null) {
			request.setAttribute("revista", revista);
			url = "editaDadosRevista.jsp";
		}else url = "lista-revistas.jsp";
		
		return url;
	}
}
