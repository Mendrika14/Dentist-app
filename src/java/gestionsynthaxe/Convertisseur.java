/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package gestionsynthaxe;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.Month;

/**
 *
 * @author Mendrika
 */
public class Convertisseur {
    public static LocalDate get_date(String date){
        String[] tab=date.split("-");
        return LocalDate.of(Integer.parseInt(tab[0]),Integer.parseInt(tab[1]) ,Integer.parseInt(tab[2]) );
    }
    public static int get_current_sequence(String table,Connection con) throws SQLException{
        int iaa=0;
        PreparedStatement stmt=null;
        try{
            String dona="SELECT last_value from "+table+"_id_seq";
            System.out.println(dona+"   nnn");
            stmt=con.prepareStatement(dona);            
            ResultSet fin=stmt.executeQuery();
            while(fin.next()){
                iaa=fin.getInt(1);
            }
        }
        finally{
             stmt.close();            
        }
        return iaa;
    }
}
