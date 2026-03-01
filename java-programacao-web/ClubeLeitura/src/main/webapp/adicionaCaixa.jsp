<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ include file="autenticacao.jsp" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Adiciona Caixa</title>
</head>
<body>
	<c:import url="cabecalho.jsp" />
	<h3>Adicionar Caixa</h3>
	<form action="controle" method="post">
		Cor: <input type="text" name="cor" /> <br /> 
			
		<input type="hidden" name="logica" value="AdicionaCaixa"> 
			
		<input type="submit" value="Gravar" />
	
	</form>
	<c:import url="rodape.jsp" />
</body>
</html>