/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package controlleur.Client;

import connection.Postgres;
import dao.Client;
import dao.Facture;
import dao.Materiel;
import dao.Service;
import exception.AfficherException;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author Mendrika
 */
public class PayerFacturation extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet PayerFacturation</title>");            
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet PayerFacturation at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response){
        PrintWriter out=null;
        try{
            out=response.getWriter();
            Connection con=new Postgres().getCon();
            List<Service> lista=Service.get_service_by_Client(con,Integer.parseInt(request.getParameter("id")),LocalDate.parse(request.getParameter("date")));
            request.setAttribute("service",  lista);
            request.setAttribute("id",  request.getParameter("id"));
            List<Materiel> listaa=Service.get_Materiel_by_Client(con,Integer.parseInt(request.getParameter("id")));
            request.setAttribute("materiel",  listaa);
            RequestDispatcher dispat =request.getRequestDispatcher("/Client/PayerFacturation.jsp");
            dispat.forward(request, response);
        }
        catch(Exception aaza){

            aaza.printStackTrace();
            AfficherException.afficher(out, aaza.getMessage());
        }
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
    protected void doPost(HttpServletRequest request, HttpServletResponse response){
        PrintWriter out=null;
        try{
            Connection con=new Postgres().getCon();
            
            Facture.insert(con, Double.parseDouble(request.getParameter("montant")), Integer.parseInt(request.getParameter("ida")));
            request.setAttribute("message", "Inserer avec succes");
            doGet(request, response);
        }
        catch(Exception aaza){

            aaza.printStackTrace();
            AfficherException.afficher(out, aaza.getMessage());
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
