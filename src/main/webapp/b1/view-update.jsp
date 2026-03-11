<%--
  Created by IntelliJ IDEA.
  User: HP
  Date: 1/22/2026
  Time: 11:50 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<form action="/bac-si/sua" method="post">
    <input type="number" name="id" value="${bs.id}" readonly hidden>
    <br>
    <label>Ten bac si</label>
    <input type="text" name="tenBacSi" value="${bs.tenBacSi}" required>
    <br>
    <label>Tuoi</label>
    <input type="number" name="tuoi" value="${bs.tuoi}" required>
    <br>
    <label>Gioi tinh</label>
    <input type="radio" name="gioiTinh" value="False" ${bs.gioiTinh == false ? "checked" : ""} >Nu
    <input type="radio" name="gioiTinh" value="True"  ${bs.gioiTinh == true ? "checked" : ""} >Nam
    <br>
    <label>Ten benh vien</label>
    <select name="benhId">
        <c:forEach items="${listBenhVien}" var="bv">
            <option value="${bv.id}" label="${bv.tenBenhVien}"  ${bs.benhVien.id == bv.id ? "selected" : ""}></option>
        </c:forEach>
    </select>
    <br>
    <button>Save</button>

</form>
</body>
</html>
