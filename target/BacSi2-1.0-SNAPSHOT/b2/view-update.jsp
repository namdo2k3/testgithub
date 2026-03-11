<%--
  Created by IntelliJ IDEA.
  User: HP
  Date: 1/27/2026
  Time: 3:41 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<form action="/don-hang/sua" method="post">
    <input type="number" name="id" value="${dh.id}" hidden >
    <br>
    <label>khach hang</label>
    <input type="text" name="khachHang" value="${dh.khachHang}" required >
    <br>
    <label>so luong</label>
    <input type="number" name="soLuong" value="${dh.soLuong}" required >
    <br>
    <label>da giao</label>
    <input type="radio" name="daGiao" value="false" ${dh.daGiao == false ? "checked" : ""} required >chua giao
    <input type="radio" name="daGiao" value="true"  ${dh.daGiao == true ? "checked" : ""}>da giao
    <br>
    <label>Ten mon</label>
    <select name="idMonAn">
        <c:forEach items="${listMonAn}" var="ma">
            <option value="${ma.id}" label="${ma.tenMon}" ${dh.monAn.id == ma.id ? "selected" : ""}></option>
        </c:forEach>
    </select>
    <br>
    <button>Save</button>
</form>
</body>
</html>
