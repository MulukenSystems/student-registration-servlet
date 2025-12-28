package controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Student;
import dao.StudentDAO;

@WebServlet("/show_all")
public class ShowAllStudentsServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private StudentDAO studentDAO;
    
    @Override
    public void init() {
        studentDAO = new StudentDAO();
    }
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Get all students from database
        List<Student> students = studentDAO.getAllStudents();
        
        // Set response content type
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        // Generate HTML
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Registered Students</title>");
        out.println("<style>");
        out.println("body { font-family: Arial, sans-serif; margin: 40px; }");
        out.println("h1 { color: #333; }");
        out.println("table { border-collapse: collapse; width: 80%; margin-top: 20px; }");
        out.println("th, td { border: 1px solid #ddd; padding: 12px; text-align: left; }");
        out.println("th { background-color: #4CAF50; color: white; }");
        out.println("tr:nth-child(even) { background-color: #f2f2f2; }");
        out.println("a { display: inline-block; margin-top: 20px; padding: 10px 15px; ");
        out.println("background-color: #4CAF50; color: white; text-decoration: none; }");
        out.println("a:hover { background-color: #45a049; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<h1>Registered Students</h1>");
        
        if (students.isEmpty()) {
            out.println("<p>No students registered yet.</p>");
        } else {
            out.println("<table>");
            out.println("<tr><th>Name</th><th>Email</th><th>Year</th></tr>");
            
            for (Student student : students) {
                out.println("<tr>");
                out.println("<td>" + student.getName() + "</td>");
                out.println("<td>" + student.getEmail() + "</td>");
                out.println("<td>" + student.getYear() + "</td>");
                out.println("</tr>");
            }
            
            out.println("</table>");
        }
        
        out.println("<a href='register.html'>Register New Student</a>");
        out.println("</body>");
        out.println("</html>");
    }
}
