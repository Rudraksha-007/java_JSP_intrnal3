import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;

public class P10 extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        PrintWriter out = res.getWriter();
        out.println("Server Name : " + req.getServerName());
        out.println("Server Port : " + req.getServerPort());
        out.println("Server Info : " + getServletContext().getServerInfo());
    }
}
