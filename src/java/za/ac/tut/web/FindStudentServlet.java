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
public class FindStudentServlet extends HttpServlet {
    @EJB StudentEntityFacadeLocal bl;
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String studentNo=request.getParameter("studentNo");
        
        StudentEntity student = new StudentEntity();
        
        request.setAttribute("studentNo", studentNo);
        if(bl.find(studentNo)==null){
            request.getRequestDispatcher("not_found_student.jsp").forward(request, response);
        }else{
            request.setAttribute("name", bl.find(studentNo).getName());
            request.setAttribute("surname", bl.find(studentNo).getSurname());
            request.getRequestDispatcher("edit_details.jsp").forward(request, response);
        }
    }
}
