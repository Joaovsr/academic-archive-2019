<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"  prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Clube De Leitura</title>
</head>
<body>
	<c:import url="cabecalho.jsp"></c:import>
	
	<c:if test="${sessionScope.status == true }">
		<jsp:forward page="menu-principal.jsp" />
	</c:if>
	
	<form action="controle" method="post">
		Login: <input type="text" name="login" autofocus/> <br/>
		Senha: <input type="password" name="senha" /> <br/><br>
		<input type="hidden" name="logica" value="EfetuaLogin">
		<input type="submit" value="Entrar">
	</form> 
	<c:import url="rodape.jsp"></c:import>
</body>
</html>