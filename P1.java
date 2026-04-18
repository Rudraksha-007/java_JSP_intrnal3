import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;

public class P1 extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        res.getWriter().println("Hello World");
    }
}
