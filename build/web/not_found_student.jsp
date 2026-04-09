<%-- 
    Document   : not_found_student
    Created on : 05 Apr 2026, 17:37:15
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
        <h1>Hello World!</h1>
        <%
            String studentNo = (String)request.getAttribute("studentNo");
        %>
        <p>Student number <%=studentNo%> was not found</p>
        <p>click <a href="edit_student.html">here</a> to enter a different student number</p>
        <p>click <a href="index.html">here</a> to go back to the menu</p>
    </body>
</html>
