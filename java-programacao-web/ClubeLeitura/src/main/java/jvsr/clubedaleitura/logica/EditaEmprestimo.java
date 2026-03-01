package jvsr.clubedaleitura.logica;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jvsr.clubedaleitura.dao.EmprestimoDAO;
import jvsr.clubedaleitura.modelo.Emprestimo;

public class EditaEmprestimo implements Logica {

	@Override
	public String service(HttpServletRequest req, HttpServletResponse response)
			throws ServletException, IOException {
		int idamigo, idrevista;
		// Recuperar Parâmetros
		String dataemprestimo = req.getParameter("dataemprestimo");
		String datadevolucao = req.getParameter("datadevolucao");
		
		try {
			idamigo = Integer.parseInt( req.getParameter("idamigo") );
			idrevista = Integer.parseInt( req.getParameter("idrevista") );
		}catch(NumberFormatException e) {
			return "erro.html";
		}
		
		//Montar o objeto 
		Emprestimo emprestimo = new Emprestimo();
		emprestimo.setIdamigo(idamigo);
		emprestimo.setIdrevista(idrevista);
		emprestimo.setDataDevolucao(datadevolucao);
		emprestimo.setDataEmprestimo(dataemprestimo);
		
		EmprestimoDAO dao = new EmprestimoDAO();
		dao.altera(emprestimo);
		
		String url = "lista-emprestimos.jsp";

		return url;
		
	}
	
}
