# Web quản lý xe máy cơ bản
---
Dự án Web quản lý xe máy, sử dụng Java Servlet và JSP.

## Công nghệ đã sử dụng
- Java
    - Java Server Page
    - Java Servlet
    - Apache Tomcat
- Quản lý cơ sở dữ liệu MariaDB sử dụng phpMyAdmin bằng XAMPP

## Các chức năng chính
- Hiển thị danh sách xe máy
- Thêm xe mới
- Sửa thông tin xe máy
- Xóa xe máy
- Tìm kiếm xe máy theo tiêu chí (Tên xe máy)

## Cấu trúc thư mục
- src
    - `Controller/`: Chứa các servlet xử lý logic
    - `Model/`: Chứa các lớp kết nối cơ sở dữ liệu và mô hình dữ liệu
- web
    - Các File Java Server Page cho giao diện
    - `css`: Chứa các file css của thư viện Bootstrap cho giao diện
    - `js`: Chứa các file JavaScript của Bootstrap
    - `META-INF/`, `WEB-INF/`: Cấu hình cho ứng dụng

## Cấu trúc cơ sở dữ liệu
![Cơ sở dữ liệu trong phpMyAdmin](image.png)
- Khóa chính: `MaXe`