import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;

public class P27 extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        HttpSession s = req.getSession();
        Integer count = (Integer) s.getAttribute("count");
        s.setAttribute("count", count == null ? 1 : count + 1);
        res.getWriter().println("Visit count: " + s.getAttribute("count"));
    }
}
