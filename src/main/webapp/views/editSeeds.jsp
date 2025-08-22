<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: phamn
  Date: 21/08/2025
  Time: 9:29 SA
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>editSeeds</title>
</head>
<body>
<h1>sua hat giong</h1>
<form method="post" action="<%=request.getContextPath()%>/seedController/update">
    <label for="id">id:</label>
    <input type="text" name="id" id="id" value="${seed.id}" readonly>

    <label for="seedName">ten hat giong: </label>
    <input type="text" name="seedName" id="seedName" value="${seed.seedName}"><br>

    <label for="quantity">so luong:</label>
    <input type="number" name="quantity" id="quantity" value="${seed.quantity}"><br>

    <label for="category">danh muc:</label>
    <select name="category.id" id="category">
        <option value="">chon danh muc:</option>
        <c:forEach items="${categoryList}" var="category">
            <option value="${category.id}"
                    <c:if test="${category.id == seed.category.id}">
                selected
            </c:if>>
            ${category.categoryName}</option>
        </c:forEach>
    </select>

    <input type="submit" value="sua hat giong">
</form>
</body>
</html>
