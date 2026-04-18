import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;

public class P34 extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        res.sendRedirect("https://www.google.com");
    }
}
