/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

/**
 *
 * @author Mendrika
 */
public class Specialite {
    private String id;
    private String nom;

    public Specialite(String id, String nom) {
        this.id = id;
        this.nom = nom;
    }

    public String getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }
    
    public static List<Specialite> get_specialite(Connection con)throws Exception{
        List<Specialite> liste=null;
        PreparedStatement stmt=null;
        try{
            String dona="SELECT *from Specialite";
            stmt=con.prepareStatement(dona);            
            ResultSet fin=stmt.executeQuery();
            liste=new ArrayList<>();
            int iaa=0;
            while(fin.next()){
                liste.add(new Specialite(fin.getString(1),fin.getString(2)));
            }
        }
        finally{
            if(stmt!=null){
             stmt.close(); 
            }
        }
        return liste;
    }
}
