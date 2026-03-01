<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ include file="autenticacao.jsp" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Lista Caixas</title>
</head>
<body>
	<c:import url="cabecalho.jsp" />
	<jsp:useBean id="dao" class="jvsr.clubedaleitura.dao.CaixaDAO"/>
	<h4>Lista Caixas</h4>

	<table border ="1">
		<thead>
			<tr>
				<th>Id(número)</th>
				<th>Cor</th>
			</tr>
		</thead>
		<c:forEach var="caixa" items="${dao.listaCaixas()}" varStatus="idcaixa">
			<tr bgcolor="#${idamigo.count % 2 != 0 ? 'aaee88' : 'ffffff' }">
				<td>${caixa.idcaixa}</td>
				<td>${caixa.cor}</td>
			</tr>
		</c:forEach>
	</table>
</body>
</html>