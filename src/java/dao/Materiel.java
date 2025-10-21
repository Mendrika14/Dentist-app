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
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Mendrika
 */
public class Materiel {
    private int id;
    private String nom;
    private String date;
    private double montant;
    private double prix_conseiller;
    private double remise;
    private double marge;
    private double quantite;

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setMontant(double montant) throws Exception {
        if(montant>0){
            this.montant = montant;
        }
        else{
            throw new Exception("montant doit etre positif");
        }
    }

    public Materiel() {
    }

    public Materiel(int id, String nom, double montant) {
        this.id = id;
        this.nom = nom;
        this.montant = montant;
    }
        public void save(Connection con)throws Exception{
        PreparedStatement stmt=null;
        try{
            String inserer="";
            String don="Insert into stock values("+this.getId()+","+this.getMontant()+",'"+LocalDate.now()+"',"+this.getQuantite()+")";
            System.out.println(don);
            stmt=con.prepareStatement(don);
            stmt.executeUpdate();
     
        }
        finally{
            if(stmt!=null){
             stmt.close();            
            }
        }
    }
    public static List<Materiel> get_materiel(Connection con)throws Exception{
        LocalDate liste=null;
        PreparedStatement stmt=null;
        ResultSet fin=null;
        List<Materiel> list=new ArrayList<>();
        try{
            String dona="SELECT *from materiel";
            stmt=con.prepareStatement(dona);            
             fin=stmt.executeQuery();
            while(fin.next()){
                list.add(new Materiel(fin.getInt(1),fin.getString(2),fin.getDouble(3)));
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
    public static List<Materiel> get_materiel_benefice(Connection con)throws Exception{
        LocalDate liste=null;
        PreparedStatement stmt=null;
        ResultSet fin=null;
        List<Materiel> list=new ArrayList<>();
        try{
            String dona="SELECT id,nom,avg(prixachat),sum(quantite) from v_stock group by id,nom";
            stmt=con.prepareStatement(dona);            
             fin=stmt.executeQuery();
            while(fin.next()){
                double ben=0;
                Materiel x=new Materiel(fin.getInt(1),fin.getString(2),fin.getDouble(3));
                
                x.setPrix_conseiller(fin.getDouble(3));
                x.setQuantite((fin.getDouble(4)));
                list.add(x);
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

    public double getQuantite() {
        return quantite;
    }

    public void setQuantite(double quantite) throws Exception {
        if(quantite>0){
            this.quantite = quantite;        
        }
        else{
            throw new Exception("Quantite doit etre positif");
        }
    }

    public double getMarge() {
        double ben=0;
        if(montant>1000 && montant<=5000 ){
            ben=1.5;
        }
        if(montant>5000 && montant<=10000 ){
            ben=1.3;                
        }
        if(montant>10000){
            ben=1.1;
        }
        return (ben-1)*100;
    }

    public void setMarge() {
        this.marge = marge;
    }
    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public double getMontant() {
        return montant;
    }

    public double getPrix_conseiller() {
        double ben=0;
        if(montant>1000 && montant<=5000 ){
            ben=1.5;
        }
        if(montant>5000 && montant<=10000 ){
            ben=1.3;                
        }
        if(montant>10000){
            ben=1.1;
        }
        return prix_conseiller*ben;    
    }

    public void setPrix_conseiller(double prix_conseiller) {
        this.prix_conseiller = prix_conseiller;
    }

    public double getBenefice() {
        double ben=0;
        if(montant>1000 && montant<=5000 ){
            ben=1.5;
        }
        if(montant>5000 && montant<=10000 ){
            ben=1.3;                
        }
        if(montant>10000){
            ben=1.1;
        }
        return (montant*ben)-montant;
    }

    public double getRemise() {
        return remise;
    }

    public void setRemise(double remise) {
        this.remise = remise;
    }


    
}
