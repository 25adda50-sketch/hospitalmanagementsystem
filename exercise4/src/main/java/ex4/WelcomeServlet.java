
package ex4;

import java.io.*;
import java.util.List;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/WelcomeServlet")
public class WelcomeServlet extends HttpServlet {

    private String escape(String s) {
        if (s == null) return "";
        return s.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("username") == null) {

            response.sendRedirect("login.html");
            return;
        }

        String username = (String) session.getAttribute("username");
        String domain = request.getParameter("domain");

        try {

            UserDAO dao = new UserDAO();

            User currentUser = dao.findByUsername(username);

            List<User> users;

            if (domain != null && !domain.trim().isEmpty()) {
                users = dao.getUsersByEmailDomain(domain.trim());
            } else {
                users = dao.getAllUsers();
            }

            out.println("<html><body>");

            out.println("<h2>Welcome, " + escape(username) + "!</h2>");

            if (currentUser != null) {
                out.println("<p>Your Email: "
                        + escape(currentUser.getEmail()) + "</p>");
            }

            out.println("<h3>Registered Hospital Users</h3>");

            out.println("<form action='WelcomeServlet' method='get'>");

            out.println("Search by Email Domain: ");
            out.println("<input type='text' name='domain'>");

            out.println("<input type='submit' value='Search'>");

            out.println("</form>");

            out.println("<br>");

            out.println("<table border='1'>");

            out.println("<tr>");
            out.println("<th>ID</th>");
            out.println("<th>Username</th>");
            out.println("<th>Email</th>");
            out.println("<th>Action</th>");
            out.println("</tr>");

            for (User u : users) {

                out.println("<tr>");

                out.println("<td>" + u.getId() + "</td>");

                out.println("<td>" + escape(u.getUsername()) + "</td>");

                out.println("<td>" + escape(u.getEmail()) + "</td>");

                out.println("<td><a href='DeleteUserServlet?id="
                        + u.getId() + "'>Delete</a></td>");

                out.println("</tr>");
            }

            out.println("</table>");

            out.println("<br>");

            out.println("<a href='WelcomeServlet'>Show All Users</a>");

            out.println("<br><br>");

            out.println("<a href='LogoutServlet'>Logout</a>");

            out.println("<p>Register Number : 721225ADDA60 | Date time: "
                    + new java.util.Date() + "</p>");

            out.println("</body></html>");

        } catch (Exception e) {

            out.println("<h2>Unable to load users</h2>");
            e.printStackTrace();
        }
    }
}
