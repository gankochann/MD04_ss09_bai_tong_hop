<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: phamn
  Date: 21/08/2025
  Time: 9:28 SA
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>list seed</title>
</head>
<body>
<h1>DANH SACH HAT GIONG</h1>
<form method="get" action="<%=request.getContextPath()%>/seedController/findAll">
    <input type="text" placeholder="tim kiem theo ten hat giong" name="searchName" id="searchName">
    <input type="submit" value="tim kiem">
</form>
<a href="<%=request.getContextPath()%>/seedController/init">them hat giong</a>
<table border="1px">
    <thead>
    <tr>
        <th>ID</th>
        <th>TEN HAT GIONG</th>
        <th>SO LUONG</th>
        <th>DANH MUC</th>
        <th>HANH DONG</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach items="${seedList}" var="seed">
        <tr>
            <td>${seed.id}</td>
            <td>${seed.seedName}</td>
            <td>${seed.quantity}</td>
            <td>${seed.category.categoryName}</td>
            <td>
                <a href="<%=request.getContextPath()%>/seedController/edit?id=${seed.id}">EDIT</a>
                <a href="<%=request.getContextPath()%>/seedController/delete?id=${seed.id}" onclick="return confirm('ban co chac muon xoa khong?')">DELETE</a>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>

<c:forEach items="${pageList}" var="page">
    <button>
        <a href="/seedController/findAll?page=${page}">
            ${page}
        </a>
    </button>
</c:forEach>
</body>
</html>
