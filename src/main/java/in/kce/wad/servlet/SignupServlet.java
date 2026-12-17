
package in.kce.wad.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import in.kce.wad.dao.UserDAO;
import in.kce.wad.model.User;

@WebServlet("/SignupServlet")
public class SignupServlet extends HttpServlet {

    private UserDAO dao = new UserDAO();

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        try {

            String username = request.getParameter("username");
            String password = request.getParameter("password");
            String email = request.getParameter("email");
            String patientName = request.getParameter("patientName");
            int age = Integer.parseInt(request.getParameter("age"));
            String ward = request.getParameter("ward");
            String doctor = request.getParameter("doctor");
            String symptoms = request.getParameter("symptoms");

            User user = new User(
                username, password, email,
                patientName, age, ward, doctor, symptoms
            );

            boolean result = dao.register(user);

            if (result) {
                response.getWriter().println(
                    "<h2>Hospital Registration Successful!</h2>");
                response.getWriter().println(
                    "<a href='login.html'>Go to Login</a>");
            }

        } catch (Exception e) {

            response.getWriter().println(
                "<h3>Registration Failed: "
                + e.getMessage() + "</h3>");
        }
    }
}
