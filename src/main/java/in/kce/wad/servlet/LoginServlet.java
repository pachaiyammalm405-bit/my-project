
package in.kce.wad.servlet;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import in.kce.wad.dao.UserDAO;
import in.kce.wad.model.User;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private UserDAO dao = new UserDAO();

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        try {

            // Check username and password
            User user = dao.login(username, password);

            if (user != null) {

                HttpSession session = request.getSession();

                session.setAttribute("user", user);

                // Redirect to WelcomeServlet
                response.sendRedirect(
                    request.getContextPath() + "/WelcomeServlet"
                );

            } else {

                response.sendRedirect("login.html");

            }

        } catch (SQLException e) {

            throw new ServletException(
                "Database error during login", e
            );
        }
    }
}
