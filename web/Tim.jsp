<%-- 
    Document   : TimKiem
    Created on : Jan 9, 2026, 2:07:53 PM
    Author     : gmtfarcb
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link href="css/bootstrap.min.css" rel="stylesheet" type="text/css"/>
        <title>Tim kiem</title>
    </head>
    <body>
        <div class="container">
            <form action="Tim" method="POST">
                <h4>Nhập tên xe cần tìm</h4>
                <input class="form-control" type="text" name="TenXe" placeholder="Tên xe..." required/>
                <button type="submit" class="btn btn-success">Tìm kiếm</button>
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
