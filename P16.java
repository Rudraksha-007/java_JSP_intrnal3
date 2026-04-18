import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;
import java.util.Arrays;

public class P16 extends HttpServlet {
    public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
        String[] langs = req.getParameterValues("language");
        res.getWriter().println("Languages: " + Arrays.toString(langs));
    }
}
