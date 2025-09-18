package vn.iotstar.controllers.Auth;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import vn.iotstar.entity.Category;
import vn.iotstar.entity.User;
import vn.iotstar.services.CategoryService;
import vn.iotstar.services.Impl.CategoryServiceImpl;

@WebServlet({"/user/home", "/manager/home", "/admin/home"})
public class HomeController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private CategoryService cateService = new CategoryServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");

        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");

        String url = req.getRequestURI();

        if (url.endsWith("/user/home") || url.endsWith("/admin/home")) {
            // User & Admin thấy tất cả category
            List<Category> list = cateService.findAll();
            req.setAttribute("listcate", list);
            req.getRequestDispatcher("/views/home.jsp").forward(req, resp);

        } else if (url.endsWith("/manager/home")) {
            // Manager chỉ thấy category của chính mình
            if (user != null) {
                List<Category> list = cateService.findByUserId(user.getId());
                req.setAttribute("listcate", list);
            }
            req.getRequestDispatcher("/views/home.jsp").forward(req, resp);
        }
    }
}
