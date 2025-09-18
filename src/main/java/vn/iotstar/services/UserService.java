package vn.iotstar.services;

import java.util.List;
import vn.iotstar.entity.User;

public interface UserService {
    User login(String username, String password);   // Đăng nhập
    User findById(int id);                          // Tìm user theo id
    List<User> findAll();                           // Lấy toàn bộ user
    void insert(User user);                         // Thêm user
    void update(User user);                         // Sửa user
    void delete(int id);                            // Xóa user
}
