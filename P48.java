import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;

public class P48 extends HttpServlet {
    @Override
    public void init() { System.out.println("P48 loaded at startup!"); }

    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        res.getWriter().println("P48 – Loaded on startup (check console for init log).");
    }
}
