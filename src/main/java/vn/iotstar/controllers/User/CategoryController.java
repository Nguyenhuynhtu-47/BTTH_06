package vn.iotstar.controllers.User;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import vn.iotstar.entity.Category;
import vn.iotstar.services.CategoryService;
import vn.iotstar.services.Impl.CategoryServiceImpl;

@WebServlet(urlPatterns = {"/user/categories"})
public class CategoryController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private CategoryService cateService = new CategoryServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");

        // Kiểm tra xem user đã đăng nhập chưa
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            resp.sendRedirect(req.getContextPath() + "/login"); // Chuyển hướng đến login
            return;
        }

        // Lấy tất cả category để hiển thị
        List<Category> list = cateService.findAll();
        req.setAttribute("listcate", list);

        // Forward sang trang JSP hiển thị category
        req.getRequestDispatcher("/views/user/categories.jsp").forward(req, resp);
    }
}
