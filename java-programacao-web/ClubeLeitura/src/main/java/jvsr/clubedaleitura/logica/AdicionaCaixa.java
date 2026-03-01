package jvsr.clubedaleitura.logica;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jvsr.clubedaleitura.dao.CaixaDAO;
import jvsr.clubedaleitura.modelo.Caixa;

public class AdicionaCaixa implements Logica {

	@Override
	public String service(HttpServletRequest req, HttpServletResponse response)
			throws ServletException, IOException {
		
		//Recuperar Parâmetros
		String cor = req.getParameter("cor");

		//Montar o objeto Caixa
		Caixa caixa = new Caixa();
		caixa.setCor(cor);
		
		//Armazenando o objeto Caixa no banco de dados
		CaixaDAO dao = new CaixaDAO();
		dao.adiciona(caixa);
		
		String url = "lista-caixas.jsp";
		
		return url;
		
	}

}
