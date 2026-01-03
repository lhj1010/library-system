<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>还书</title>
</head>
<body>

<a href="index.jsp">返回首页</a>
<hr>

<h3>还书</h3>

<form action="BorrowServlet" method="post">
    <input type="hidden" name="action" value="return">
    借阅记录ID：<input type="text" name="borrowId"><br><br>
    图书ID：<input type="text" name="bookId"><br><br>
    <input type="submit" value="还书">
</form>

</body>
</html>
