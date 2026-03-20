/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Controller;

import Model.XeMay;
import Model.XeMayDAO;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 *
 * @author gmtfarcb
 */
@WebServlet(name = "Them", urlPatterns = {"/Them"})
public class Them extends HttpServlet {

    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String MaXe = request.getParameter("MaXe");
        String TenXe = request.getParameter("TenXe");
        String BKSXe = request.getParameter("BKSXe");
        String HangXe = request.getParameter("HangXe");
        String ChuXe = request.getParameter("ChuXe");
        int NamDangKy = Integer.parseInt(request.getParameter("NamDangKy"));
        
        XeMayDAO db = new XeMayDAO();
        XeMay item = new XeMay(MaXe, TenXe, BKSXe, HangXe, ChuXe, NamDangKy);
        if (db.isExist(item)) {
            request.setAttribute("status", "Trùng mã xe - " + MaXe);
            request.setAttribute("MaXe", MaXe);
            request.setAttribute("TenXe", TenXe);
            request.setAttribute("BKSXe", BKSXe);
            request.setAttribute("HangXe", HangXe);
            request.setAttribute("ChuXe", ChuXe);
            request.setAttribute("NamDangKy", NamDangKy);
            request.getRequestDispatcher("Them.jsp").forward(request, response);
//            response.sendRedirect(request.getContextPath() + "/HienThi?status=ThemKhongThanhCong");
        }
        else {
            db.addNew(item);
            response.sendRedirect(request.getContextPath() + "/HienThi?status=ThemThanhCong");
        }
        
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
