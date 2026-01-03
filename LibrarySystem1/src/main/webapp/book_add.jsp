<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>添加图书</title>
</head>
<body>

<a href="index.jsp">返回首页</a>
<hr>

<h3>图书入库</h3>

<form action="BookServlet" method="post">
<input type="hidden" name="action" value="add">
ISBN：<input type="text" name="isbn"><br>
书名：<input type="text" name="name"><br>
作者：<input type="text" name="author"><br>
出版社：<input type="text" name="publisher"><br>
存放位置：<input type="text" name="location"><br>
库存数量：<input type="text" name="count"><br>
<input type="submit" value="入库">
</form>

</body>
</html>
