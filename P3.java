import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;

public class P3 extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        res.getWriter().println("Client IP: " + req.getRemoteAddr());
    }
}
