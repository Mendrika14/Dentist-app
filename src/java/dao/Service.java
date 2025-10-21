/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import connection.Postgres;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Mendrika
 */
public class Service {
    private int id;
    private String nom;
    private double cout_employer;
    private double cout_materiel;
    private double cout_moyenne;
    private double pourcentage;
    private double quantite;
    private double remise;

    public double getPourcentage() {
        return pourcentage;
    }

    public double getQuantite() {
        return quantite;
    }

    public void setQuantite(double quantite) {
        this.quantite = quantite;
    }

    public Service(int id, String nom) {
        this.id = id;
        this.nom = nom;
    }

    public void setPourcentage(double pourcentage) {
        this.pourcentage = pourcentage;
    }
    
    public static List<Service> get_service(Connection con,int ia) throws Exception{
        LocalDate liste=null;
        PreparedStatement stmt=null;
        ResultSet fin=null;
        List<Service> list=new ArrayList<>();
        try{
            String dona="SELECT*from traitement order by id";
            stmt=con.prepareStatement(dona);            
             fin=stmt.executeQuery();
            while(fin.next()){
                Service vv=new Service(fin.getInt(1),fin.getString(2));  
                vv.setCout_moyenne(fin.getDouble(4));
                list.add(vv);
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
    public static List<Service> get_service_by_Client(Connection con,int idClient,LocalDate cc) throws Exception{
        LocalDate liste=null;
        PreparedStatement stmt=null;
        ResultSet fin=null;
        List<Service> list=new ArrayList<>();
        try{
            String dona="SELECT*from v_facture_traitement where idClient="+idClient;
            System.out.println(dona);
            stmt=con.prepareStatement(dona);            
            fin=stmt.executeQuery();
            while(fin.next()){
                if(fin.getDate("date").toLocalDate().equals(cc)){
                    Service vv=new Service(fin.getInt(2),fin.getString(3));  
                    vv.setId(fin.getInt("idFacture"));
                    vv.setCout_moyenne(fin.getDouble(4));
                    vv.setRemise(fin.getDouble("remise"));
                    list.add(vv);
                } 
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
    public static List<Materiel> get_Materiel_by_Client(Connection con,int idClient) throws Exception{
        LocalDate liste=null;
        PreparedStatement stmt=null;
        ResultSet fin=null;
        List<Materiel> list=new ArrayList<>();
        try{
            String dona="SELECT*from v_facture_materiel where idClient="+idClient;
            System.out.println(dona);
            stmt=con.prepareStatement(dona);            
             fin=stmt.executeQuery();
            while(fin.next()){
                Materiel vv=new Materiel();  
                vv.setId(fin.getInt(3));
                vv.setNom(fin.getString(4));
                vv.setMontant(fin.getDouble(5));
                vv.setQuantite(fin.getDouble(6));
                vv.setRemise(fin.getDouble("remise"));
                list.add(vv);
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
    
    public static double getCoutEmployerById(Connection con, int id) throws Exception{
        List<Service> pa=Service.get_service_employer(con);
        for(int i=0;i<pa.size();i++){
            if(pa.get(i).getId()==id){
                return pa.get(i).getCout_employer();
            }
        }
        return 0;
    }
    public static double getCoutMaterielById(Connection con, int id) throws Exception{
        List<Service> pa=Service.get_service_materiel(con);
        for(int i=0;i<pa.size();i++){
            if(pa.get(i).getId()==id){
                return pa.get(i).getCout_materiel();
            }        
        }
        return 0;
    }
    public static List<Service> get_all_service(Connection con) throws SQLException{
        LocalDate liste=null;
        PreparedStatement stmt=null;
        ResultSet fin=null;
        List<Service> list=new ArrayList<>();
        try{
            String dona="SELECT * from traitement";
            stmt=con.prepareStatement(dona);            
             fin=stmt.executeQuery();
            while(fin.next()){
                Service vv=new Service(fin.getInt(1),fin.getString(3));    
                vv.setCout_materiel(fin.getDouble(4));
                list.add(vv);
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
    public static List<Service> get_service_materiel(Connection con) throws SQLException{
        LocalDate liste=null;
        PreparedStatement stmt=null;
        ResultSet fin=null;
        List<Service> list=new ArrayList<>();
        try{
            String dona="SELECT idTraitement,idFacture,nom,avg(cout) from v_materiel group by idTraitement,idFacture,nom";
            stmt=con.prepareStatement(dona);            
             fin=stmt.executeQuery();
            while(fin.next()){
                Service vv=new Service(fin.getInt(1),fin.getString(3));    
                vv.setCout_materiel(fin.getDouble(4));
                list.add(vv);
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
    public static void updateService(int value,int ida)throws Exception{
        PreparedStatement stmt=null;
        Connection con=null;
        try{
            con=new Postgres().getCon();
            String don="update traitement set pourcentage="+value+" where id="+ida;
            System.out.println(don);
            stmt=con.prepareStatement(don);
            stmt.executeUpdate();
        }
        finally{
            stmt.close();
            con.close();
        }
    }
    public static List<Service> get_service_employer(Connection con) throws SQLException{
        LocalDate liste=null;
        PreparedStatement stmt=null;
        ResultSet fin=null;
        List<Service> list=new ArrayList<>();
        try{
            String dona="SELECT idTraitement,idFacture,nom,(sum((EXTRACT(epoch FROM duree)/3600)*salaire)/count(*)) as tot from v_service group by idTraitement,idFacture,nom";
            stmt=con.prepareStatement(dona);            
             fin=stmt.executeQuery();
            int iaa=1;
            while(fin.next()){
                Service vv=new Service(fin.getInt(1),fin.getString(3));    
                vv.setCout_employer(fin.getDouble(4));
                list.add(vv);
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


    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public double getCout_employer() {
        return cout_employer;
    }

    public void setCout_employer(double cout_employer) {
        this.cout_employer = cout_employer;
    }

    public double getCout_materiel() {
        return cout_materiel;
    }

    public void setCout_materiel(double cout_materiel) {
        this.cout_materiel = cout_materiel;
    }

    public double getCout_moyenne() {
        return cout_moyenne;
    }

    public void setCout_moyenne(double cout_moyenne) {
        this.cout_moyenne = cout_moyenne;
    }


    public void setId(int id) {
        this.id = id;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public double getRemise() {
        return remise;
    }

    public void setRemise(double remise) {
        this.remise = remise;
    }
    
    
}
