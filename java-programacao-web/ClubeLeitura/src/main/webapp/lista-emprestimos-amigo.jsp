<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ include file="autenticacao.jsp" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Lista Revistas</title>
</head>
<body>
	<c:import url="cabecalho.jsp" />
	<jsp:useBean id="dao" class="jvsr.clubedaleitura.dao.EmprestimoDAO"/>
	<h4>Lista Revistas</h4>
	<table border ="1">
		<thead>
			<tr>
				<th>Id Emprestimo</th>
				<th>Id Revista</th>
				<th>Id Amigo</th>
				<th>Data Devolução</th>
				<th>Data Emprestimo</th>
				<th>Devolver</th>
			</tr>
		</thead>
		<c:forEach var="emprestimo" items="${dao.listaEmprestimos(requestScope.amigo.idamigo)}" >
			<input type="hidden" name="logica" value="DevolverEmprestimo">
			<tr>
				<td>${emprestimo.idemprestimo}</td>
				<td>${emprestimo.idrevista}</td>
				<td>${emprestimo.idamigo}</td>
				<td>${emprestimo.dataDevolucao}</td>
				<td>${emprestimo.dataEmprestimo}</td>
				<td><input type="submit" value="devolver" /></td>
			</tr>
		</c:forEach>
	</table>
</body>
</html>