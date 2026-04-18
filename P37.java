import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;

public class P37 extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        req.setAttribute("key", "HelloAttribute");
        res.getWriter().println("Set key=HelloAttribute | Get: " + req.getAttribute("key"));
    }
}
