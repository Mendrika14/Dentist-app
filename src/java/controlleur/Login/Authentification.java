 /*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package controlleur.Login;

import connection.Postgres;
import dao.Login;
import exception.AfficherException;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 *
 * @author Mendrika
 */
public class Authentification extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */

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
            RequestDispatcher dispat =request.getRequestDispatcher("index.jsp");
            dispat.forward(request, response);
            
            
        }
        catch(Exception ee){                
            AfficherException.afficher(out, ee.getMessage());
              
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
            out=response.getWriter();
            Connection con=new Postgres().getCon();
            Login log=Login.findUser(request.getParameter("email"), request.getParameter("password"), con);
            if(log!=null){
                HttpSession session = request.getSession();
                session.setAttribute("id", log.getId());
                response.sendRedirect("/Dentist/Employer/ListerEmployer");
            }
            else{                
                AfficherException.afficher(out, "user incorrect");
                response.sendRedirect("/Dentist");
            }
        }
        catch(Exception ee){                
            AfficherException.afficher(out, ee.getMessage());
              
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
