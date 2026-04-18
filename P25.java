import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;

public class P25 extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        res.setContentType("text/html");
        String url = res.encodeURL("P25?info=hello");
        res.getWriter().println("<a href='" + url + "'>Click (URL Rewriting)</a>"
                               + "<br>Info: " + req.getParameter("info"));
    }
}
