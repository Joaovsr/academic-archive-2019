package jvsr.clubedaleitura.logica;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jvsr.clubedaleitura.dao.CaixaDAO;
import jvsr.clubedaleitura.modelo.Caixa;

public class EditaCaixa implements Logica {

	@Override
	public String service(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		//Recuperar os Par�metros
		String id = request.getParameter("idcaixa");
		String cor = request.getParameter("cor");

		//Montar objeto amigo
		Caixa caixa = new Caixa();
		caixa.setIdcaixa(Integer.parseInt(id));
		caixa.setCor(cor);
		
		CaixaDAO dao = new CaixaDAO();
		dao.altera(caixa);
		
		//Redireciona o cliente para uma p�gina
		String url = "lista-caixas.jsp";
		return url;
	}
	
}
