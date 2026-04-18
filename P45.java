import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;

public class P45 extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        res.getWriter().println("P45 – Context Listener active. Check server console.");
    }
}
