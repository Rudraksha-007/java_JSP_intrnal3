import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;

public class P8 extends HttpServlet {
    public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
        res.getWriter().println("doPost() called | Method: " + req.getMethod());
    }
}
