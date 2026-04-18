import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;

public class P32 extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        res.getWriter().println("P32 says hello | msg: " + req.getAttribute("msg"));
        req.getRequestDispatcher("/P33").include(req, res);
    }
}
