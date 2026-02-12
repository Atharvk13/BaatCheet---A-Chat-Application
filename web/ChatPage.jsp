<%-- 
    Document   : ChatPage
    Created on : 10 Feb, 2026, 9:01:44 PM
    Author     : kanun
--%>

<%@page import="java.sql.SQLException"%>
<%@page import="java.sql.ResultSet"%>
<%@page import="java.sql.Statement"%>
<%@page import="db.DBConnection"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>BaatCheet</title>
        <link rel="stylesheet" href="ChatCSS.css">
    </head>
    <body>
        <%
            String username = (String) session.getAttribute("username");
        %>

        <div class="chatWindow">

            <!-- Title -->
            <div class="chatHeader">
                <h1>BaatCheet</h1>
                <h3>Hello <%=username%></h3>
            </div>
            <!-- Chat Area -->
            <div class="chatBody">
                <%
                    try {
                        DBConnection db = new DBConnection();
                        Statement st = db.connection();
                        String query = "SELECT username, message FROM chat_info";
                        ResultSet rs = st.executeQuery(query);
                        while (rs.next()) {
                            if (username.equals(rs.getString(1))) {
                %>
                <div class="senders-div">
                    <p>
                        <%=rs.getString(1) + "...\t"%>
                        <br>
                        <%=rs.getString(2)%>
                    </p>
                </div>
                <%
                } else {
                %>
                <div class="receivers-div">
                    <p>
                        <%=rs.getString(1) + "...\t"%>
                        <br>
                        <%=rs.getString(2)%>
                    </p>
                </div>
                <%
                            }
                        }
                    } catch (SQLException e) {
                        System.out.println("Exception:" + e);
                    }
                %>
            </div>
            <!-- Input Area -->
            <div class="chatFooter">
                <form action="InsertMessage" method="post">
                    <input type="text" placeholder="Type a message..." name="message" class="chatInput">
                    <button type="submit" class="sendBtn">Send</button>
                </form>
            </div>

    </div>
</body>

</html>
