import jakarta.servlet.*;
import jakarta.servlet.annotation.*;

@WebListener
public class P45Listener implements ServletContextListener {
    public void contextInitialized(ServletContextEvent e) { System.out.println("App STARTED"); }
    public void contextDestroyed(ServletContextEvent e)   { System.out.println("App STOPPED"); }
}
