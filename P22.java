import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;

// POST param: action=login|logout
public class P22 extends HttpServlet {
    public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
        String action = req.getParameter("action");
        HttpSession s  = req.getSession();
        if ("login".equals(action)) {
            s.setAttribute("loggedIn", true);
            res.getWriter().println("Logged In | Session: " + s.getId());
        } else {
            s.invalidate();
            res.getWriter().println("Logged Out.");
        }
    }
}
