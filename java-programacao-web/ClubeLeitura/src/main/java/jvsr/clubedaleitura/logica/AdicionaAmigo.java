package jvsr.clubedaleitura.logica;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jvsr.clubedaleitura.dao.AmigoDAO;
import jvsr.clubedaleitura.modelo.Amigo;

public class AdicionaAmigo implements Logica{

	@Override
	public String service(HttpServletRequest req, HttpServletResponse resp)
			throws ServletException, IOException {

		//Recuperar os Par�metros
		String nome = req.getParameter("nome");
		String telefone = req.getParameter("telefone");
		
		//Montar o objeto do tipo Amigo
		Amigo amigo = new Amigo();
		amigo.setNome(nome);
		amigo.setTelefone(telefone);

		//Armazenando o objeto Amigo no Banco de Dados
		AmigoDAO dao = new AmigoDAO();
		dao.adiciona(amigo);

		String url = "lista-amigos.jsp";
		
		return url;

	}

}
