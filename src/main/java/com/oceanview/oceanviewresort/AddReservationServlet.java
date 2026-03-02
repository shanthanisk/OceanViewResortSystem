package com.oceanview.oceanviewresort;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet("/AddReservationServlet")
public class AddReservationServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String resNo = request.getParameter("reservation_number");
        String name = request.getParameter("guest_name");
        String address = request.getParameter("address");
        String contact = request.getParameter("contact_number");
        String roomType = request.getParameter("room_type");
        String checkIn = request.getParameter("check_in");
        String checkOut = request.getParameter("check_out");

        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO reservations (reservation_number, guest_name, address, contact_number, room_type, check_in, check_out) VALUES (?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, resNo);
            ps.setString(2, name);
            ps.setString(3, address);
            ps.setString(4, contact);
            ps.setString(5, roomType);
            ps.setString(6, checkIn);
            ps.setString(7, checkOut);

            ps.executeUpdate();

            response.sendRedirect("viewReservation.html");

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}