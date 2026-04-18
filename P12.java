import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;

public class P12 extends HttpServlet {
    public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
        PrintWriter out = res.getWriter();
        out.println("Name  : " + req.getParameter("name"));
        out.println("Email : " + req.getParameter("email"));
        out.println("Phone : " + req.getParameter("phone"));
        out.println("Registration Successful!");
    }
}
