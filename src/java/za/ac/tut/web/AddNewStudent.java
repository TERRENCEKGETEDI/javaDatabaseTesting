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
public class AddNewStudent extends HttpServlet {
    @EJB StudentEntityFacadeLocal bl;
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String studentNum=request.getParameter("studentNum");
        String name=request.getParameter("name");
        String surname=request.getParameter("surname");
        String gender=request.getParameter("gender");
        StudentEntity student = new StudentEntity(studentNum, name, surname, gender);
        bl.create(student);
        
        request.setAttribute("name", name);
        request.setAttribute("surname", surname);
        request.getRequestDispatcher("add_results.jsp").forward(request, response);
    }
}
