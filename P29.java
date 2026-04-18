import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;

public class P29 extends HttpServlet {
    public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
        HttpSession s = req.getSession();
        s.setAttribute("name",  req.getParameter("name"));
        s.setAttribute("email", req.getParameter("email"));
        res.getWriter().println("Stored – Name: " + s.getAttribute("name")
                              + " | Email: " + s.getAttribute("email"));
    }
}
