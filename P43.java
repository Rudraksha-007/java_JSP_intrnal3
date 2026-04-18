import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;

public class P43 extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        res.getWriter().println("P43 – Check server console for log entry.");
    }
}
