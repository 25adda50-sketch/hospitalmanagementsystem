
package ex2;

import java.io.*;
import java.util.Date;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/ReviewServlet")
public class ReviewServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("patientName") == null) {

            out.println("<h2>Session expired - start again</h2>");
            out.println("<a href='step1.html'>Start Again</a>");
            out.println("<p>Register Number : 721225ADD50 | Date time: "
                    + new Date() + "</p>");
            return;
        }

        try {
            int treatment =
                Integer.parseInt(request.getParameter("treatment"));

            int cleanliness =
                Integer.parseInt(request.getParameter("cleanliness"));

            int service =
                Integer.parseInt(request.getParameter("service"));

            if (treatment < 1 || treatment > 5 ||
                cleanliness < 1 || cleanliness > 5 ||
                service < 1 || service > 5) {

                out.println("<h2>Ratings must be between 1 and 5</h2>");
                out.println("<a href='rate.html'>Go Back</a>");
                return;
            }

            session.setAttribute("treatment", treatment);
            session.setAttribute("cleanliness", cleanliness);
            session.setAttribute("service", service);

            int count = (Integer) session.getAttribute("ratingCount");
            count++;

            session.setAttribute("ratingCount", count);

            double average =
                (treatment + cleanliness + service) / 3.0;

            out.println("<html><body>");

            out.println("<h2>Patient Feedback Details</h2>");

            out.println("<table border='1'>");

            out.println("<tr><th>Details</th><th>Values</th></tr>");

            out.println("<tr><td>Patient Name</td><td>"
                    + session.getAttribute("patientName")
                    + "</td></tr>");

            out.println("<tr><td>Ward</td><td>"
                    + session.getAttribute("ward")
                    + "</td></tr>");

            out.println("<tr><td>Treatment Quality</td><td>"
                    + treatment + "</td></tr>");

            out.println("<tr><td>Cleanliness</td><td>"
                    + cleanliness + "</td></tr>");

            out.println("<tr><td>Staff Service</td><td>"
                    + service + "</td></tr>");

            out.println("<tr><td>Average Rating</td><td>"
                    + average + "</td></tr>");

            out.println("<tr><td>Rating Submissions</td><td>"
                    + count + "</td></tr>");

            out.println("<tr><td>Session ID</td><td>"
                    + session.getId() + "</td></tr>");

            out.println("</table>");

            out.println("<br><a href='ReviewServlet'>Logout</a>");

            out.println("<p>Register Number : 721225ADDA50 | Date time: "
                    + new Date() + "</p>");

            out.println("</body></html>");

        } catch (NumberFormatException e) {
            out.println("<h2>Please enter valid ratings.</h2>");
            out.println("<a href='rate.html'>Go Back</a>");
        }
    }

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);

        if (session != null) {
            session.invalidate();
        }

        out.println("<html><body>");

        out.println("<h2>You have logged out</h2>");

        out.println("<a href='step1.html'>Start Again</a>");

        out.println("<p>Register Number : 721225ADDA50 | Date time: "
                + new Date() + "</p>");

        out.println("</body></html>");
    }
}
