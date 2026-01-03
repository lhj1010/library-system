<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>添加用户</title>
</head>
<body>

<a href="index.jsp">返回首页</a>
<hr>

<h3>添加用户</h3>


<form action="ReaderServlet" method="post">
    <input type="hidden" name="action" value="add">
    用户名：
    <input type="text" name="username">
    <input type="submit" value="添加">
</form>

</body>
</html>
