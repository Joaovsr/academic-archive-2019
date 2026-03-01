<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ include file="autenticacao.jsp" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Adiciona Revista</title>
</head>
<body>
	<c:import url="cabecalho.jsp" />
	<h3>Adicionar Revista</h3>
	<form action="controle" method="post">
		Coleção: <input type="text" name="colecao" /> <br /> 
		Num edição: <input type="text" name="num_edicao" /> <br /> 
		Ano Revista: <input type="text" name="ano_revista" /> <br /> 
		
		Disponibilidade:
		<select name="disponibilidade">
			<option value="disponivel">Disponível</option>
			<option value="Indisponivel">Indisponível</option>
		</select>
		<br>
		
		
		Caixa:
		<jsp:useBean id="dao" class="jvsr.clubedaleitura.dao.CaixaDAO"/>
		<select name="idcaixa">
    		<c:forEach var="caixa" items="${dao.listaCaixas()}">
        		<option value="${caixa.idcaixa}">${caixa.cor}</option>
    		</c:forEach>
		</select>
		<br>

		<input type="hidden" name="logica" value="AdicionaRevista"> 
			
		<input type="submit" value="Gravar" />
	
	</form>
	<c:import url="rodape.jsp" />
</body>
</html>