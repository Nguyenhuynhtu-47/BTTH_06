package vn.iotstar.controllers.admin;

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

@WebServlet(urlPatterns = {"/admin/categories", "/admin/categories-edit", "/admin/categories-delete", "/admin/categories-insert"})
public class CategoryController extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private CategoryService cateService = new CategoryServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");

        String url = req.getRequestURI();

        if (url.endsWith("/categories")) {
            List<Category> list = cateService.findAll();
            req.setAttribute("listcate", list);
            req.getRequestDispatcher("/views/categories.jsp").forward(req, resp);
        } 
        else if (url.endsWith("/insert")) {
            req.getRequestDispatcher("/views/category-add.jsp").forward(req, resp);
        }
        else if (url.endsWith("/edit")) {
            int id = Integer.parseInt(req.getParameter("id")); // lấy cateId từ URL
            Category cate = cateService.findById(id);
            req.setAttribute("cate", cate);
            req.getRequestDispatcher("/views/category-edit.jsp").forward(req, resp);
        }
        else if (url.endsWith("/delete")) {
            int id = Integer.parseInt(req.getParameter("id")); // cateId
            cateService.delete(id);
            resp.sendRedirect(req.getContextPath() + "/admin/categories");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");

        String url = req.getRequestURI();
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");

        if (url.endsWith("/insert")) {
            String name = req.getParameter("categoryName");
            String icon = req.getParameter("icon");

            Category c = new Category();
            c.setCategoryName(name);
            c.setIcon(icon);
            c.setUser(user);

            cateService.create(c);
            resp.sendRedirect(req.getContextPath() + "/admin/categories");
        }
        else if (url.endsWith("/edit")) {
            int id = Integer.parseInt(req.getParameter("cateId")); // lấy cateId từ form
            String name = req.getParameter("categoryName");
            String icon = req.getParameter("icon");

            Category c = cateService.findById(id);
            if (c != null) {
                c.setCategoryName(name);
                c.setIcon(icon);
                cateService.update(c);
            }
            resp.sendRedirect(req.getContextPath() + "/admin/categories");
        }
    }
}
