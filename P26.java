import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;

public class P26 extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException { doPost(req, res); }
    public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
        res.setContentType("text/html");
        String uid = req.getParameter("userId");
        if (uid == null) uid = "USER_" + System.currentTimeMillis();
        PrintWriter out = res.getWriter();
        out.println("<form method='post'><input type='hidden' name='userId' value='" + uid + "'>"
                  + "<input type='submit' value='Next'></form>Tracking: " + uid);
    }
}
