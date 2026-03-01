<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ include file="autenticacao.jsp" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<link rel="stylesheet" type="text/css" href="styles.css">

<title>Agenda-Web</title>
</head>
<body>
	<c:import url="cabecalho.jsp" />
	<br>
	<br/>
	<a href="adicionaEmprestimo.jsp">Adicionar Emprestimo</a>
	<br/>
	<a href="adicionaCaixa.jsp">Adicionar Caixa</a>
	<br/>
	<a href="adicionaRevista.jsp">Adicionar Revista</a>
	<br/>
	<a href="adicionaAmigo.jsp">Adicionar Amigo</a>
	<br>
	
	<br/>
	<a href="removeEmprestimo.jsp">Remover Emprestimo</a>
	<br/>
	<a href="removeCaixa.jsp">Remover Caixa</a>
	<br/>
	<a href="removeRevista.jsp">Remover Revista</a>
	<br/>
	<a href="removeAmigo.jsp">Remover Amigo</a>
	<br/>
	
	<br>
	<a href="editaEmprestimo.jsp">Alterar Emprestimo</a>
	<br/>
	<a href="editaCaixa.jsp">Alterar Caixa</a>
	<br/>
	<a href="editaRevista.jsp">Alterar Revista</a>
	<br/>
	<a href="editaAmigo.jsp">Alterar Amigo</a>
	<br/>
	
	<br>
	<a href="lista-revistas-emprestadas.jsp">Listar Revistas Emprestadas</a>
	<br/>
	<a href="lista-emprestimos.jsp">Listar Emprestimos Atrasados</a>
	<br/>
	<a href="escolher-amigo-lista.jsp">Listar Todos os Emprestimo de determinado amigo</a>
	<br/>
	
	<c:import url="rodape.jsp" />
	
</body>
</html>