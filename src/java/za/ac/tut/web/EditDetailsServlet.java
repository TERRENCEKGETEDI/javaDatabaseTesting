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
public class EditDetailsServlet extends HttpServlet {
    @EJB StudentEntityFacadeLocal bl;
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String studentNo=request.getParameter("studentNo");
        String name=request.getParameter("name");
        String surname=request.getParameter("surname");
        
        StudentEntity student=new StudentEntity(studentNo, name, surname, bl.find(studentNo).getGender());
        
        bl.edit(student);
        
        request.setAttribute("studentNo", studentNo);
        request.setAttribute("name", name);
        request.setAttribute("surname", surname);
        
        request.getRequestDispatcher("edit_resutls.jsp").forward(request, response);
    }
}
