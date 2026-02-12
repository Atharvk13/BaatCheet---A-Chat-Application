package controller;

import db.DBConnection;
import java.io.IOException;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class InsertMessage extends HttpServlet {

    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.sendRedirect("Home.html");
    }

    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        String username=null;
        Timestamp ts = new Timestamp(System.currentTimeMillis());

        if (session == null || session.getAttribute("username") == null) {
            response.sendRedirect("Login.jsp?error=sessionExpired"); 
        }
        username = (String) session.getAttribute("username");
        System.out.println("Inside InsertMessage servlet");
        String message = request.getParameter("message");
        message = message.replace("'", "");
        String query=null;
        try
        {
            DBConnection db = new DBConnection();
            Statement st = db.connection();
            if(username!=null)
            {
                query = "INSERT INTO chat_info VALUES('"+username+"','"+message+"','"+ts+"')";
            }
            int i=st.executeUpdate(query);
            if(i>0)
            {
                response.sendRedirect("ChatPage.jsp");
            }
        }
        catch(SQLException e)
        {
            System.out.println("Exception :"+e);
        }
    }
}
