import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;

public class P24 extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        Cookie c = new Cookie("sessionUser", "Bob");
        c.setMaxAge(3600);
        res.addCookie(c);
        res.getWriter().println("Cookie set. Refresh to track.");
    }
}
