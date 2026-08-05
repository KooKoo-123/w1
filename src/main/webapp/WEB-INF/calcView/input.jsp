<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>title</title>
</head>
<body>
<h1>Test JSP PAGE</h1>
<form action="/calc/calcResult" method="post">
	<input type="number" name="num1" value="10"><br/>
	<input type="number" name="num2" value="20"><br/>
	<input type="submit" value="계산">
	
</form>
</body>
</html>