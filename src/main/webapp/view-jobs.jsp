<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*, com.project.auth.Job" %>

<html>
<head>
    <title>Available Jobs</title>
    <style>
        body { font-family: Arial; margin: 20px; }
        h2 { color: #333; }
        
        table {
            width: 90%;
            border-collapse: collapse;
            margin-top: 20px;
        }
        
        th, td {
            border: 1px solid #999;
            padding: 10px;
            text-align: left;
        }
        
        th {
            background-color: #4CAF50;
            color: white;
        }

        .btn-back {
            display: inline-block;
            margin-bottom: 20px;
            padding: 10px 15px;
            background: #2196F3;
            color: white;
            text-decoration: none;
            border-radius: 5px;
        }

        .btn-back:hover {
            background: #0b7dda;
        }
    </style>
</head>

<body>

<h2>Available Jobs</h2>

<a href="candidate-dashboard.jsp" class="btn-back">Back to Dashboard</a>

<%
    List<Job> jobs = (List<Job>) request.getAttribute("jobs");
%>

<table>
    <tr>
        <th>ID</th>
        <th>Title</th>
        <th>Skills</th>
        <th>Experience</th>
        <th>Description</th>
    </tr>

    <%
        if (jobs != null && !jobs.isEmpty()) {
            for (Job job : jobs) {
    %>
                <tr>
                    <td><%= job.getId() %></td>
                    <td><%= job.getTitle() %></td>
                    <td><%= job.getSkills() %></td>
                    <td><%= job.getExperience() %> years</td>
                    <td><%= job.getDescription() %></td>
                </tr>
    <%
            }
        } else {
    %>
            <tr>
                <td colspan="5" style="text-align:center; color:red;">No jobs posted yet.</td>
            </tr>
    <%
        }
    %>
</table>

</body>
</html>
