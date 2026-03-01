<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ include file="autenticacao.jsp" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Agenda-Web</title>
</head>
<body>
	<c:import url="cabecalho.jsp" />
	<br/>
	<a href="adicionacontato.jsp">Adicionar Contato</a>
	<br/>
	<a href="editacontato.jsp">Editar Contato</a>
	<br/>
	<a href="lista-contato-elegante.jsp">Listar Contatos</a>
	<br/>
	<a href="removecontato.jsp">Remover Contato</a>
	<br/>
	
	<c:import url="rodape.jsp" />
	
</body>
</html>