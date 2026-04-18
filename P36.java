import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;

public class P36 extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        res.getWriter().println("P36 received chain: " + req.getAttribute("chain"));
    }
}
