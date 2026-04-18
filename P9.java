import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;

public class P9 extends HttpServlet {
    public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
        res.getWriter().println("Name: " + req.getParameter("name")
                              + " | Age: " + req.getParameter("age"));
    }
}
