import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;

public class P6 extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        res.setContentType("text/html");
        res.getWriter().println("<h1>Hello from Servlet</h1><p>Simple HTML Response</p>");
    }
}
