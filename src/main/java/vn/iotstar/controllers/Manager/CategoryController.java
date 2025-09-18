package vn.iotstar.controllers.Manager;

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

@WebServlet(urlPatterns = {"/manager/categories", "/manager/edit", "/manager/delete", "/manager/insert"})
public class CategoryController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private CategoryService cateService = new CategoryServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");

        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");
        String url = req.getRequestURI();

        switch (url) {
            case "/manager/categories":
                List<Category> list = cateService.findByUserId(user.getId());
                req.setAttribute("listcate", list);
                req.getRequestDispatcher("/views/manager/categories.jsp").forward(req, resp);
                break;

            case "/manager/insert":
                req.getRequestDispatcher("/views/manager/category-add.jsp").forward(req, resp);
                break;

            case "/manager/edit":
                int editId = Integer.parseInt(req.getParameter("id"));
                Category editCate = cateService.findById(editId);
                if (editCate != null && editCate.getUser().getId() == user.getId()) {
                    req.setAttribute("cate", editCate);
                    req.getRequestDispatcher("/views/manager/category-edit.jsp").forward(req, resp);
                } else {
                    resp.sendRedirect(req.getContextPath() + "/manager/categories");
                }
                break;

            case "/manager/delete":
                int deleteId = Integer.parseInt(req.getParameter("id"));
                Category delCate = cateService.findById(deleteId);
                if (delCate != null && delCate.getUser().getId() == user.getId()) {
                    cateService.delete(deleteId);
                }
                resp.sendRedirect(req.getContextPath() + "/manager/categories");
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");

        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");
        String url = req.getRequestURI();

        switch (url) {
            case "/manager/insert":
                String nameInsert = req.getParameter("categoryName"); // giống admin
                String iconInsert = req.getParameter("icon"); // nếu muốn thêm icon
                Category cInsert = new Category();
                cInsert.setCategoryName(nameInsert);
                cInsert.setUser(user);
                cInsert.setIcon(iconInsert); 
                cateService.create(cInsert);
                resp.sendRedirect(req.getContextPath() + "/manager/categories");
                break;

            case "/manager/edit":
                int idEdit = Integer.parseInt(req.getParameter("id"));
                Category cEdit = cateService.findById(idEdit);
                if (cEdit != null && cEdit.getUser().getId() == user.getId()) {
                    cEdit.setCategoryName(req.getParameter("categoryName"));
                    cEdit.setIcon(req.getParameter("icon")); // nếu có icon
                    cateService.update(cEdit);
                }
                resp.sendRedirect(req.getContextPath() + "/manager/categories");
                break;
        }
    }
}
