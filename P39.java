import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;

public class P39 extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        res.setContentType("application/octet-stream");
        res.setHeader("Content-Disposition", "attachment; filename=sample.txt");
        res.getWriter().println("This is the downloadable file content.");
    }
}
