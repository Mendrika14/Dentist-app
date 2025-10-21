/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package controlleur.Client;

import connection.Postgres;
import dao.Client;
import dao.Employer;
import dao.Facture;
import dao.Materiel;
import dao.Service;
import exception.AfficherException;
import gestionsynthaxe.Convertisseur;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.time.LocalDate;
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
public class Facturation extends HttpServlet {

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
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
    {
        PrintWriter out=null;
        try{
            out=response.getWriter();
            Connection con=new Postgres().getCon();
            List<Employer> listaaa=Employer.get_list_employer(con);
            request.setAttribute("employer",  listaaa);
            List<Materiel> lista=Materiel.get_materiel(con);
            request.setAttribute("id",  request.getParameter("id"));
            request.setAttribute("materiel",  lista);
            List<Service> listaa=Service.get_service(con,1);
            request.setAttribute("service",  listaa);
            RequestDispatcher dispat =request.getRequestDispatcher("/Client/Facturer.jsp");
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
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
    {
        Facture r=new Facture();
        r.setDate(LocalDate.now());
        r.setIdTraitement(request.getParameter("traitement"));
        r.setMateriel(request.getParameterValues("materiel"));
        r.setQuantite(request.getParameterValues("quantite"));
        r.setIdClient(request.getParameter("client"));
        r.setRemise(request.getParameterValues("remise"));
        r.setRemsise(request.getParameter("remisse"));
        PrintWriter out=null;
        try{
            
            out=response.getWriter();            
            Connection con=new Postgres().getCon();
            r.save(con);
            request.setAttribute("message", "Inserer avec succes");
            doGet(request, response);            
        }
        catch(Exception ee){     
            ee.printStackTrace();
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
