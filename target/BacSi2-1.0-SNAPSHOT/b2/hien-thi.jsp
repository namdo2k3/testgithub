<%--
  Created by IntelliJ IDEA.
  User: HP
  Date: 1/27/2026
  Time: 3:02 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<form action="/don-hang/them" method="post">
    <label>khach hang</label>
    <input type="text" name="khachHang" required >
    <br>
    <label>so luong</label>
    <input type="number" name="soLuong" required >
    <br>
    <label>da giao</label>
    <input type="radio" name="daGiao" value="false" required >chua giao
    <input type="radio" name="daGiao" value="true" >da giao
    <br>
    <label>Ten mon</label>
    <select name="idMonAn">
        <c:forEach items="${listMonAn}" var="ma">
            <option value="${ma.id}" label="${ma.tenMon}"></option>
        </c:forEach>
    </select>
    <br>
    <button>Save</button>
</form>
    <table border="1" style="border-collapse: collapse">
        <thead>
            <tr>
                <th>Id</th>
                <th>Khach hang</th>
                <th>So luong</th>
                <th>Da giao</th>
                <th>Ten mon</th>
                <th>Gia tien</th>
                <th>Hanh dong</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach items="${listDonHang}" var="dh">
                <tr>
                    <td>${dh.id}</td>
                    <td>${dh.khachHang}</td>
                    <td>${dh.soLuong}</td>
                    <td>${dh.daGiao == false ? "chua giao" : "da giao"}</td>
                    <td>${dh.monAn.tenMon}</td>
                    <td>${dh.monAn.giaTien}</td>
                    <td>
                        <a href="/don-hang/xoa?id=${dh.id}"><button>Xoa</button></a>
                        <a href="/don-hang/view-update?id=${dh.id}"><button>Sua</button></a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</body>
</html>
