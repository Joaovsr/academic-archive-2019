package jvsr.clubedaleitura.logica;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import jvsr.clubedaleitura.dao.UsuarioDAO;
import jvsr.clubedaleitura.modelo.Usuario;

public class EfetuaLogin implements Logica {
	
	@Override
	public String service(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String login = request.getParameter("login");
		String senha = request.getParameter("senha");
		String url =  "login.jsp";
		UsuarioDAO userDAO = new UsuarioDAO();
		Usuario user = userDAO.validaCredencial(login, senha);
		
		if (user != null) {
			HttpSession sessao = request.getSession();
			sessao.setMaxInactiveInterval(120);
			sessao.setAttribute("status", true);
			sessao.setAttribute("nome", login);
			url = "menu-principal.jsp";	
		}
		return url;
	}
}
