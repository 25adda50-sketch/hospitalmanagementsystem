
package ex1;

import java.io.*;
import java.util.Date;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {

    private String escape(String s) {
        if (s == null || s.trim().isEmpty())
            return "Not specified";

        return s.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        String name = escape(request.getParameter("patientName"));
        String id = escape(request.getParameter("patientId"));
        String email = escape(request.getParameter("email"));
        String age = escape(request.getParameter("age"));
        String ward = escape(request.getParameter("ward"));
        String gender = escape(request.getParameter("gender"));
        String notes = escape(request.getParameter("notes"));

        String[] symptoms = request.getParameterValues("symptoms");

        String symptomList = "Not specified";

        if (symptoms != null) {
            StringBuilder sb = new StringBuilder();

            for (String s : symptoms) {
                if (sb.length() > 0)
                    sb.append(", ");

                sb.append(escape(s));
            }

            symptomList = sb.toString();
        }

        out.println("<html><body>");

        out.println("<h2>Hospital Patient Details</h2>");

        out.println("<table border='1' cellpadding='6'>");

        out.println("<tr><th>Field</th><th>Value</th></tr>");

        out.println("<tr><td>Patient Name</td><td>"
                + name + "</td></tr>");

        out.println("<tr><td>Patient ID</td><td>"
                + id + "</td></tr>");

        out.println("<tr><td>Email</td><td>"
                + email + "</td></tr>");

        out.println("<tr><td>Age</td><td>"
                + age + "</td></tr>");

        out.println("<tr><td>Ward</td><td>"
                + ward + "</td></tr>");

        out.println("<tr><td>Gender</td><td>"
                + gender + "</td></tr>");

        out.println("<tr><td>Symptoms</td><td>"
                + symptomList + "</td></tr>");

        out.println("<tr><td>Additional Notes</td><td>"
                + notes + "</td></tr>");

        out.println("</table>");

        // Live Modification: Selected symptom count
        out.println("<p>Number of Selected Symptoms: "
                + (symptoms == null ? 0 : symptoms.length)
                + "</p>");

        // Live Modification: Client IP Address
        out.println("<p>Client IP: "
                + escape(request.getRemoteAddr()) + "</p>");

        out.println("<hr>");

        out.println("<small>Register Number :721225ADDA60 | Date time: "
                + new Date() + "</small>");

        out.println("</body></html>");
    }
}
