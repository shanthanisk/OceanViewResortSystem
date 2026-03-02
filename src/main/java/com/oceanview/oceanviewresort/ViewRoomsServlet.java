package com.oceanview.oceanviewresort;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet("/ViewRoomsServlet")
public class ViewRoomsServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<h2>Available Rooms</h2>");
        out.println("<table border='1' style='margin:auto;'>");
        out.println("<tr><th>Room No</th><th>Type</th><th>Price</th></tr>");

        try {
            Connection con = DBConnection.getConnection();
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM rooms");

            while(rs.next()) {
                out.println("<tr>");
                out.println("<td>" + rs.getString("room_number") + "</td>");
                out.println("<td>" + rs.getString("room_type") + "</td>");
                out.println("<td>$" + rs.getDouble("price") + "</td>");
                out.println("</tr>");
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        out.println("</table>");
        out.println("<br><a href='dashboard.html'>Back</a>");
    }
}