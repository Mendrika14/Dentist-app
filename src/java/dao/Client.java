/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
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
public class Client {
    private int id;
    private String nom;
    private String prenom;
    private Sexe sexe;
    private Societe societe;
    private LocalDate date;

    public Client() {
    }

    public Client(int id, String nom, String prenom, Sexe sexe, Societe societe,String date) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.sexe = sexe;
        this.societe = societe;
        this.date = Convertisseur.get_date(date);
    }

    public int getId() {
        return id;
    }
    public int getAge(){
        return date.until(LocalDate.now()).getYears();
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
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

    public Sexe getSexe() {
        return sexe;
    }

    public void setSexe(Sexe sexe) {
        this.sexe = sexe;
    }

    public Societe getSociete() {
        return societe;
    }

    public void setSociete(Societe societe) {
        this.societe = societe;
    }
    public static List<Client> get_client(Connection con)throws Exception{
        List<Client> liste=null;
        PreparedStatement stmt=null;
        try{
            String dona="SELECT *from v_client order by id";
            stmt=con.prepareStatement(dona);            
            ResultSet fin=stmt.executeQuery();
            liste=new ArrayList<>();
            int iaa=0;
            while(fin.next()){
                liste.add(new Client(fin.getInt(1),fin.getString(2),fin.getString(3),new Sexe(fin.getInt(4),fin.getString(5)),new Societe(fin.getInt(6),fin.getString(7)),fin.getString(8)));
            }
        }
        finally{
            if(con!=null){
             con.close(); 
            }
        }
        return liste;
    }
        public static List<Client> get_client_list(Connection con,String id)throws Exception{
        List<Client> liste=new ArrayList<>();
        PreparedStatement stmt=null;
        try{
            String dona="SELECT *from v_facture_traitement where idclient="+id;
            stmt=con.prepareStatement(dona);            
            ResultSet fin=stmt.executeQuery();
            int iaa=0;
            while(fin.next()){                
                Client listea=new Client();
                listea.setId(fin.getInt("idclient"));
                listea.setDate(fin.getDate("date").toLocalDate());
                liste.add(listea);
            }
        }
        finally{
            if(con!=null){
             con.close(); 
            }
        }
        return liste;
    }
    public static Client find_ById(Connection con,String id)throws Exception{
        Client liste=null;
        PreparedStatement stmt=null;
        try{
            String dona="SELECT *from Client where id="+id;
            stmt=con.prepareStatement(dona);            
            ResultSet fin=stmt.executeQuery();
            int iaa=0;
            while(fin.next()){
                liste=new Client();
                liste.setId(Integer.parseInt(id));
                liste.setPrenom(fin.getString("prenom"));
                liste.setNom(fin.getString("nom"));
                liste.setDate(fin.getDate("date_de_naissance").toLocalDate());
            }
        }
        finally{
            if(stmt!=null){
             stmt.close(); 
            }
        }
        return liste;
    }
    public static double get_total_payer(Connection con,int idClient)throws Exception{
        LocalDate liste=null;
        PreparedStatement stmt=null;
        ResultSet fin=null;
        List<Materiel> list=Service.get_Materiel_by_Client(con, idClient);
//        List<Service> lista=Service.get_service_by_Client(con, idClient);
        double ben=0;
        for(int i=0;i<list.size();i++){
            ben+=list.get(i).getMontant()*list.get(i).getQuantite();
        }
//        for(int i=0;i<lista.size();i++){
//            ben+=list.get(i).getMontant()*list.get(i).getQuantite();
//        }
        return ben;
    }
    public static double get_deja_payer(Connection con,int idClient)throws Exception{
        LocalDate liste=null;
        PreparedStatement stmt=null;
        ResultSet fin=null;
        List<Materiel> list=new ArrayList<>();
        double ben=0;
        try{
            String dona="SELECT * from paye where idClient="+idClient;
            stmt=con.prepareStatement(dona);            
             fin=stmt.executeQuery();
            while(fin.next()){
                ben+=fin.getDouble("montant");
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

        return ben;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }
    
}
