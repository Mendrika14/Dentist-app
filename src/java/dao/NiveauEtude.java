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

/**
 *
 * @author Mendrika
 */
public class NiveauEtude {
    private String id;
    private String nom;

    public NiveauEtude(String id, String nom) {
        this.id = id;
        this.nom = nom;
    }


    public String getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }
    
    
    public static List<NiveauEtude> get_list_niveau(Connection con)throws Exception{
        List<NiveauEtude> liste=null;
        PreparedStatement stmt=null;
        try{
            String dona="SELECT *from NiveauEtude";
            stmt=con.prepareStatement(dona);            
            ResultSet fin=stmt.executeQuery();
            liste=new ArrayList<>();
            int iaa=0;
            while(fin.next()){
                liste.add(new NiveauEtude(fin.getString(1),fin.getString(2)));
            }
        }
        finally{
            if(con!=null){
             con.close(); 
            }
        }
        return liste;
    }
}
