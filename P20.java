import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;

public class P20 extends HttpServlet {
    public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
        String p1 = req.getParameter("password"), p2 = req.getParameter("confirmPassword");
        res.getWriter().println(p1.equals(p2) ? "Passwords Match!" : "Passwords Do Not Match!");
    }
}
