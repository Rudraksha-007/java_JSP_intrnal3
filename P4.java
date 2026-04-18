import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;

public class P4 extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        res.getWriter().println("User-Agent: " + req.getHeader("User-Agent"));
    }
}
