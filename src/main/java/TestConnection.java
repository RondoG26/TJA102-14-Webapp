
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
import java.sql.*;
import javax.naming.*;
import javax.sql.DataSource;

public class TestConnection extends HttpServlet {

    private DataSource ds;

    @Override
    public void init() throws ServletException {
        try {
            Context ctx = new InitialContext();
            ds = (DataSource) ctx.lookup("java:comp/env/jdbc/babymate_forum");
        } catch (NamingException e) {
            throw new ServletException("JNDI DataSource lookup failed", e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        resp.setContentType("text/plain");
        try (PrintWriter out = resp.getWriter();
             Connection con = ds.getConnection()) {

            if (con != null) {
                out.println("成功連上資料庫！");
                out.println("資料庫 ProductName: " + con.getMetaData().getDatabaseProductName());
                out.println("資料庫 Version: " + con.getMetaData().getDatabaseProductVersion());
            } else {
                out.println("連線取得失敗！");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            resp.getWriter().println("取得連線時發生錯誤！");
        }
    }
}
