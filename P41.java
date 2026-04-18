import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;

public class P41 extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        res.getWriter().println("P41 Servlet Response");
    }
}
