<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ include file="autenticacao.jsp" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Edita Revista</title>
</head>
<body>
	<c:import url="cabecalho.jsp" />
	<h4>Editar Revista</h4>
	
	<form action="controle" method="post">

		Id da Revista: <input type="text" name="idrevista"> <br /> 
		<input type="hidden" name="logica"
			value="RecuperaRevista"> 
		<input
			type="submit" value="Recuperar">
	</form>

	<c:import url="rodape.jsp" />
</body>
</html>