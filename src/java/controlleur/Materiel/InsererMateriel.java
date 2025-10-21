/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package controlleur.Materiel;

import connection.Postgres;
import dao.Employer;
import dao.Materiel;
import dao.NiveauEtude;
import dao.Specialite;
import exception.AfficherException;
import gestionsynthaxe.Convertisseur;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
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
public class InsererMateriel extends HttpServlet {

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
            out.println("<title>Servlet InsererMateriel</title>");            
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet InsererMateriel at " + request.getContextPath() + "</h1>");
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
            List<Materiel> pro=Materiel.get_materiel(con);
            request.setAttribute("specialite", pro);

            RequestDispatcher dispat =request.getRequestDispatcher("/Materiel/InsererMateriel.jsp");
            dispat.forward(request, response);  
        }
        catch(Exception a){
            out.println(a.getMessage());
            AfficherException.afficher(out, a.getMessage());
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
        Materiel emp=new Materiel();
        emp.setId(Integer.parseInt(request.getParameter("id")));
        PrintWriter out=null;
        try{
            out=response.getWriter();            
            Connection con=new Postgres().getCon();
            emp.setQuantite(Integer.parseInt(request.getParameter("quantite")));
            emp.setMontant(Integer.parseInt(request.getParameter("prix")));
            emp.save(con);
            request.setAttribute("message", "Inserer avec succes");
            doGet(request, response);            
        }
        catch(Exception ee){     
            ee.printStackTrace();
            out.println(ee.getMessage());
            AfficherException.afficher(out,ee.getMessage());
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
