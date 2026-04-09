<%-- 
    Document   : remove_results
    Created on : 05 Apr 2026, 17:07:44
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
        <%
            String results=(String)request.getAttribute("results");
        %>
        <p><%=results%></p>
        <p>
            click <a href="index.html">here</a> to go back to the menu
        </p>
    </body>
</html>
