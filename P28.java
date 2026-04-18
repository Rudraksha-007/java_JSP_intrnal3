import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;

public class P28 extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        HttpSession s = req.getSession();
        s.setMaxInactiveInterval(30); // 30 seconds
        res.getWriter().println("Session timeout = 30s | ID: " + s.getId());
    }
}
