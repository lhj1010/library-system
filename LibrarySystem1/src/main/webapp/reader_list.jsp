<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="entity.Reader,java.util.*" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>用户列表</title>
</head>
<body>

<a href="index.jsp">返回首页</a>
<hr>

<h3>用户管理</h3>

<!-- 查询用户 -->
<form action="ReaderServlet" method="post">
    <input type="hidden" name="action" value="search">
    用户名：
    <input type="text" name="username">
    <input type="submit" value="查询">
</form>

<br>
<a href="reader_add.jsp">添加用户</a>
<br><br>

<table border="1">
<tr>
    <th>ID</th>
    <th>用户名</th>
    <th>操作</th>
</tr>

<%
    List<Reader> list = (List<Reader>) request.getAttribute("list");
    if (list != null) {
        for (Reader r : list) {
%>
<tr>
    <td><%=r.getId()%></td>
    <td><%=r.getUsername()%></td>
    <td>
        <form action="ReaderServlet" method="post" style="display:inline;"
              onsubmit="return confirm('确定删除该用户吗？');">
            <input type="hidden" name="action" value="delete">
            <input type="hidden" name="id" value="<%=r.getId()%>">
            <input type="submit" value="删除">
        </form>
    </td>
</tr>
<%
        }
    }
%>

</table>

</body>
</html>
