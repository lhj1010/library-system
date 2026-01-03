<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="entity.Borrow,java.util.*" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>借阅记录</title>
</head>
<body>

<a href="index.jsp">返回首页</a>
<hr>

<h3>借阅记录</h3>

<table border="1">
<tr>
    <th>记录ID</th>
    <th>图书ID</th>
    <th>用户ID</th>
    <th>借书日期</th>
    <th>还书日期</th>
    <th>操作</th>
</tr>

<%
    List<Borrow> list = (List<Borrow>) request.getAttribute("list");
    if (list != null) {
        for (Borrow b : list) {
%>
<tr>
    <td><%=b.getId()%></td>
    <td><%=b.getBookId()%></td>
    <td><%=b.getReaderId()%></td>
    <td><%=b.getBorrowDate()%></td>
    <td><%= (b.getReturnDate() == null ? "未归还" : b.getReturnDate()) %></td>
    <td>
        <% if (b.getReturnDate() == null) { %>
        <form action="BorrowServlet" method="post">
            <input type="hidden" name="action" value="return">
            <input type="hidden" name="borrowId" value="<%=b.getId()%>">
            <input type="hidden" name="bookId" value="<%=b.getBookId()%>">
            <input type="submit" value="还书">
        </form>
        <% } %>
    </td>
</tr>
<%
        }
    }
%>

</table>

</body>
</html>
