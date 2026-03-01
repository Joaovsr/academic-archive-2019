<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ include file="autenticacao.jsp" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Remover Caixa</title>
</head>
<body>
	<c:import url="cabecalho.jsp" />
	<h4>Remover Emprestimo</h4>
	
	<form action="controle" method="post">

		Id Emprestimo: <input type="text" name="idemprestimo"> <br /> 
		<input type="hidden" name="logica"
			value="RemoveEmprestimo"> 
		<input
			type="submit" value="Remover">
	</form>

	<c:import url="rodape.jsp" />
</body>
</html>