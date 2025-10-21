/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package dao;

import gestionsynthaxe.Convertisseur;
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
public class Facture {
    private int id;
    private LocalDate date;
    private String idClient;
    private String idTraitement;
    private String remsise;
    private String[] remise;
    private String[] durrer;
    private String[] materiel;
    private String[] quantite;
    public int getId() {
        return id;
    }

    public String[] getQuantite() {
        return quantite;
    }

    public void setQuantite(String[] quantite) {
        this.quantite = quantite;
    }

    public String[] getRemise() {
        return remise;
    }

    public void setRemise(String[] remise) {
        this.remise = remise;
    }



    public String[] getDurrer() {
        return durrer;
    }

    public void setDurrer(String[] durrer) {
        for(int i=0;i<durrer.length;i++){
            System.out.println(durrer[i]);
        }
        this.durrer = durrer;
    }

    public String[] getMateriel() {
        return materiel;
    }

    public void setMateriel(String[] materiel) {
        for(int i=0;i<materiel.length;i++){
            System.out.println(materiel[i]);
        }
        this.materiel = materiel;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getIdClient() {
        return idClient;
    }

    public void setIdClient(String idClient) {
        this.idClient = idClient;
    }

    public String getIdTraitement() {
        return idTraitement;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setIdTraitement(String idTraitement) {
        this.idTraitement = idTraitement;
    }
    public static void insert(Connection con,double montant,int idClient)throws Exception{
        Statement stmt=null;
        String inserer="";
        String don="Insert into Paye(idFacture,montant,date) values("+idClient+","+montant+",'"+LocalDate.now()+"')";
        System.out.println(don);
        stmt=con.createStatement();
        stmt.executeUpdate(don);        
    }

    public void save(Connection con) throws Exception{
        PreparedStatement stmt=null;
        try{
            String inserer="";
            Client xxx=Client.find_ById(con, this.getIdClient());
            double vvv=0;
            vvv=Double.parseDouble(remsise);
            if(LocalDate.now().getDayOfMonth()==(xxx.getDate().getDayOfMonth()) && LocalDate.now().getMonthValue()==(xxx.getDate().getMonthValue())){
                vvv=50;
            }
            if(LocalDate.now().getDayOfMonth()==1 && LocalDate.now().getMonthValue()==1){
                vvv=100;
            }
            String don="Insert into Facture(date,idClient,idTraitement,remise) values('"+this.getDate()+"',"+this.getIdClient()+","+this.getIdTraitement()+","+vvv+")";
            System.out.println(don);
            stmt=con.prepareStatement(don);
            stmt.executeUpdate();
            int seq=Convertisseur.get_current_sequence("facture", con);
//            for(int i=0;i<this.employer.length;i++){                
//                don="Insert into ServiceEmployer values("+seq+","+employer[i]+",'"+durrer[i]+":00')";
//                System.out.println(don);
//                stmt=con.prepareStatement(don);
//                stmt.executeUpdate();
//            }
            for(int i=0;i<this.materiel.length;i++){                
                double vvva=0;
                if(Integer.parseInt(quantite[i])!=0){
                    vvva=Double.parseDouble(remise[i]);
                    if(LocalDate.now().getDayOfMonth()==(xxx.getDate().getDayOfMonth()) && LocalDate.now().getMonthValue()==(xxx.getDate().getMonthValue())){
                        vvva=50;
                    }
                    if(LocalDate.now().getDayOfMonth()==1 && LocalDate.now().getMonthValue()==1){
                        vvva=100;
                    }
                    don="Insert into ServiceMateriel values("+materiel[i]+","+seq+","+Integer.parseInt(quantite[i])+","+vvva+")";
                    System.out.println(don);
                    stmt=con.prepareStatement(don);
                    stmt.executeUpdate();                
                }
            }
        }
        finally{
            if(stmt!=null){
             stmt.close();            
            }
        }
    }

    public String getRemsise() {
        return remsise;
    }

    public void setRemsise(String remsise) {
        this.remsise = remsise;
    }
    
    
}
