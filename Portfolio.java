import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class Portfolio extends HttpServlet {

    protected void doGet(HttpServletRequest req,
            HttpServletResponse res)
            throws IOException {

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        out.println("<html><body>");

        out.println("<h2>Welcome to My Portfolio</h2>");

        out.println("<h3>About Me</h3>");
        out.println("<table border='1'>");
        out.println("<tr>");
        out.println("<td><img src='profile.jpg' width='150' height='150'></td>");
        out.println("<td>");
        out.println("<b>Name:</b> Abhisikha Panda <br>");
        out.println("<b>About Me:</b> Passionate software developer skilled in Java, Web Development and Data Science.");
        out.println("</td>");
        out.println("</tr>");
        out.println("</table>");

        out.println("<h3>Skills</h3>");
        out.println("<ul>");
        out.println("<li>Java</li>");
        out.println("<li>HTML</li>");
        out.println("<li>CSS</li>");
        out.println("<li>Python</li>");
        out.println("</ul>");

        out.println("<h3>Projects</h3>");
        out.println("<table border='1'>");
        out.println("<tr><th>Project Name</th><th>Description</th></tr>");

        out.println("<tr>");
        out.println("<td>Visa Consultancy</td>");
        out.println("<td>Full-stack web application to manage visa consultation and applications.</td>");
        out.println("</tr>");

        out.println("<tr>");
        out.println("<td>HealthConnect</td>");
        out.println("<td>System for patients to connect with doctors and book appointments.</td>");
        out.println("</tr>");

        out.println("</table>");

        out.println("<h3>Contact Form</h3>");
        out.println("<form method='get' action='Portfolio'>");
        out.println("Name: <input type='text' name='name'><br><br>");
        out.println("Email: <input type='email' name='email'><br><br>");
        out.println("<input type='submit' value='Submit'>");
        out.println("</form>");

         out.println("</table>");
        out.println("<h2>Contact Us</h2>");
        out.println("<form method='post'>");

        out.println("Name: <input type='text' name='name'><br><br>");
        out.println("Email: <input type='email' name='email'><br><br>");
        out.println("Message:<br>");
        out.println("<textarea name='message' rows='5' cols='30'></textarea><br><br>");

        out.println("<input type='submit' value='Send'>");
        out.println("</form>");

        out.println("</body></html>");
    }
    protected void doPost(HttpServletRequest req,
            HttpServletResponse res)
            throws IOException {

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String message = req.getParameter("message");

        out.println("<html><body>");
        out.println("<h2>Thank You for Contacting Me!</h2>");
        out.println("<p><b>Name:</b> " + name + "</p>");
        out.println("<p><b>Email:</b> " + email + "</p>");
        out.println("<p><b>Message:</b> " + message + "</p>");
        out.println("<a href='Portfolio'>Go Back</a>");
        out.println("</body></html>");
    }
}