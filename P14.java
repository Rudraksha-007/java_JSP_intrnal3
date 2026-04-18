import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;

public class P14 extends HttpServlet {
    public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
        res.getWriter().println("Gender: " + req.getParameter("gender"));
    }
}
