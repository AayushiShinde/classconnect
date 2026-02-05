package com.classconnect.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.classconnect.util.DBConnection;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String prn = request.getParameter("prn");
        
        
        System.out.println("👉 FORM DATA RECEIVED:");
        System.out.println(name + " | " + email + " | " + prn);

        
        try {
            Connection con = DBConnection.getConnection();

            // SAFE INSERT that matches your relationships
            String sql = 
            "INSERT INTO student_t(name, email, password, prn, role_id, program_id) "
          + "VALUES(?,?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, password);
            ps.setString(4, prn);
            ps.setInt(5, 1);   // 1 = Student (from role table)
            ps.setInt(6, 1);   // 1 = BCA (from program table)

            ps.executeUpdate();

            response.sendRedirect("login.jsp");

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("<h3 style='color:red;'>ERROR:</h3>");
            response.getWriter().println(e.getMessage());
        }

    }
}
