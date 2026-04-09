<%-- 
    Document   : edit_details
    Created on : 05 Apr 2026, 17:23:50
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
            String studentNo =(String) request.getAttribute("studentNo");
            String name =(String)request.getAttribute("name");
            String surname = (String)request.getAttribute("surname");
        %>
        <form action="EditDetailsServlet" method="post">
            <table border="0">
                <tbody>
                    <tr>
                        <td>Student Number</td>
                        <td><input type="text" name="studentNo" value="<%=studentNo%>" readonly=""></td>
                    </tr>
                    <tr>
                        <td>Name </td>
                        <td><input type="text" name="name" value="<%=name%>"></td>
                    </tr>
                    <tr>
                        <td>Surname</td>
                        <td><input type="text" name="surname" value="<%=surname%>"></td>
                    </tr>
                    <tr>
                        <td></td>
                        <td><input type="submit"></td>
                    </tr>
                </tbody>
            </table>

        </form>
    </body>
</html>
