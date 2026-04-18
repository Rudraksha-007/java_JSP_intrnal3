import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;

public class P21 extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        HttpSession s = req.getSession();
        s.setAttribute("user", "JohnDoe");
        res.getWriter().println("Session ID: " + s.getId()
                              + " | User: " + s.getAttribute("user"));
    }
}
