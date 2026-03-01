<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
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
	
		Id: <input name="idamigo" value="${requestScope.amigo.idamigo}"> <br />		
		Nome: <input type="text" name="nome" value="${requestScope.amigo.nome}"> <br /> 
		Telefone: <input type="text" name="telefone" value="${requestScope.amigo.telefone}"> <br />
		<input type="hidden" name="logica"
			value="EditaAmigo"> 
			
		<input type="submit" value="Edita Amigo">
	</form>

	<c:import url="rodape.jsp" />
</body>
</body>
</html>