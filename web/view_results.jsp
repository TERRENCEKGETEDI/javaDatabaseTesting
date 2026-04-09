<%-- 
    Document   : view_results
    Created on : 05 Apr 2026, 16:47:28
    Author     : terre
--%>

<%@page import="java.util.List"%>
<%@page import="za.ac.tut.entity.StudentEntity"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <%
            List<StudentEntity> students = (List<StudentEntity>)request.getAttribute("students");
        %>
        
        <table border="0">
            <thead>
                <tr>
                    <th>Number</th>
                    <th>Name</th>
                    <th>Surname</th>
                </tr>
            </thead>
            <tbody>

            <%
                for (int i = 0; i < students.size(); i++) {
                    StudentEntity student =students.get(i);
                    String name=student.getName();
                    String surname=student.getSurname();
            %>
                <tr>
                    <td><%=i+1%></td>
                    <td><%=name%></td>
                    <td><%=surname%></td>
                </tr>
            <%
                }
            %>
            </tbody>
        </table>
            <p>
                click <a href="index.html">here</a> to go back to the menu
            </p>
    </body>
</html>
