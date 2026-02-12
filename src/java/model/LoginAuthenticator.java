package model;

import db.DBConnection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.logging.Level;
import java.util.logging.Logger;

public class LoginAuthenticator 
{
    public boolean isLogin(String username, String password) throws SQLException
    {
        DBConnection db=new DBConnection();
        Statement st=db.connection();
        String tablePassword = null;
        if(st!=null)
        {
            ResultSet rs=null;
            String query="SELECT password FROM user_info WHERE name='"+username+"'"; 
            try {
                rs=st.executeQuery(query);
                if(rs.next())
                {
                    tablePassword=rs.getString(1);
                }
            } 
            catch (SQLException ex) 
            {
                Logger.getLogger(LoginAuthenticator.class.getName()).log(Level.SEVERE, null, ex);
            }            
        }
        if(username!=null && password!=null && password.equals(tablePassword))
            {
                Timestamp ts = new Timestamp(System.currentTimeMillis());
                String query="INSERT INTO login_info VALUES ('"+username.toUpperCase()+"','"+ts+"')";
                int i=st.executeUpdate(query);
                System.out.println("Query ran");
                return true;
            }
            return false;
    }
    
}
