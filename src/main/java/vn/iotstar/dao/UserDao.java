package vn.iotstar.dao;

import vn.iotstar.entity.User;

public interface UserDao {
    User findByUsernameAndPassword(String username, String password);
    User findByEmail(String email);
    void save(User user);
}
