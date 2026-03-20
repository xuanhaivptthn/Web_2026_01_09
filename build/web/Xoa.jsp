<%-- 
    Document   : Xoa
    Created on : Jan 9, 2026, 2:38:49 PM
    Author     : gmtfarcb
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link href="css/bootstrap.min.css" rel="stylesheet" type="text/css"/>
        <title>Xoa</title>
    </head>
    <body>
        <div class="container">
            <h1>Xác nhận xóa dữ liệu</h1>
            <table class="table">
                <tr>
                    <th>Mã: </th>
                    <td><%= request.getAttribute("MaXe")%></td>
                </tr>
                <tr>
                    <th>Tên: </th>
                    <td><%= request.getAttribute("TenXe")%></td>
                </tr>
                <tr>
                    <th>BKS: </th>
                    <td><%= request.getAttribute("BKSXe")%></td>
                </tr>
                <tr>
                    <th>Hãng: </th>
                    <td><%= request.getAttribute("HangXe")%></td>
                </tr>
                <tr>
                    <th>Chủ: </th>
                    <td><%= request.getAttribute("ChuXe")%></td>
                </tr>
                <tr>
                    <th>Năm đăng ký: </th>
                    <td><%= request.getAttribute("NamDangKy")%></td>
                </tr>
            </table>
            <hr>
            <form action="Xoa" method="POST">
                <input type="hidden" name="MaXe" value="<%= request.getAttribute("MaXe")%>">
                <button type="submit" class="btn btn-danger">Xóa</button>
                <button type="button" class="btn btn-secondary" onclick="cancel()">Hủy</button>
            </form>

        </div>
        <script>
            function cancel() {
                window.location.href = "HienThi";
            }

        </script>
    </body>
</html>
