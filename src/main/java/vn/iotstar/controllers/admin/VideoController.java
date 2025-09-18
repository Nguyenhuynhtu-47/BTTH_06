package vn.iotstar.controllers.admin;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import vn.iotstar.entity.Video;
import vn.iotstar.services.VideoService;
import vn.iotstar.services.Impl.VideoServiceImpl;

@WebServlet(urlPatterns = {
        "/admin/video-list",
        "/admin/video-add",
        "/admin/video-edit",
        "/admin/video-delete"
})
public class VideoController extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private VideoService videoService = new VideoServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");

        String url = req.getRequestURI();

        if (url.endsWith("/video-list")) {
            // Danh sách video
            List<Video> list = videoService.findAll();
            req.setAttribute("listvideo", list);
            req.getRequestDispatcher("/views/video-list.jsp").forward(req, resp);
        }
        else if (url.endsWith("/video-add")) {
            // Trang thêm video
            req.getRequestDispatcher("/views/video-add.jsp").forward(req, resp);
        }
        else if (url.endsWith("/video-edit")) {
            // Trang chỉnh sửa video
            int id = Integer.parseInt(req.getParameter("id"));
            Video video = videoService.findById(id);
            req.setAttribute("video", video);
            req.getRequestDispatcher("/views/video-edit.jsp").forward(req, resp);
        }
        else if (url.endsWith("/video-delete")) {
            // Xóa video
            int id = Integer.parseInt(req.getParameter("id"));
            videoService.delete(id);
            resp.sendRedirect(req.getContextPath() + "/admin/video-list");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");

        String url = req.getRequestURI();

        if (url.endsWith("/video-add")) {
            // Thêm mới video
            String title = req.getParameter("title");
            String description = req.getParameter("description");
            String urlVideo = req.getParameter("url");
            String thumbnail = req.getParameter("thumbnail");

            Video v = new Video();
            v.setTitle(title);
            v.setDescription(description);
            v.setUrl(urlVideo);
            v.setThumbnail(thumbnail);

            videoService.insert(v);
            resp.sendRedirect(req.getContextPath() + "/admin/video-list");
        }
        else if (url.endsWith("/video-edit")) {
            // Cập nhật video
            int id = Integer.parseInt(req.getParameter("id"));
            String title = req.getParameter("title");
            String description = req.getParameter("description");
            String urlVideo = req.getParameter("url");
            String thumbnail = req.getParameter("thumbnail");

            Video v = videoService.findById(id);
            if (v != null) {
                v.setTitle(title);
                v.setDescription(description);
                v.setUrl(urlVideo);
                v.setThumbnail(thumbnail);

                videoService.update(v);
            }
            resp.sendRedirect(req.getContextPath() + "/admin/video-list");
        }
    }
}
