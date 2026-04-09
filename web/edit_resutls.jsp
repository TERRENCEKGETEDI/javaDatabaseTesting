<%-- 
    Document   : edit_resutls
    Created on : 05 Apr 2026, 17:33:42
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
            String name = (String)request.getAttribute("name");
            String surname = (String)request.getAttribute("surname");
        %>
        <p>Student with student number "<%=studentNo%>" is updated to <%=name%> <%=surname%></p>
        <p>
            click <a href="index.html">here</a> to go back to the munu
        </p>
    </body>
</html>