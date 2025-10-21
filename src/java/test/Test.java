/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package test;

import connection.Postgres;
import dao.Client;
import gestionsynthaxe.Convertisseur;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.List;

/**
 *
 * @author Mendrika
 */
public class Test {
    public static void main(String[] args){
        try{
            Connection con=new Postgres().getCon();
            Convertisseur.get_current_sequence("employer", con);
            con.close();
        }
        catch(Exception aa){
            aa.printStackTrace();
        }
    }
}
