<%-- 
    Document   : add_results
    Created on : 01 Apr 2026, 22:19:28
    Author     : terre
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1>Results</h1>
        <%
            String name = (String)request.getAttribute("name");
            String surname = (String)request.getAttribute("surname");
        %>
        <p>Student <%=name%> <%=surname%> was added successfully</p>
        
        <p>
            main page <a href="index.html">click here</a>
        </p>
    </body>
</html>
