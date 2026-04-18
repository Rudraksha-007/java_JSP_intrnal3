import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;

public class P46 extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        ServletContext ctx = getServletContext();
        ctx.setAttribute("appName", "MyApp");
        PrintWriter out = res.getWriter();
        out.println("App Name : " + ctx.getAttribute("appName"));
        out.println("Server   : " + ctx.getServerInfo());
    }
}
