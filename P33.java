import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;

// Included by P32 to demonstrate forward vs include
public class P33 extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        res.getWriter().println(" | [P33 included]");
        // forward: transfers control, caller output is ignored after forward
        // include: embeds target output into caller's response
    }
}
