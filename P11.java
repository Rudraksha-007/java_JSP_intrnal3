import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;

public class P11 extends HttpServlet {
    public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
        String u = req.getParameter("username"), p = req.getParameter("password");
        res.getWriter().println("admin".equals(u) && "1234".equals(p) ? "Login Success" : "Login Failed");
    }
}
