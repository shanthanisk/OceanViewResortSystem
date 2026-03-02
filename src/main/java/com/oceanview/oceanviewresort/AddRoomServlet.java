package com.oceanview.oceanviewresort;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet("/AddRoomServlet")
public class AddRoomServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String roomNumber = request.getParameter("room_number");
        String roomType = request.getParameter("room_type");
        String price = request.getParameter("price");

        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO rooms (room_number, room_type, price) VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, roomNumber);
            ps.setString(2, roomType);
            ps.setDouble(3, Double.parseDouble(price));

            ps.executeUpdate();

            response.sendRedirect("ViewRoomsServlet");

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}