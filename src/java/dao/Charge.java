/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Mendrika
 */
public class Charge {
    private double montant;
    private String nom;
    private String id;
    private LocalDate date;
    public void save(Connection con) throws Exception{
        Statement stmt=null;
        String inserer="";
        String don="Insert into Depense(date,montant,idcharge) values('"+this.getDate()+"',"+this.getMontant()+","+this.getId()+")";
        System.out.println(don);
        stmt=con.createStatement();
        stmt.executeUpdate(don);          
    }        
    public static double get_benefice_total(Connection con) throws Exception{
        List<Charge> plll=Charge.get_list_benefice_total(con);
        double poa=0;
        for(int i=0;i<plll.size();i++){
            poa+=plll.get(i).getMontant();
        }
        return poa;
    }
    public static List<Charge> get_list_benefice_total(Connection con) throws Exception{
        PreparedStatement stmt=null;
        ResultSet fin=null;
        List<Charge> list=new ArrayList<>();
        try{
            String dona="SELECT date,sum(montant) as montant from Paye group by date";
            System.out.println(dona);
            stmt=con.prepareStatement(dona);            
            fin=stmt.executeQuery();
            while(fin.next()){
                Charge vvv=new Charge();
                vvv.setDate(fin.getDate("date").toLocalDate());
                vvv.setMontant(fin.getDouble("montant"));
                list.add(vvv);
            }              
        }
        finally{
            if(stmt!=null){
             stmt.close(); 
            }
            if(fin!=null){
             fin.close(); 
            }
        }
        return list;
    }
    public static List<Charge> get_charge(Connection con) throws Exception{
        PreparedStatement stmt=null;
        ResultSet fin=null;
        List<Charge> list=new ArrayList<>();
        try{
            String dona="SELECT * from charge";
            System.out.println(dona);
            stmt=con.prepareStatement(dona);            
            fin=stmt.executeQuery();
            while(fin.next()){
                Charge vvv=new Charge();
                vvv.setId(fin.getString("id"));
                vvv.setNom(fin.getString("nom"));
                list.add(vvv);
            }              
        }
        finally{
            if(stmt!=null){
             stmt.close(); 
            }
            if(fin!=null){
             fin.close(); 
            }
        }
        return list;
    }
    public static double get_charge_global(Connection con) throws Exception{
        List<Charge> pol=Charge.get_charge_total(con);
        double b=0;
        for(int i=0;i<pol.size();i++){
            b+=pol.get(i).getMontant();
        }
        return b;
    }
    public static List<Charge> get_charge_total(Connection con) throws Exception{
        PreparedStatement stmt=null;
        ResultSet fin=null;
        List<Charge> list=new ArrayList<>();
        try{
            String dona="SELECT id,nom,date,sum(montant) as montant from v_charge group by id,nom,date";
            System.out.println(dona);
            stmt=con.prepareStatement(dona);            
            fin=stmt.executeQuery();
            while(fin.next()){
                Charge vvv=new Charge();
                vvv.setId(fin.getString("id"));
                vvv.setNom(fin.getString("nom"));
                vvv.setDate(fin.getDate("date").toLocalDate());
                vvv.setMontant(fin.getDouble("montant"));
                list.add(vvv);
            }              
        }
        finally{
            if(stmt!=null){
             stmt.close(); 
            }
            if(fin!=null){
             fin.close(); 
            }
        }
        return list;
    }
    public double getMontant() {
        return montant;
    }

    public void setMontant(double montant) {
        this.montant = montant;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }
     
}
