
package ex4;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession();

        Integer attempts = (Integer) session.getAttribute("attempts");

        if (attempts == null) {
            attempts = 0;
        }

        if (attempts >= 3) {

            out.println("<h2>Account locked after 3 failed attempts.</h2>");
            out.println("<a href='login.html'>Back to Login</a>");
            return;
        }

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        try {

            UserDAO dao = new UserDAO();

            if (dao.login(username, password)) {

                session.setAttribute("username", username);
                session.removeAttribute("attempts");

                response.sendRedirect("WelcomeServlet");

            } else {

                attempts++;

                session.setAttribute("attempts", attempts);

                out.println("<html><body>");

                out.println("<h2>Invalid username or password</h2>");

                out.println("<p>Failed attempts: "
                        + attempts + " / 3</p>");

                out.println("<a href='login.html'>Try Again</a>");

                out.println("<p>Register Number : 721225ADDA60 | Date time: "
                        + new java.util.Date() + "</p>");

                out.println("</body></html>");
            }

        } catch (Exception e) {

            out.println("<h2>Database connection error</h2>");
            e.printStackTrace();
        }
    }
}
