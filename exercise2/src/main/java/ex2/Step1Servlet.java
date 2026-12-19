
package ex2;

import java.io.*;
import java.util.Date;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/Step1Servlet")
public class Step1Servlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        String patientName = request.getParameter("patientName");
        String ward = request.getParameter("ward");

        HttpSession session = request.getSession();

        session.setAttribute("patientName", patientName);
        session.setAttribute("ward", ward);
        session.setAttribute("ratingCount", 0);

        session.setMaxInactiveInterval(60);

        RequestDispatcher rd =
                request.getRequestDispatcher("/rate.html");

        rd.forward(request, response);
    }
}
