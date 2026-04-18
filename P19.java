import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;

public class P19 extends HttpServlet {
    public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();
        out.println("<table border='1'><tr><th>Field</th><th>Value</th></tr>");
        out.println("<tr><td>Name</td><td>" + req.getParameter("name") + "</td></tr>");
        out.println("<tr><td>Age</td><td>"  + req.getParameter("age")  + "</td></tr>");
        out.println("</table>");
    }
}
