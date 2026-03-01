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
	
	<form action="controle" method="post">
		Nome: <input type="text" name="nome" /> <br /> 
		E-mail: <input type="text" name="email" /> <br /> 
		Endereço: <input type="text" name="endereco" /> <br /> 
		Data de Nascimento: <input type="text" name="dataNascimento" /> <br /> 
			
		<input type="hidden" name="logica" value="AdicionaContato"> 
			
		<input type="submit" value="Gravar" />
	
	</form>
	<c:import url="rodape.jsp" />
</body>
</html>