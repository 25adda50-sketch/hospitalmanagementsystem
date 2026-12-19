
package ex4;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/DeleteUserServlet")
public class DeleteUserServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("username") == null) {

            response.sendRedirect("login.html");
            return;
        }

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {

            int id = Integer.parseInt(request.getParameter("id"));

            UserDAO dao = new UserDAO();

            if (dao.deleteUser(id)) {
                out.println("<h2>User deleted successfully!</h2>");
            } else {
                out.println("<h2>User not found.</h2>");
            }

            out.println("<a href='WelcomeServlet'>Back to Users</a>");

        } catch (Exception e) {

            out.println("<h2>Unable to delete user.</h2>");
            e.printStackTrace();
        }

        out.println("<p>Register Number : 721225ADDA50  | Date time: "
                + new java.util.Date() + "</p>");
    }
}
