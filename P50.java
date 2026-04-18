import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;

// MVC Controller – pairs with Student.java (model) and p50view.jsp (view)
public class P50 extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        res.setContentType("text/html");
        res.getWriter().println("<form method='post'>"
            + "Name:<input name='name'> Age:<input name='age'>"
            + "<input type='submit' value='Submit'></form>");
    }
    public void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        Student s = new Student(req.getParameter("name"),
                                Integer.parseInt(req.getParameter("age")));
        req.setAttribute("student", s);
        req.getRequestDispatcher("/p50view.jsp").forward(req, res);
    }
}
