<%@ page language="java" %>
<%
    String role = (String) session.getAttribute("role");

    if (role == null || !role.equalsIgnoreCase("HR")) {
        response.sendRedirect("login.jsp");
        return;
    }
%>

<html>
<body>
<h2>Welcome HR</h2>
<a href="LogoutServlet">Logout</a>

<hr>

<button onclick="showForm()">Create New Job</button>

<div id="jobForm" style="display:none; margin-top:20px;">

    <h3>Create New Job</h3>

    <form action="CreateJobServlet" method="post">
        Title: <input type="text" name="title"><br><br>

        Skills (comma separated):
        <input type="text" name="skills"><br><br>

        Experience Required (years):
        <input type="number" name="experience" min="0" oninput="this.value = Math.abs(this.value)" required>
        
        Job Description:<br>
        <textarea name="description" rows="5" cols="40"></textarea><br><br>

        <button type="submit">Save Job</button>
        <button type="button" onclick="hideForm()">Cancel</button>
    </form>

</div>

<script>
function showForm() {
    document.getElementById("jobForm").style.display = "block";
}

function hideForm() {
    document.getElementById("jobForm").style.display = "none";
}
</script>

</body>
</html>
