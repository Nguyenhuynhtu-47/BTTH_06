package vn.iotstar.controllers.Auth;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import vn.iotstar.entity.User;
import vn.iotstar.services.UserService;
import vn.iotstar.services.Impl.UserServiceImpl;

@WebServlet("/login")
public class AuthController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private UserService userService = new UserServiceImpl();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");

        String username = req.getParameter("username");
        String password = req.getParameter("password");

        User user = userService.login(username, password);
        if (user != null) {
            HttpSession session = req.getSession();
            session.setAttribute("user", user);

            switch (user.getRoleid()) {
                case 1: resp.sendRedirect(req.getContextPath() + "/user/home"); break;
                case 2: resp.sendRedirect(req.getContextPath() + "/manager/home"); break;
                case 3: resp.sendRedirect(req.getContextPath() + "/admin/home"); break;
                default: resp.sendRedirect(req.getContextPath() + "/views/admin/login.jsp?error=role");
            }
        } else {
            resp.sendRedirect(req.getContextPath() + "/views/admin/login.jsp?error=invalid");
        }
    }
}
