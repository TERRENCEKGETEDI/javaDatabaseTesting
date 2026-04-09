/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package za.ac.tut.web;

import java.io.IOException;
import java.io.PrintWriter;
import javax.ejb.EJB;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import za.ac.tut.entity.StudentEntity;
import za.ac.tut.web.bl.StudentEntityFacadeLocal;

/**
 *
 * @author terre
 */
public class RemoveStudentServlet extends HttpServlet {
    @EJB StudentEntityFacadeLocal bl;
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String studentNo= request.getParameter("studentNo");
        StudentEntity student = new StudentEntity();
        
        String results;
        if(bl.find(studentNo)==null){
            results=studentNo+" was not found";
        }else{
            student.setId(studentNo);
            bl.remove(student);
            results=studentNo+" was removed successfully";
        }
        request.setAttribute("results", results);
        
        request.getRequestDispatcher("remove_results.jsp").forward(request, response);
    }
}
