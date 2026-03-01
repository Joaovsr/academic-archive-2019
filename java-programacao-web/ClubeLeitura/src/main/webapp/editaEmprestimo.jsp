<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ include file="autenticacao.jsp" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Edita Caixa</title>
</head>
<body>
	<c:import url="cabecalho.jsp" />
	<h4>Editar Emprestimo</h4>
	
	<form action="controle" method="post">

		Id do Emprestimo: <input type="text" name="idemprestimo"> <br /> 
		<input type="hidden" name="logica"
			value="RecuperaEmprestimo"> 
		<input
			type="submit" value="Recuperar">
	</form>

	<c:import url="rodape.jsp" />
</body>
</html>