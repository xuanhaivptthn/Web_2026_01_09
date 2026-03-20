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
@WebServlet(name = "Sua", urlPatterns = {"/Sua"})
public class Sua extends HttpServlet {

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
        String MaXe = request.getParameter("MaXe");
        XeMayDAO db = new XeMayDAO();
        XeMay item = db.getById(MaXe);

        request.setAttribute("MaXe", item.getMaXe());
        request.setAttribute("TenXe", item.getTenXe());
        request.setAttribute("BKSXe", item.getBKSXe());
        request.setAttribute("HangXe", item.getHangXe());
        request.setAttribute("ChuXe", item.getChuXe());
        request.setAttribute("NamDangKy", item.getNamDangKy());
        request.getRequestDispatcher("Sua.jsp").forward(request, response);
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

        XeMay item = new XeMay(MaXe, TenXe, BKSXe, HangXe, ChuXe, NamDangKy);
        XeMayDAO db = new XeMayDAO();
        db.edit(item);
        response.sendRedirect(request.getContextPath() + "/HienThi?status=SuaThanhCong");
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
