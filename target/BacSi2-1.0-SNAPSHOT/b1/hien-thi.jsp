<%--
  Created by IntelliJ IDEA.
  User: HP
  Date: 1/22/2026
  Time: 11:33 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<form action="/bac-si/them" method="post">
    <label>Ten bac si</label>
    <input type="text" name="tenBacSi" required>
    <br>
    <label>Tuoi</label>
    <input type="number" name="tuoi" required>
    <br>
    <label>Gioi tinh</label>
    <input type="radio" name="gioiTinh" value="False" required>Nu
    <input type="radio" name="gioiTinh" value="True" >Nam
    <br>
    <label>Ten benh vien</label>
    <select name="benhId">
        <c:forEach items="${listBenhVien}" var="bv">
            <option value="${bv.id}" label="${bv.tenBenhVien}"></option>
        </c:forEach>
    </select>
    <br>
    <button>Save</button>
</form>
    <table border="1" style="border-collapse: collapse">
        <thead>
            <tr>
                <th>Id</th>
                <th>Ten bac si</th>
                <th>Tuoi</th>
                <th>Gioi tinh</th>
                <th>Ten benh vien</th>
                <th>Dia chi</th>
                <th>Hanh dong</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach items="${listBacSi}" var="bs">
                <tr>
                    <td>${bs.id}</td>
                    <td>${bs.tenBacSi}</td>
                    <td>${bs.tuoi}</td>
                    <td>${bs.gioiTinh == false ? "Nu" : "Nam"}</td>
                    <td>${bs.benhVien.tenBenhVien}</td>
                    <td>${bs.benhVien.diaChi}</td>
                    <td>
                        <a href="/bac-si/view-update?id=${bs.id}"><button>Sua</button></a>
                        <a href="/bac-si/xoa?id=${bs.id}"><button>Xoa</button></a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</body>
</html>
