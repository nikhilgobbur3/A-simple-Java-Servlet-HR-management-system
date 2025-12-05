<%@ page language="java" %>
<%
    String role = (String) session.getAttribute("role");

    if (role == null || !role.equalsIgnoreCase("CANDIDATE")) {
        response.sendRedirect("login.jsp");
        return;
    }
%>

<html>
<body>
<h2>Welcome Candidate</h2>
<a href="LogoutServlet">Logout</a>
<h2>Available Jobs</h2>

<form action="ViewJobsServlet" method="get">
    <button type="submit" 
            style="
                background-color:#4CAF50;
                color:white;
                padding:10px 20px;
                border:none;
                border-radius:5px;
                cursor:pointer;
                font-size:16px;
            ">
        View All Jobs
    </button>
</form>

</body>
</html>
