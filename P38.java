import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;

public class P38 extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        try {
            int x = 10 / 0;
        } catch (ArithmeticException e) {
            res.getWriter().println("Error caught: " + e.getMessage());
        }
    }
}
