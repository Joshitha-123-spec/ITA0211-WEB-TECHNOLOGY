import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/EmployeeServlet")
public class EmployeeServlet extends HttpServlet {

    // Show the form (GET request)
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html>");
        out.println("<head><title>Employee Details Form</title></head>");
        out.println("<body>");

        out.println("<h2>Enter Employee Details</h2>");
        out.println("<form method='post' action='EmployeeServlet'>");
        out.println("Employee ID: <input type='text' name='empId'><br><br>");
        out.println("Name: <input type='text' name='empName'><br><br>");
        out.println("Department: <input type='text' name='dept'><br><br>");
        out.println("Salary: <input type='text' name='salary'><br><br>");
        out.println("<input type='submit' value='Submit'>");
        out.println("</form>");

        out.println("</body></html>");
    }

    // Process the form (POST request) and display details
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String empId = request.getParameter("empId");
        String empName = request.getParameter("empName");
        String dept = request.getParameter("dept");
        String salary = request.getParameter("salary");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html>");
        out.println("<head><title>Employee Details</title></head>");
        out.println("<body>");

        out.println("<h2>Employee Details</h2>");
        out.println("<p><b>Employee ID:</b> " + empId + "</p>");
        out.println("<p><b>Name:</b> " + empName + "</p>");
        out.println("<p><b>Department:</b> " + dept + "</p>");
        out.println("<p><b>Salary:</b> " + salary + "</p>");

        out.println("</body></html>");
    }
}
