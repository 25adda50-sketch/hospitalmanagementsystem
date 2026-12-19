
package ex3;

import java.io.*;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.Date;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/WelcomeServlet")
public class WelcomeServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        Cookie[] cookies = request.getCookies();

        String username = null;
        int visits = 0;
        String lastVisit = "No previous visit";

        // Read existing cookies
        if (cookies != null) {

            for (Cookie c : cookies) {

                if (c.getName().equals("username")) {
                    username = c.getValue();
                }

                if (c.getName().equals("visits")) {
                    try {
                        visits = Integer.parseInt(c.getValue());
                    } catch (NumberFormatException e) {
                        visits = 0;
                    }
                }

                if (c.getName().equals("lastVisit")) {
                    lastVisit = URLDecoder.decode(
                            c.getValue(), "UTF-8");
                }
            }
        }

        // Reset cookies
        if ("1".equals(request.getParameter("reset"))) {

            String[] names = {"username", "visits", "lastVisit"};

            for (String name : names) {
                Cookie c = new Cookie(name, "");
                c.setMaxAge(0);
                c.setPath(request.getContextPath());
                response.addCookie(c);
            }

            out.println("<html><body>");
            out.println("<h2>Cookies have been reset!</h2>");
            out.println("<a href='name.html'>Enter Name Again</a>");
            out.println("<p>Register Number : 721225ADDA60 | Date time: "
                    + new Date() + "</p>");
            out.println("</body></html>");
            return;
        }

        // If username cookie is missing
        if (username == null) {

            out.println("<html><body>");
            out.println("<h2>Hello, Guest!</h2>");
            out.println("<a href='name.html'>Enter Your Name</a>");
            out.println("<p>Register Number : 721225ADDA50 | Date time: "
                    + new Date() + "</p>");
            out.println("</body></html>");
            return;
        }

        // Increase visit count on every reload
        visits++;

        Cookie visitCookie =
                new Cookie("visits", String.valueOf(visits));

        visitCookie.setMaxAge(24 * 60 * 60);
        visitCookie.setPath(request.getContextPath());
        response.addCookie(visitCookie);

        // Store current visit time for the next visit
        String currentTime = new Date().toString();

        Cookie timeCookie = new Cookie(
                "lastVisit",
                URLEncoder.encode(currentTime, "UTF-8"));

        timeCookie.setMaxAge(24 * 60 * 60);
        timeCookie.setPath(request.getContextPath());
        response.addCookie(timeCookie);

        out.println("<html><body>");

        out.println("<h2>Welcome back, " + username + "!</h2>");

        out.println("<table border='1'>");

        out.println("<tr><th>Details</th><th>Values</th></tr>");

        out.println("<tr><td>Username</td><td>"
                + username + "</td></tr>");

        out.println("<tr><td>Visit Count</td><td>"
                + visits + "</td></tr>");

        out.println("<tr><td>Last Visit</td><td>"
                + lastVisit + "</td></tr>");

        out.println("</table>");

        out.println("<h3>All Cookie Details</h3>");

        out.println("<table border='1'>");
        out.println("<tr><th>Cookie Name</th><th>Cookie Value</th></tr>");

        // Display all cookies
        cookies = request.getCookies();

        if (cookies != null) {

            for (Cookie c : cookies) {

                String value = c.getValue();

                if (c.getName().equals("lastVisit")) {
                    value = URLDecoder.decode(value, "UTF-8");
                }

                out.println("<tr><td>" + c.getName()
                        + "</td><td>" + value
                        + "</td></tr>");
            }
        }

        out.println("</table>");

        out.println("<br>");

        out.println("<a href='WelcomeServlet'>Reload Welcome Page</a>");

        out.println("<br><br>");

        out.println("<a href='WelcomeServlet?reset=1'>Reset Cookies</a>");

        out.println("<p>Register Number : 721225ADDA50 | Date time: "
                + new Date() + "</p>");

        out.println("</body></html>");
    }
}
