package com.project.auth;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.project.util.DBConnection;

@WebServlet("/CreateJobServlet")
public class CreateJobServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        String title = req.getParameter("title");
        String skills = req.getParameter("skills");
        String description = req.getParameter("description");
        String expStr = req.getParameter("experience");

        int experience = 0;
        try {
            experience = Integer.parseInt(expStr);
        } catch (Exception e) {
            experience = 0;
        }

        if (experience < 0) {
            out.println("<h3>Experience cannot be negative!</h3>");
            out.println("<a href='hr-dashboard.jsp'>Go Back</a>");
            return;
        }

        HttpSession session = req.getSession(false);
        Integer postedBy = (session != null) ? (Integer) session.getAttribute("userId") : null;

        if (postedBy == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO jobs (title, skills, experience, description, posted_by) "
                       + "VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, title);
            ps.setString(2, skills);
            ps.setInt(3, experience);
            ps.setString(4, description);
            ps.setInt(5, postedBy);

            ps.executeUpdate();

            resp.sendRedirect("hr-dashboard.jsp");

        } catch (Exception e) {
            out.println("<h3>Server Error</h3>");
            out.println("<a href='hr-dashboard.jsp'>Go Back</a>");
            e.printStackTrace();
        }
    }
}
