import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebListener
public class P44Listener implements HttpSessionListener {
    public void sessionCreated(HttpSessionEvent e)   { System.out.println("Session CREATED:   " + e.getSession().getId()); }
    public void sessionDestroyed(HttpSessionEvent e) { System.out.println("Session DESTROYED: " + e.getSession().getId()); }
}
