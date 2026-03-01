<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ include file="autenticacao.jsp" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Edita Dados Caixa</title>
</head>
<body>
	<c:import url="cabecalho.jsp" />
	<h4>Editar Caixa</h4>

	<form action="controle" method="post">
	
		Id: <input name="idcaixa" value="${requestScope.caixa.idcaixa}"> <br />		
		Cor: <input type="text" name="nome" value="${requestScope.caixa.cor}"> <br /> 
		<input type="hidden" name="logica"
			value="EditaCaixa"> 
			
		<input type="submit" value="Edita Caixa">
	</form>

	<c:import url="rodape.jsp" />
</body>
</html>