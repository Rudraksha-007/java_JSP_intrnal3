import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;
import java.sql.*;

// Requires MySQL JDBC driver on classpath; adjust DB credentials as needed.
public class P49 extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/testdb", "root", "password");
            ResultSet rs = con.createStatement().executeQuery("SELECT id, name FROM users");
            out.println("<table border='1'><tr><th>ID</th><th>Name</th></tr>");
            while (rs.next())
                out.println("<tr><td>" + rs.getInt(1) + "</td><td>" + rs.getString(2) + "</td></tr>");
            out.println("</table>");
            con.close();
        } catch (Exception e) { out.println("DB Error: " + e.getMessage()); }
    }
}
