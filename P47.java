import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;

public class P47 extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        res.getWriter().println("P47 Annotation Servlet | Name: " + getServletName());
    }
}
