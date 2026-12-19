
package ex4;

import java.io.*;
import java.sql.SQLException;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/SignupServlet")
public class SignupServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String email = request.getParameter("email");

        User user = new User(username, password, email);

        out.println("<html><body>");

        try {

            UserDAO dao = new UserDAO();

            if (dao.register(user)) {
                out.println("<h2>Sign-up successful!</h2>");
                out.println("<a href='login.html'>Login Now</a>");
            }

        } catch (SQLException e) {

            if (e.getSQLState() != null &&
                e.getSQLState().startsWith("23")) {

                out.println("<h2>Username already exists</h2>");
            } else {
                out.println("<h2>Database error occurred</h2>");
            }

            out.println("<a href='signup.html'>Try Again</a>");
            e.printStackTrace();
        }

        out.println("<p>Register Number : 721225ADDA60 | Date time: "
                + new java.util.Date() + "</p>");

        out.println("</body></html>");
    }
}
