package jvsr.clubedaleitura.logica;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jvsr.clubedaleitura.dao.RevistaDAO;
import jvsr.clubedaleitura.modelo.Revista;

public class AdicionaRevista implements Logica {

	@Override
	public String service(HttpServletRequest req, HttpServletResponse response) throws ServletException, IOException {

		// Recuperar Parâmetros
		String colecao = req.getParameter("colecao");
		String num_edicao = req.getParameter("num_edicao");
		String ano_revista = req.getParameter("ano_revista");
		String d = req.getParameter("disponibilidade");
		String idcaixa = req.getParameter("idcaixa");
		boolean disponibilidade = d.equals("disponivel");
		
		//Montar o objeto 
		Revista revista = new Revista();
		revista.setColecao(colecao);
		revista.setNum_edicao(num_edicao);
		revista.setDisponibilidade(disponibilidade);
		revista.setAno_revista(ano_revista);
		revista.setIdcaixa(Integer.parseInt(idcaixa));
		
		RevistaDAO dao = new RevistaDAO();
		dao.adiciona(revista);
		
		String url = "lista-revistas.jsp";

		return url;

	}

}
