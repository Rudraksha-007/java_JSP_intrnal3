import jakarta.servlet.*;
import jakarta.servlet.annotation.*;
import java.io.*;

@WebFilter("/P41")
public class P41Filter implements Filter {
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {
        res.getWriter().print("[Filter Applied] ");
        chain.doFilter(req, res);
    }
}
