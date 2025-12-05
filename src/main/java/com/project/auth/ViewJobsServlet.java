package com.project.auth;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.project.util.DBConnection;
import com.project.auth.Job;

@WebServlet("/ViewJobsServlet")
public class ViewJobsServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM jobs ORDER BY id DESC";
            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            // Create list to hold job objects
            ArrayList<Job> jobList = new ArrayList<>();

            while (rs.next()) {
                Job job = new Job();
                job.setId(rs.getInt("id"));
                job.setTitle(rs.getString("title"));
                job.setSkills(rs.getString("skills"));
                job.setExperience(rs.getInt("experience"));
                job.setDescription(rs.getString("description"));

                jobList.add(job);
            }

            // Push data into request scope
            req.setAttribute("jobs", jobList);

            // Send to JSP
            req.getRequestDispatcher("view-jobs.jsp").forward(req, resp);

        } catch (Exception e) {
            e.printStackTrace();
            resp.getWriter().println("Server Error: " + e.getMessage());
        }
    }
}
