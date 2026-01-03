<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="dao.BorrowDao,java.util.*" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>借阅综合统计</title>
</head>
<body>

<a href="index.jsp">返回首页</a>
<hr>

<h3>📊 借阅综合统计（按图书）</h3>

<table border="1">
<tr>
    <th>书名</th>
    <th>借阅总次数</th>
    <th>已归还</th>
    <th>未归还</th>
</tr>

<%
    List<String[]> list = BorrowDao.statsSummary();
    for (String[] s : list) {
%>
<tr>
    <td><%=s[0]%></td>
    <td><%=s[1]%></td>
    <td><%=s[2]%></td>
    <td><%=s[3]%></td>
</tr>
<%
    }
%>

</table>

</body>
</html>
