import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;

// P35 chains to P36
public class P35 extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        req.setAttribute("chain", "P35→P36");
        req.getRequestDispatcher("/P36").forward(req, res);
    }
}
