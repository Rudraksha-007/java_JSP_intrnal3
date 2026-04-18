import jakarta.servlet.*;
import jakarta.servlet.annotation.*;
import java.io.*;
import java.util.Date;

@WebFilter("/P43")
public class P43Filter implements Filter {
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {
        System.out.println("[LOG] " + req.getRemoteAddr() + " at " + new Date());
        chain.doFilter(req, res);
    }
}
