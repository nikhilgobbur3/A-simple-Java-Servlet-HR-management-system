package com.project.test;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.project.util.*;
@WebServlet("/TestDbServlet")
public class TestDbServlet extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		resp.setContentType("text/html");
		PrintWriter writer = resp.getWriter();
		Connection con = DBConnection.getConnection();
		if(con!=null) {
			writer.println("DB Succesfully");
		}
		else {
			writer.println("not");
		}
	}
}