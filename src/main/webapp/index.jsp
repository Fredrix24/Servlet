<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Магазин</title>
</head>
<body>
<h1>Каталог товаров:</h1>
<c:forEach items="${catalog}" var="entry">
    <div>
        <p><b>${entry.value.name}</b></p>
        <p>Цена: ${entry.value.price}, Осталось: ${entry.value.quantity}</p>
        <form action="do-purchase" method="post">
            <input type="hidden" name="product_id" value="${entry.key}"/>
            <button type="submit">Купить</button>
        </form>
    </div>
</c:forEach>

<h1>Корзина:</h1>
<c:if test="${not empty cart}">
    <table border="1">
        <tr>
            <th>Название</th>
            <th>Цена</th>
            <th>Количество</th>
        </tr>
        <c:forEach items="${cart}" var="item">
            <tr>
                <td>${item.name}</td>
                <td>${item.price}</td>
                <td>${item.quantity}</td>
            </tr>
        </c:forEach>
    </table>
</c:if>

<p>Сообщение: ${message}</p>
</body>
</html>