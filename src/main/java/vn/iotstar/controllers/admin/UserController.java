package vn.iotstar.controllers.admin;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import vn.iotstar.entity.User;
import vn.iotstar.services.UserService;
import vn.iotstar.services.Impl.UserServiceImpl;

@WebServlet(urlPatterns = {
        "/admin/user-list",
        "/admin/user-add",
        "/admin/user-edit",
        "/admin/user-delete"
})
public class UserController extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private UserService userService = new UserServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");

        String url = req.getRequestURI();

        if (url.endsWith("/user-list")) {
            List<User> list = userService.findAll();
            req.setAttribute("listuser", list);
            req.getRequestDispatcher("/views/user-list.jsp").forward(req, resp);
        }
        else if (url.endsWith("/user-add")) {
            req.getRequestDispatcher("/views/user-add.jsp").forward(req, resp);
        }
        else if (url.endsWith("/user-edit")) {
            int id = Integer.parseInt(req.getParameter("id"));
            User u = userService.findById(id);
            req.setAttribute("user", u);
            req.getRequestDispatcher("/views/user-edit.jsp").forward(req, resp);
        }
        else if (url.endsWith("/user-delete")) {
            int id = Integer.parseInt(req.getParameter("id"));
            userService.delete(id);
            resp.sendRedirect(req.getContextPath() + "/admin/user-list");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");

        String url = req.getRequestURI();

        if (url.endsWith("/user-add")) {
            User u = new User();
            u.setUsername(req.getParameter("username"));
            u.setEmail(req.getParameter("email"));
            u.setFullname(req.getParameter("fullname"));
            u.setPassword(req.getParameter("password"));
            u.setAvatar(req.getParameter("avatar"));
            u.setPhone(req.getParameter("phone"));
            u.setRoleid(Integer.parseInt(req.getParameter("roleid")));

            userService.insert(u);
            resp.sendRedirect(req.getContextPath() + "/admin/user-list");
        }
        else if (url.endsWith("/user-edit")) {
            int id = Integer.parseInt(req.getParameter("id"));
            User u = userService.findById(id);
            if (u != null) {
                u.setUsername(req.getParameter("username"));
                u.setEmail(req.getParameter("email"));
                u.setFullname(req.getParameter("fullname"));
                u.setPassword(req.getParameter("password"));
                u.setAvatar(req.getParameter("avatar"));
                u.setPhone(req.getParameter("phone"));
                u.setRoleid(Integer.parseInt(req.getParameter("roleid")));
                userService.update(u);
            }
            resp.sendRedirect(req.getContextPath() + "/admin/user-list");
        }
    }
}
