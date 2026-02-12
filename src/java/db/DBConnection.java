package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

public class DBConnection 
{
    public Statement connection()
    {
        Connection con=null;
        Statement st=null;
        ResultSet rs=null;
        System.out.println("DBConnection class called");
        
        try 
        {
            Class.forName("com.mysql.jdbc.Driver");
            System.out.println("Driver Loaded");
            
            con=DriverManager.getConnection("jdbc:mysql://localhost:3306/chatdb", "root", "root");
            System.out.println("Database Connected");
            st=con.createStatement();
            return st;
        } 
        catch (ClassNotFoundException ex) 
        {
            Logger.getLogger(DBConnection.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        } 
        
        catch (SQLException ex) 
        {
            Logger.getLogger(DBConnection.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }       
    }
    
}
