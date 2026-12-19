
package ex3;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/SaveServlet")
public class SaveServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");

        if (username == null ||
            !username.matches("[A-Za-z0-9]+")) {

            response.setContentType("text/html");
            PrintWriter out = response.getWriter();

            out.println("<h2>Please enter a valid name.</h2>");
            out.println("<a href='name.html'>Go Back</a>");
            return;
        }

        Cookie nameCookie =
                new Cookie("username", username);

        nameCookie.setMaxAge(24 * 60 * 60);
        nameCookie.setPath(request.getContextPath());

        response.addCookie(nameCookie);

        // Directly redirect to WelcomeServlet
        response.sendRedirect("WelcomeServlet");
    }
}
