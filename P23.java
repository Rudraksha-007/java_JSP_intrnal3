import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;

public class P23 extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        res.addCookie(new Cookie("username", "Alice"));
        PrintWriter out = res.getWriter();
        Cookie[] cookies = req.getCookies();
        if (cookies != null) for (Cookie c : cookies) out.println(c.getName() + "=" + c.getValue());
        else out.println("Cookie set – refresh to read it.");
    }
}
