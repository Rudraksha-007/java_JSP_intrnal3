import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;

public class P30 extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        HttpSession s = req.getSession(false);
        if (s != null) { s.invalidate(); res.getWriter().println("Session Invalidated."); }
        else res.getWriter().println("No active session.");
    }
}
