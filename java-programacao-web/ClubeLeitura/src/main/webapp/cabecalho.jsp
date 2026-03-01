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
	<h2>Clube de Leitura</h2>
	<c:if test="${sessionScope.status == true }">
	Olá ${sessionScope.nome }, seja bem-vindo! <br />
	Clique <a href="controle?logica=EfetuaLogout">aqui</a> para sair!
	</c:if>
	<hr />
</body>
</html>