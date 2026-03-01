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
	<h4>Editar Contato</h4>

	<form action="controle" method="post">
	
		Id: <input name="id" value="${requestScope.contato.id}"> <br />		
		Nome: <input type="text" name="nome" value="${requestScope.contato.nome}"> <br /> 
		E-mail: <input type="text" name="email" value="${requestScope.contato.email}"> <br />
		Endereço: <input type="text" name="endereco" value="${requestScope.contato.endereco}"> <br />
		Data de Nascimento: <input type="text"
			name="datanascimento" value="${requestScope.contato.datanascimento.time}"> <br />
		
		<input type="hidden" name="logica"
			value="EditaContato"> 
			
		<input type="submit" value="Edita Contato">
	</form>

	<c:import url="rodape.jsp" />
</body>
</body>
</html>