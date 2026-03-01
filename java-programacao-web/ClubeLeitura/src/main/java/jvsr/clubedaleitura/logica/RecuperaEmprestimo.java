package jvsr.clubedaleitura.logica;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jvsr.clubedaleitura.dao.EmprestimoDAO;
import jvsr.clubedaleitura.modelo.Emprestimo;

public class RecuperaEmprestimo implements Logica {
	@Override
	public String service(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String id = request.getParameter("idemprestimo");
		Emprestimo emprestimo= new Emprestimo();
		try {
			emprestimo.setIdemprestimo(Integer.parseInt(id));
		}catch(NumberFormatException e){
		}
		
		EmprestimoDAO dao = new EmprestimoDAO();
		emprestimo = dao.recuperaEmprestimo(emprestimo);
		
		String url;
		if (emprestimo != null) {
			request.setAttribute("emprestimo", emprestimo);
			url = "editaDadosEmprestimo.jsp";
		}else url = "lista-emprestimos.jsp";
		
		return url;
	}
}
