<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ include file="autenticacao.jsp" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Adiciona Amigo</title>
</head>
<body>
	<c:import url="cabecalho.jsp" />
	<h3>Adicionar Amigo</h3>
	<form action="controle" method="post">
		Nome: <input type="text" name="nome" required/> <br /> 
		Telefone: <input type="tel" name="telefone" required /> <br /> 
			
		<input type="hidden" name="logica" value="AdicionaAmigo"> 
			
		<input type="submit" value="Gravar" />
	
	</form>
	<c:import url="rodape.jsp" />
</body>
</html>