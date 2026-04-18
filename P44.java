import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;

public class P44 extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        req.getSession(); // triggers sessionCreated
        res.getWriter().println("P44 – Session created. Check server console.");
    }
}
