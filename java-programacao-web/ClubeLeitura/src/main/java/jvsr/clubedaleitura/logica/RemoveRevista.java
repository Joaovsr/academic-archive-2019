package jvsr.clubedaleitura.logica;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jvsr.clubedaleitura.dao.RevistaDAO;
import jvsr.clubedaleitura.modelo.Revista;

public class RemoveRevista implements Logica{
	@Override
	public String service(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		String id = request.getParameter("idrevista");
		Revista revista = new Revista();
		revista.setIdrevista(Integer.parseInt(id));
		RevistaDAO dao = new RevistaDAO();
		dao.remove(revista);
		//Redireciona o cliente para uma p�gina
		String url = "lista-revistas.jsp";
		return url;
	}
}
