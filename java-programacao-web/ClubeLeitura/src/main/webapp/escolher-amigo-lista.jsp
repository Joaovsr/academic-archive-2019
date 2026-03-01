<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ include file="autenticacao.jsp" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Agenda-Web</title>
</head>
<body>
	<c:import url="cabecalho.jsp" />
	<h4>Editar Amigo</h4>
	
	<form action="controle" method="post">

		Id do Amigo: <input type="text" name="idamigo"> <br /> 
		<input type="hidden" name="logica"
			value="RecuperaEmprestimoAmigo"> 
		<input
			type="submit" value="Escolher">
	</form>

	<c:import url="rodape.jsp" />
</body>
</html>