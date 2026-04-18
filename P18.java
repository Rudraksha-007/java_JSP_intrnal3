import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;

public class P18 extends HttpServlet {
    public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
        String name = req.getParameter("name");
        res.getWriter().println((name == null || name.trim().isEmpty())
                ? "Error: Name is empty!" : "Valid Name: " + name);
    }
}
