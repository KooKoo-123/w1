<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h1>할일 목록</h1>

${list}

<ul>
	<li>
		<a href="${pageContext.request.contextPath}/todo/read?tid=1">1.</a> 할일 목록 구현 2026-08-05 NOT YET</li>
	<li>
		<a href="${pageContext.request.contextPath}/todo/read?tid=2">2.</a> 할일 등록 구현 2026-08-05 NOT YET</li>
	<li>
		<a href="${pageContext.request.contextPath}/todo/read?tid=3">3.</a>. 할일 수정 구현 2026-08-05 NOT YET</li>
</ul>
<a href="${pageContext.request.contextPath}/todo/register">할일등록</a>
</body>
</html>