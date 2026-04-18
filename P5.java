import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;

// Call as /P5?name=Alice&age=20
public class P5 extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        res.getWriter().println("Query String: " + req.getQueryString());
    }
}
