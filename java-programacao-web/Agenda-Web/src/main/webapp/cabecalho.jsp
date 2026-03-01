<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Agenda-Web</title>
</head>
<body>
	<img src="imagens/logo.png">
	<h2>Agenda de Contatos</h2>
	<hr />
	
	<c:if test="${sessionScope.status == true }">
	Olá ${sessionScope.nome }, seja bem-vindo! <br />
	Clique <a href="controle?logica=EfetuaLogout">aqui</a> para sair!
	</c:if>
</body>
</html>