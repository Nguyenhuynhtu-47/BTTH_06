package vn.iotstar.services.Impl;

import java.util.List;
import vn.iotstar.dao.UserDao;
import vn.iotstar.dao.Impl.UserDaoImpl;
import vn.iotstar.entity.User;
import vn.iotstar.services.UserService;

public class UserServiceImpl implements UserService {

    private UserDao userDao = new UserDaoImpl();

    @Override
    public User login(String username, String password) {
        if (username == null || password == null) return null;
        return userDao.findByUsernameAndPassword(username, password);
    }

    @Override
    public User findById(int id) {
        // chưa hash password ở đây
        return userDao.findByEmail(null); // hoặc tìm theo id nếu Dao có
    }

    @Override
    public List<User> findAll() {
        return null; // Dao chưa implement findAll
    }

    @Override
    public void insert(User user) {
        if (user == null) throw new IllegalArgumentException("User cannot be null");
        userDao.save(user);
    }

    @Override
    public void update(User user) {
        // update cũng dùng dao tương tự
    }

    @Override
    public void delete(int id) {
        // cần viết dao delete theo id
    }
}
