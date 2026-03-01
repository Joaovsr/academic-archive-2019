<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ include file="autenticacao.jsp" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Edita Dados Revista</title>
</head>
<body>
	<c:import url="cabecalho.jsp" />
	<h4>Editar Revista</h4>

	<form action="controle" method="post">
		Id: <input name="idrevista" value="${requestScope.revista.idrevista}"> <br />		
		Coleção: <input type="text" name="colecao" value="${requestScope.revista.colecao}" /> <br /> 
		Num edição: <input type="text" name="num_edicao" value="${requestScope.revista.num_edicao}" /> <br /> 
		Ano Revista: <input type="text" name="ano_revista" value="${requestScope.revista.ano_revista}" /> <br /> 
		Disponibilidade: <input type="text" name="disponibilidade"  value="${requestScope.revista.disponibilidade}"/> <br /> 
		Caixa Id: <input type="text" name="idcaixa" value="${requestScope.revista.idcaixa}" /> <br /> 
		<input type="hidden" name="logica"
			value="EditaRevista"> 
			
		<input type="submit" value="Edita Revista">
	</form>

	<c:import url="rodape.jsp" />
</body>
</html>