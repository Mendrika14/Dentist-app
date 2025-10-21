/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package controlleur.Employer;

import connection.Postgres;
import dao.Employer;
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
public class InsererEmployer extends HttpServlet {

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
            Connection con=new Postgres().getCon();
            List<Specialite> pro=Specialite.get_specialite(con);
            request.setAttribute("specialite", pro);
            List<NiveauEtude> proa=NiveauEtude.get_list_niveau(con);
            request.setAttribute("niveauetude", proa);

            RequestDispatcher dispat =request.getRequestDispatcher("/Employer/InsererEmployer.jsp");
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
        Employer emp=new Employer();
        emp.setNom(request.getParameter("nom"));
        emp.setPrenom(request.getParameter("prenom"));
        emp.setSexe(request.getParameter("sexe"));
        emp.setNiveau_etude(request.getParameter("niveauetude"));
        emp.setSpecialité(request.getParameterValues("specialite"));
        PrintWriter out=null;
        try{
            out=response.getWriter();            
            Connection con=new Postgres().getCon();
            emp.setDate_de_naissance(Convertisseur.get_date(request.getParameter("date_de_naissance")));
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
