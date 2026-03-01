<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Tabela de temperaturas</title>
</head>
<body>
	<table border="1">
		<tr>
			<th>Celsius ºC</th>
			<th>Fahrenheit ºF</th>
		</tr>
		<%for(int temp=-40;temp<=100;temp+=10){ %>
		<tr>
			<td><%=temp %></td>
			<td><%=temp * 1.8 + 32 %></td>
		</tr>
		<%}%>
		
		<% 
		if (request.getParameter("temp") != null){
			Float temperatura;
			try {
				temperatura = Float.parseFloat( request.getParameter("temp") );
			}catch(Exception e){
				temperatura = 0f;
			}
		%>
			<tr>
				<td><%= temperatura %></td>
				<td><%= temperatura * 1.8 + 32 %></td>
			</tr>
		<%}//if %>

		
	</table>
	<form action="temperatura.jsp">
  		<label>Digite a Temperatura:</label><br>
  		<input type="text"  name="temp"><br><br>
  		<input type="submit" value="Submit">
	</form> 
</body>
</html>