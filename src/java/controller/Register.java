
package controller;

import db.DBConnection;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Register extends HttpServlet 
{
    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
    {
        response.sendRedirect("Register.html");
    }

    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
    {
        String username=request.getParameter("username");
        String password=request.getParameter("password");
        String mobile=request.getParameter("mobile");
        
        DBConnection db=new DBConnection();
        Statement st=db.connection();
        
        String query="INSERT INTO user_info VALUES ('"+username+"','"+mobile+"','"+password+"')";
        try 
        {
            int i=st.executeUpdate(query);
            if(i>0)
            {
                response.sendRedirect("Login.html");
            }
        } 
        catch (SQLException ex) 
        {
            Logger.getLogger(Register.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        
        
    }
    

}
