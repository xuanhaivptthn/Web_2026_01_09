<%-- 
    Document   : Sua
    Created on : Jan 9, 2026, 10:53:20 PM
    Author     : gmtfarcb
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link href="css/bootstrap.min.css" rel="stylesheet" type="text/css"/>
        <title>Sua</title>
    </head>
    <body>
        <div class="container">
            <h1>Sửa dữ liệu</h1>
            <form action="Sua" method="POST">
                <table class="table">
                    <tr>
                        <th>Mã: </th>
                        <td><input class="form-control-plaintext" type="text" name="MaXe" value="<%= request.getAttribute("MaXe")%>" readonly></td>
                    </tr>
                    <tr>
                        <th>Tên: </th>
                        <td><input class="form-control" type="text" name="TenXe" value="<%= request.getAttribute("TenXe")%>"></td>
                    </tr>
                    <tr>
                        <th>BKS: </th>
                        <td><input class="form-control" type="text" name="BKSXe" value="<%= request.getAttribute("BKSXe")%>"></td>
                    </tr>
                    <tr>
                        <th>Hãng: </th>
                        <td><input class="form-control" type="text" name="HangXe" value="<%= request.getAttribute("HangXe")%>"></td>
                    </tr>
                    <tr>
                        <th>Chủ: </th>
                        <td><input class="form-control" type="text" name="ChuXe" value="<%= request.getAttribute("ChuXe")%>"></td>
                    </tr>
                    <tr>
                        <th>Năm đăng ký: </th>
                        <td><input class="form-control" type="text" name="NamDangKy" value="<%= request.getAttribute("NamDangKy")%>"></td>
                    </tr>
                </table>
                <hr>
                <button type="submit" class="btn btn-danger">Sửa</button>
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
