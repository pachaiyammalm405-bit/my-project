
package in.kce.wad.servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import in.kce.wad.dao.UserDAO;
import in.kce.wad.model.User;

@WebServlet("/WelcomeServlet")
public class WelcomeServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private UserDAO dao = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        HttpSession session = request.getSession(false);

        // Check login session
        if (session == null || session.getAttribute("user") == null) {

            response.sendRedirect(
                request.getContextPath() + "/login.html");

            return;
        }

        User user = (User) session.getAttribute("user");

        try {

            List<User> users = dao.getAllUsers();

            var out = response.getWriter();

            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Hospital Management</title>");

            out.println("<style>");
            out.println("body{font-family:Arial;background:#eaf2f8;padding:30px;}");
            out.println(".container{background:white;padding:25px;border-radius:10px;}");
            out.println("h1{color:#245477;text-align:center;}");
            out.println("table{width:100%;border-collapse:collapse;margin-top:20px;}");
            out.println("th,td{border:1px solid #ccc;padding:10px;text-align:left;}");
            out.println("th{background:#245477;color:white;}");
            out.println("</style>");

            out.println("</head>");
            out.println("<body>");
            out.println("<div class='container'>");

            out.println("<h1>Welcome to Hospital Management</h1>");

            out.println("<h2>Login Successful!</h2>");

            out.println("<h3>Patient Details</h3>");

            out.println("<p><b>Username:</b> "
                    + safe(user.getUsername()) + "</p>");

            out.println("<p><b>Patient Name:</b> "
                    + safe(user.getPatientName()) + "</p>");

            out.println("<p><b>Email:</b> "
                    + safe(user.getEmail()) + "</p>");

            out.println("<p><b>Age:</b> "
                    + user.getAge() + "</p>");

            out.println("<p><b>Ward:</b> "
                    + safe(user.getWard()) + "</p>");

            out.println("<p><b>Doctor:</b> "
                    + safe(user.getDoctor()) + "</p>");

            out.println("<p><b>Symptoms:</b> "
                    + safe(user.getSymptoms()) + "</p>");

            out.println("<h2>Registered Patients</h2>");

            out.println("<table>");

            out.println("<tr>");
            out.println("<th>ID</th>");
            out.println("<th>Username</th>");
            out.println("<th>Patient Name</th>");
            out.println("<th>Email</th>");
            out.println("<th>Age</th>");
            out.println("<th>Ward</th>");
            out.println("</tr>");

            for (User u : users) {

                out.println("<tr>");

                out.println("<td>" + u.getId() + "</td>");
                out.println("<td>" + safe(u.getUsername()) + "</td>");
                out.println("<td>" + safe(u.getPatientName()) + "</td>");
                out.println("<td>" + safe(u.getEmail()) + "</td>");
                out.println("<td>" + u.getAge() + "</td>");
                out.println("<td>" + safe(u.getWard()) + "</td>");

                out.println("</tr>");
            }

            out.println("</table>");

            out.println("<br>");
            out.println("<a href='login.html'>Back to Login</a>");

            out.println("</div>");
            out.println("</body>");
            out.println("</html>");

        } catch (SQLException e) {

            throw new ServletException(
                "Unable to load hospital patient details", e);
        }
    }

    // HTML output safety
    private String safe(String value) {

        if (value == null) {
            return "";
        }

        return value.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }
}

