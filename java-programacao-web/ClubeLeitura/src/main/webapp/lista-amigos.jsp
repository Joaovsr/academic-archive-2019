<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ include file="autenticacao.jsp" %>


<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Listar Amigos</title>
</head>
<body>
	<c:import url="cabecalho.jsp" />
	<jsp:useBean id="dao" class="jvsr.clubedaleitura.dao.AmigoDAO" />
	<h4>Lista Amigos</h4>
	<table border="1">
		<thead>
			<tr>
				<th>ID</th>
				<th>Nome</th>
				<th>Telefone</th>
			</tr>
		</thead>
		<c:forEach var="amigo" items="${dao.listaAmigos()}" varStatus="idamigo">
			<tr bgcolor="#${idamigo.count % 2 != 0 ? 'aaee88' : 'ffffff' }">
				<td>${amigo.idamigo}</td>
				<td>${amigo.nome}</td>
				<td>${amigo.telefone}</td>
			</tr>
		</c:forEach>
	</table>

	<c:import url="rodape.jsp" />
</body>
</html>