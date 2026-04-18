import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;

@MultipartConfig
public class P40 extends HttpServlet {
    public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
        Part f = req.getPart("file");
        res.getWriter().println("Uploaded: " + f.getSubmittedFileName()
                              + " | Size: " + f.getSize() + " bytes");
    }
}
