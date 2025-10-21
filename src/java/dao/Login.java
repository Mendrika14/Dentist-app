/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 *
 * @author Mendrika
 */
public class Login {
    private String id;
    private String email;
    private String password;
    private String role;

    public Login() {
    }

    public Login(String id, String email, String password, String role) {
        this.id = id;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
    public static  Login findUser(String email,String password,Connection con)throws Exception{
        Login log=null;
        PreparedStatement stmt=null;
        try{
            String dona="SELECT *from Login where email like '"+email+"' and password like '"+password+"' ";
            System.out.println(dona);
            stmt=con.prepareStatement(dona);            
            ResultSet fin=stmt.executeQuery();
            int iaa=0;
            while(fin.next()){
                log=new Login(fin.getString(1),fin.getString(2),fin.getString(3),fin.getString(4));
            }
        }
        finally{
            if(con!=null){
             con.close(); 
            }
        }
        return log;
    }
    
}
