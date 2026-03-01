package jvsr.clubedaleitura.logica;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jvsr.clubedaleitura.dao.EmprestimoDAO;
import jvsr.clubedaleitura.modelo.Emprestimo;

public class RemoveEmprestimo implements Logica{
	@Override
	public String service(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String id = request.getParameter("idemprestimo");
		Emprestimo emprestimo = new Emprestimo();
		emprestimo.setIdemprestimo(Integer.parseInt(id));
		EmprestimoDAO dao = new EmprestimoDAO();
		dao.remove(emprestimo);
		//Redireciona o cliente para uma p�gina
		String url = "lista-emprestimos.jsp";
		return url;
	}
}
