<%-- 
    Document   : Them
    Created on : Jan 9, 2026, 3:54:34 PM
    Author     : gmtfarcb
--%>
<%
    String TenXe = "", BKSXe = "", HangXe = "", ChuXe = "";
    String NamDangKy = "";
    String MaXe =(String) request.getAttribute("MaXe");
    if (MaXe != null && MaXe != "") {
        TenXe = (String) request.getAttribute("TenXe");
        BKSXe = (String) request.getAttribute("BKSXe");
        HangXe = (String) request.getAttribute("HangXe");
        ChuXe = (String) request.getAttribute("ChuXe");
        NamDangKy = (String) request.getAttribute("NamDangKy");
    }
    else {
        MaXe = "";
    }

%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link href="css/bootstrap.min.css" rel="stylesheet" type="text/css"/>
        <title>Them</title>
    </head>
    <body>
        <div class="container">
            <h1>Thêm xe mới</h1>

            <%                String status = (String) request.getAttribute("status");
                if (status != null) {
            %>
            <hr>
            <h4><%= status%></h4>
            <%
                }
            %>
            <hr>
            <form action="Them" method="POST">
                <table>
                    <tr>
                        <td>Mã</td>
                        <td><input class="form-control" type="text" name="MaXe" value="<%= MaXe%>" required></td>
                    </tr>
                    <tr>
                        <td>Tên</td>
                        <td><input class="form-control" type="text" name="TenXe" value="<%=TenXe%>" required></td>
                    </tr>
                    <tr>
                        <td>BKS</td>
                        <td><input class="form-control" type="text" name="BKSXe" value="<%=BKSXe%>" required></td>
                    </tr>
                    <tr>
                        <td>Hãng</td>
                        <td><input class="form-control" type="text" name="HangXe" value="<%= HangXe%>" required></td>
                    </tr>
                    <tr>
                        <td>Chủ</td>
                        <td><input class="form-control" type="text" name="ChuXe" value="<%= ChuXe%>" required></td>
                    </tr>
                    <tr>
                        <td>Năm đăng ký</td>
                        <td><input class="form-control" type="number" name="NamDangKy" value="<%=NamDangKy%>" required></td>
                    </tr>
                </table>
                <hr>
                <button type="submit" class="btn btn-success">Thêm</button>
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
