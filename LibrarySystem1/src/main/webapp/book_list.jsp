<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="dao.BookDao,entity.Book,java.util.*" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>图书列表</title>
</head>
<body>

<a href="index.jsp">返回首页</a>
<hr>

<h3>图书列表</h3>

<!-- ✅ 查询图书 -->
<form action="BookServlet" method="post">
    <input type="hidden" name="action" value="search">
    书名：
    <input type="text" name="name">
    <input type="submit" value="查询">
</form>

<br>
<a href="book_add.jsp">添加图书</a>
<br><br>

<table border="1">
<tr>
    <th>ID</th>
    <th>ISBN</th>
    <th>书名</th>
    <th>作者</th>
    <th>出版社</th>
    <th>位置</th>
    <th>库存</th>
    <th>操作</th>
</tr>

<%
    List<Book> list;

    // 如果是查询结果
    if (request.getAttribute("bookList") != null) {
        list = (List<Book>) request.getAttribute("bookList");
    } else {
        list = BookDao.findAll();
    }

    for (Book b : list) {
%>
<tr>
    <td><%=b.getId()%></td>
    <td><%=b.getIsbn()%></td>
    <td><%=b.getName()%></td>
    <td><%=b.getAuthor()%></td>
    <td><%=b.getPublisher()%></td>
    <td><%=b.getLocation()%></td>
    <td><%=b.getCount()%></td>
    <td>
        <form action="BookServlet" method="post"
              onsubmit="return confirm('确定删除这本书吗？');">
            <input type="hidden" name="action" value="delete">
            <input type="hidden" name="id" value="<%=b.getId()%>">
            <input type="submit" value="删除">
        </form>
    </td>
</tr>
<%
    }
%>

</table>

</body>
</html>
