/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package dao;

import exception.EmployerException;
import gestionsynthaxe.Convertisseur;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Mendrika
 */
public class Employer {
    private String id;
    private String nom;
    private String prenom;
    private String sexe;
    private LocalDate date_de_naissance;
    private String niveau_etude;
    private String[] specialité;
    private LocalDate debut;

    public Employer() {
    }

    public Employer(String id, String nom, String prenom, String date_de_naissance,String debut,String sexe, String niveau_etude) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.sexe = sexe;
        this.date_de_naissance = Convertisseur.get_date(date_de_naissance);
        this.niveau_etude = niveau_etude;
        this.debut = Convertisseur.get_date(debut);
    }



    public String getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public LocalDate getDate_de_naissance() {
        return date_de_naissance;
    }

    public void setDate_de_naissance(LocalDate date_de_naissance)throws Exception {
    Period difference = Period.between(date_de_naissance, LocalDate.now());
    int years = difference.getYears();
        if(date_de_naissance.isBefore(LocalDate.now()) || years>=18){
            this.date_de_naissance = date_de_naissance;
        }
        else{
            throw new EmployerException("Date de naissance invalide");
        }
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getSexe() {
        return sexe;
    }

    public void setSexe(String sexe) {
        this.sexe = sexe;
    }

    public String getNiveau_etude() {
        return niveau_etude;
    }

    public void setNiveau_etude(String niveau_etude) {
        this.niveau_etude = niveau_etude;
    }

    public String[] getSpecialité() {
        return specialité;
    }

    public void setSpecialité(Object[] specialité) {
        this.specialité =new String[specialité.length];
        for(int i=0;i<specialité.length;i++){
            this.specialité[i]=specialité[i].toString();
        }
    }
    public void setSpecialité(String[] specialité) {
        this.specialité = specialité;
    }
    public void save(Connection con)throws Exception{
        PreparedStatement stmt=null;
        try{
            String inserer="";
            String don="Insert into Employer(Nom,Prenom,date_de_naissance,idniveauetude,idsexe,debut) values('"+this.getNom()+"','"+this.getPrenom()+"','"+this.getDate_de_naissance()+"',"+this.getNiveau_etude()+","+this.getSexe()+",'"+LocalDate.now()+"')";
            System.out.println(don);
            stmt=con.prepareStatement(don);
            stmt.executeUpdate();
            int seq=Convertisseur.get_current_sequence("employer", con);
            String[] tab=this.getSpecialité();
            for(int i=0;i<tab.length;i++){                
                don="Insert into SpecialiteEmployer values("+tab[i]+","+seq+")";
                stmt=con.prepareStatement(don);
                stmt.executeUpdate();
            }
        }
        finally{
            if(stmt!=null){
             stmt.close();            
            }
        }
    }
    public static List<Employer> get_list_employer(Connection con)throws Exception{
        LocalDate liste=null;
        PreparedStatement stmt=null;
        ResultSet fin=null;
        List<Employer> list=new ArrayList<>();
        try{
            String dona="SELECT *from v_employer order by id";
            stmt=con.prepareStatement(dona);            
             fin=stmt.executeQuery();
            int iaa=1;
            List<String> taba=new ArrayList<>();
            Employer emp=null;
            while(fin.next()){
                if(fin.getInt(1)!=iaa){
                    emp.setSpecialité(taba.toArray());
                    list.add(emp);
                    taba=new ArrayList<>();                
                }                
                taba.add(fin.getString(8));
                iaa=fin.getInt(1);
                emp=new Employer(fin.getString(1),fin.getString(2),fin.getString(3),fin.getString(4),fin.getString(5),fin.getString(6),fin.getString(7));
            }
            emp.setSpecialité(taba.toArray());
            list.add(emp);                        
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
    public  Employer findById(Connection con)throws Exception{
        Employer log=null;
        PreparedStatement stmt=null;
        try{
            String dona="SELECT *from v_employer where id="+this.getId();
            stmt=con.prepareStatement(dona);            
            ResultSet fin=stmt.executeQuery();
            int iaa=0;
            List list=new ArrayList<>();
            while(fin.next()){
                list.add(fin.getString(1));
                log=new Employer(fin.getString(1),fin.getString(2),fin.getString(3),fin.getString(4),(fin.getString(5)),fin.getString(6),fin.getString(7));
            }
        }
        finally{
            if(con!=null){
             con.close(); 
            }
        }
        return log;
    }
    public void delete(Connection con)throws Exception{
        PreparedStatement stmt=null;
        try{
            String don="delete from Employer where id= "+this.id;            
            stmt=con.prepareStatement(don);
            System.out.println(don);
            stmt.executeUpdate();
        }
        finally{
             con.close();            
        }
    }
}
