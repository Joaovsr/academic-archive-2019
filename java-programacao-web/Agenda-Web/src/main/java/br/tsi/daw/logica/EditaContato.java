package br.tsi.daw.logica;

import java.io.IOException;
import java.io.PrintWriter;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import br.tsi.daw.dao.ContatoDAO;
import br.tsi.daw.modelo.Emprestimo;

public class EditaContato implements Logica{
	@Override
	public String service(HttpServletRequest req, HttpServletResponse resp)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		//Recuperar os Par�metros
		String id = req.getParameter("id");
		String nome = req.getParameter("nome");
		String email = req.getParameter("email");
		String endereco = req.getParameter("endereco");
		String data = req.getParameter("datanascimento");
		
		//Formatar a data
		PrintWriter out = resp.getWriter();
		Calendar dataFormatada = Calendar.getInstance();
		try {
			Date date = new SimpleDateFormat("dd/MM/yyyy").parse(data);
			dataFormatada.setTime(date);
		} catch (ParseException e) {
			out.println("Ocorreu um erro na convers�o da data");
			e.printStackTrace();
		}
		
		//Montar o objeto do tipo Contato
		Emprestimo contato = new Emprestimo();
		contato.setId(Long.parseLong(id));
		contato.setNome(nome);
		contato.setEmail(email);
		contato.setEndereco(endereco);
		contato.setDatanascimento(dataFormatada);
		
		//Atualizar o objeto Contato no Banco de Dados
		ContatoDAO dao = new ContatoDAO();
		dao.altera(contato);
		
		//Redireciona o cliente para uma p�gina
		String url = "lista-contato-elegante.jsp";
		return url;
	}
}
