import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;
import java.util.Arrays;

public class P13 extends HttpServlet {
    public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
        String[] h = req.getParameterValues("hobby");
        res.getWriter().println("Hobbies: " + (h != null ? Arrays.toString(h) : "None selected"));
    }
}
