package servlets;

import account.UserAccount;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class SignUpServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String login = request.getParameter("login");
        String password = request.getParameter("password");
        if (login == null || password == null || login.trim().isEmpty() || password.trim().isEmpty()) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write("null");
            return;
        }
        if (UserAccount.checkLogin(login)) {
            response.setStatus(HttpServletResponse.SC_CONFLICT);
            response.getWriter().write("login zanyat");
            return;
        }
        UserAccount.addUser(login, password);
        response.setStatus(HttpServletResponse.SC_OK);
        response.getWriter().write("vse ok " + login);
    }
}
