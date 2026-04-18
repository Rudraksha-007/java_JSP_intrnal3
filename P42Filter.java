import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;

@WebFilter("/P42")
public class P42Filter implements Filter {
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {
        HttpSession s = ((HttpServletRequest) req).getSession(false);
        if (s != null && s.getAttribute("loggedIn") != null) chain.doFilter(req, res);
        else res.getWriter().println("Access Denied! Please login first.");
    }
}
