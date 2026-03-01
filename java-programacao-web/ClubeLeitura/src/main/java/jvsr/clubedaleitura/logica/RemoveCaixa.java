package jvsr.clubedaleitura.logica;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jvsr.clubedaleitura.dao.CaixaDAO;
import jvsr.clubedaleitura.modelo.Caixa;

public class RemoveCaixa implements Logica{
	@Override
	public String service(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		String id = request.getParameter("idcaixa");
		Caixa caixa = new Caixa();
		caixa.setIdcaixa(Integer.parseInt(id));
		CaixaDAO dao = new CaixaDAO();
		dao.remove(caixa);
		//Redireciona o cliente para uma p�gina
		String url = "lista-caixas.jsp";
		return url;
	}
}
