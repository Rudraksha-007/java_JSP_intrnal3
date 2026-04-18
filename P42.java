import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;

public class P42 extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        res.getWriter().println("P42 Protected Resource");
    }
}
