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
	<jsp:useBean id="dao" class="jvsr.clubedaleitura.dao.RevistaDAO"/>
	<h4>Lista Revistas Emprestadas</h4>
	<table border ="1">
		<thead>
			<tr>
				<th>Id</th>
				<th>Coleção</th>
				<th>Num Edição</th>
				<th>Ano Revista</th>
				<th>Disponibilidade</th>
				<th>Id Caixa</th>
			</tr>
		</thead>
		<c:forEach var="revista" items="${dao.listaRevistasIndisponiveis()}" varStatus="idrevista">
			<tr bgcolor="#${idrevista.count % 2 != 0 ? 'aaee88' : 'ffffff' }">
				<td>${revista.idrevista}</td>
				<td>${revista.colecao}</td>
				<td>${revista.num_edicao}</td>
				<td>${revista.ano_revista}</td>
				<td>${revista.disponibilidade}</td>
				<td>${revista.idcaixa}</td>
			</tr>
		</c:forEach>
	</table>
</body>
</html>