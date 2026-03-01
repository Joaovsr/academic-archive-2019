package jvsr.clubedaleitura.logica;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jvsr.clubedaleitura.dao.AmigoDAO;
import jvsr.clubedaleitura.modelo.Amigo;

public class RemoveAmigo implements Logica{
	@Override
	public String service(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		String id = request.getParameter("idamigo");
		Amigo amigo = new Amigo();
		amigo.setIdamigo(Integer.parseInt(id));
		AmigoDAO dao = new AmigoDAO();
		dao.remove(amigo);
		//Redireciona o cliente para uma p�gina
		String url = "lista-amigos.jsp";
		return url;
	}
}
