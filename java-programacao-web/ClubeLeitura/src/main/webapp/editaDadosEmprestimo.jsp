<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ include file="autenticacao.jsp" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title></title>
</head>
<body>
	<c:import url="cabecalho.jsp" />
	<h4>Editar Emprestimo</h4>

	<form action="controle" method="post">
		Amigo:
		<jsp:useBean id="daoAmigosComEmprestimos" class="jvsr.clubedaleitura.dao.AmigoDAO"/>
		<select name="idamigo">
    		<c:forEach var="amigo" items="${daoAmigosComEmprestimos.listaAmigosSemEmprestimos()}">
        		<option value="${amigo.idamigo}">${amigo.nome}</option>
    		</c:forEach>
		</select>
		<br>
		
		
		Revista:
		<jsp:useBean id="dao" class="jvsr.clubedaleitura.dao.RevistaDAO"/>
		<select name="idrevista">
    		<c:forEach var="revista" items="${dao.listaRevistasDisponiveis()}">
        		<option value="${revista.idrevista}">${revista.colecao}</option>
    		</c:forEach>
		</select>
		<br> 
		
		Data Emprestimo: <input required pattern="[0-9]{4}/[0-9]{2}/[0-9]{2}" type="date" name="dataemprestimo" /> <br /> 
		Data Devolução: <input required pattern="[0-9]{4}/[0-9]{2}/[0-9]{2}" type="date" name="datadevolucao" /> <br /> 
		
		<input type="hidden" name="logica"
			value="EditaEmprestimo"> 
			
		<input type="submit" value="Edita Emprestimo">
	</form>

	<c:import url="rodape.jsp" />
</body>
</html>