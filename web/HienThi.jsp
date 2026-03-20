<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List" %>
<%@page import="Model.XeMay" %>

<%
    List<XeMay> list = (List<XeMay>) request.getAttribute("listXeMay");
    String status = (String) request.getAttribute("status");
%>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <link href="css/bootstrap.min.css" rel="stylesheet" type="text/css"/>
        <title>Danh sach xe may</title>
    </head>
    <body>
        <div class="container">
            <h1>DANH SÁCH</h1>
            <button type="button" class="btn btn-primary" onclick="addNew()">Thêm mới</button>
            <button type="button" class="btn btn-info" id="searchBtn" onclick="search()">Tìm kiếm</button>
            <button type="button" class="btn btn-secondary" id="refreshBtn" onclick="refreshList()">Tải lại danh sách</button>

            <%
                if (status != null) {
                    if (status.equalsIgnoreCase("XoaThanhCong")) {
                        out.print("<hr><h4>Xóa xe thành công</h4>");
                    } else if (status.equalsIgnoreCase("TimThanhCong")) {
                        out.print("<hr><h4>Kết quả tìm kiếm</h4>");
                    } else if (status.equalsIgnoreCase("TimKhongThanhCong")) {
                        out.print("<hr><h4>Không tìm thấy xe</h4>");
                    } else if (status.equalsIgnoreCase("ThemThanhCong")) {
                        out.print("<hr><h4>Thêm thành công</h4>");
                    } else if (status.equalsIgnoreCase("ThemKhongThanhCong")) {
                        out.print("<hr><h4>Thêm không thành công</h4>");
                    } else if (status.equalsIgnoreCase("SuaThanhCong")) {
                        out.print("<hr><h4>Sửa thành công</h4>");
                    }
                }
            %>
            <hr>
            <table class="table">
                <tr>
                    <th>Mã</th>
                    <th>Tên</th>
                    <th>BKS</th>
                    <th>Hãng</th>
                    <th>Chủ</th>
                    <th>Năm đăng ký</th>
                    <th>Hành động</th>
                </tr>

                <%
                    if (list != null) {
                        for (XeMay item : list) {
                %>
                <tr>
                    <td><%=item.getMaXe()%></td>
                    <td><%=item.getTenXe()%></td>
                    <td><%=item.getBKSXe()%></td>
                    <td><%=item.getHangXe()%></td>
                    <td><%=item.getChuXe()%></td>
                    <td><%=item.getNamDangKy()%></td>
                    <td >
                        <button type="button" class="btn btn-success" onclick="updateItem('<%=item.getMaXe()%>')">Sửa</button>
                        <button type="button" class="btn btn-danger" onclick="deleteItem('<%=item.getMaXe()%>')">Xóa</button>
                    </td>   

                </tr>
                <%
                        }
                    }
                %>


            </table>


        </div>
        <script src="js/bootstrap.bundle.min.js" type="text/javascript"></script>
        <script>
                        function search() {
                            window.location.href = "Tim.jsp";
                        }
                        function refreshList() {
                            window.location.href = "HienThi";
                        }
                        function deleteItem(MaXe) {
                            window.location.href = "Xoa?MaXe=" + MaXe;
                        }
                        function addNew() {
                            window.location.href = "Them.jsp";
                        }
                        function updateItem(MaXe) {
                            window.location.href = "Sua?MaXe=" + MaXe;
                        }
        </script>
    </body>
</html>
