<%@page import="java.text.SimpleDateFormat"%>
<%@page import="java.text.DateFormat"%>
<%@page import="jvsr.daw.modelo.Contato"%>
<%@page import="java.util.List"%>
<%@page import="jvsr.clubedaleitura.dao.ContatoDAO"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"  %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Agenda-Web</title>
</head>
<body>

<h1>Lista Contatos</h1>
<hr>
	<table border="1">
		<tr>
			<th>Nome</th>
			<th>Endereço</th>
			<th>E-mail</th>
			<th>Data de Nascimento</th>
		</tr>
<%
ContatoDAO dao = new ContatoDAO();
	List<Emprestimo> contatos = dao.listaContatos();
	DateFormat df = new SimpleDateFormat("dd/MM/yyyy");
	for (Emprestimo contato : contatos){
		String data = df.format(contato.getDatanascimento().getTime());
%>
<tr>
		<td><%=contato.getNome() %></td>
		<td><%=contato.getEndereco() %></td>
		<td><%=contato.getEmail() %></td>
		<td><%=data %></td>
</tr>

	<%}//for%>

</table>
</body>
</html>