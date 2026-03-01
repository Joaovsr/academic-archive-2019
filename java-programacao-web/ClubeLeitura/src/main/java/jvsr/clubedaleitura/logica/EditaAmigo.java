package jvsr.clubedaleitura.logica;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jvsr.clubedaleitura.dao.AmigoDAO;
import jvsr.clubedaleitura.modelo.Amigo;

public class EditaAmigo implements Logica{
	@Override
	public String service(HttpServletRequest req, HttpServletResponse resp)
			throws ServletException, IOException {
		//Recuperar os Par�metros
		String id = req.getParameter("idamigo");
		String nome = req.getParameter("nome");
		String telefone = req.getParameter("telefone");
		//Montar objeto amigo
		Amigo amigo = new Amigo();
		amigo.setIdamigo(Integer.parseInt(id));
		amigo.setNome(nome);
		amigo.setTelefone(telefone);
		
		AmigoDAO dao = new AmigoDAO();
		dao.altera(amigo);
		
		//Redireciona o cliente para uma p�gina
		String url = "lista-amigos.jsp";
		return url;
	}
}
