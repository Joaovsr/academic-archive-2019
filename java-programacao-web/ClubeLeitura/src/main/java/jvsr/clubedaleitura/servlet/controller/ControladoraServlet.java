package jvsr.clubedaleitura.servlet.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jvsr.clubedaleitura.logica.Logica;

@WebServlet("/controle")
public class ControladoraServlet extends HttpServlet{

	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String nomeClasse = "jvsr.clubedaleitura.logica." +
				req.getParameter("logica");

		Class classe;
		String url = "menu-principal.jsp";
		
		try {

			classe = Class.forName(nomeClasse);
			Logica logica = (Logica) classe.newInstance();
			url = logica.service(req, resp);

		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (InstantiationException e) {
			e.printStackTrace();
		} catch (IllegalAccessException e) {
			e.printStackTrace();
		}

		req.getRequestDispatcher(url).forward(req, resp);
	}

}
