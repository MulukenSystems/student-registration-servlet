package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Student;
import dao.StudentDAO;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private StudentDAO studentDAO;
    
    @Override
    public void init() {
        studentDAO = new StudentDAO();
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Get form parameters
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String yearStr = request.getParameter("year");
        
        // Basic validation
        if (name == null || name.trim().isEmpty() || 
            email == null || email.trim().isEmpty() || 
            yearStr == null || yearStr.trim().isEmpty()) {
            
            response.sendRedirect("register.html?error=All fields are required");
            return;
        }
        
        try {
            int year = Integer.parseInt(yearStr);
            
            // Create student object
            Student student = new Student(name, email, year);
            
            // Insert into database
            boolean success = studentDAO.insertStudent(student);
            
            if (success) {
                response.sendRedirect("show_all");
            } else {
                response.sendRedirect("register.html?error=Registration failed (email might already exist)");
            }
            
        } catch (NumberFormatException e) {
            response.sendRedirect("register.html?error=Year must be a number");
        }
    }
}