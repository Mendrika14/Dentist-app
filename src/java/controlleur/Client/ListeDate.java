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
import java.io.PrintWriter;
import java.sql.Connection;
import java.time.LocalDate;
import java.util.List;
import javax.servlet.RequestDispatcher;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author Mendrika
 */
public class ListeDate extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
    {
        PrintWriter out=null;
        try{
            out=response.getWriter();
            Connection con=new Postgres().getCon();
            List<Client> lista=Client.get_client_list(con, request.getParameter("id"));
            request.setAttribute("mat",  lista);
            RequestDispatcher dispat =request.getRequestDispatcher("/Client/ListeClientFacture.jsp");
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

    }
}
