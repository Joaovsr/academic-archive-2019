package jvsr.clubedaleitura.logica;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jvsr.clubedaleitura.dao.CaixaDAO;
import jvsr.clubedaleitura.modelo.Caixa;

public class RecuperaCaixa implements Logica {
	@Override
	public String service(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String id = request.getParameter("idamigo");
		Caixa caixa = new Caixa();
		caixa.setIdcaixa(Integer.parseInt(id));
		
		CaixaDAO dao = new CaixaDAO();
		caixa = dao.recuperaCaixa(caixa);
		
		String url;
		if (caixa != null) {
			request.setAttribute("caixa", caixa);
			url = "editaDadosCaixa.jsp";
		}else url = "lista-amigos.jsp";
		
		return url;
	}
}
