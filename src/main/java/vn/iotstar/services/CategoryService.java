package vn.iotstar.services;

import java.util.List;
import vn.iotstar.entity.Category;

public interface CategoryService {
    List<Category> findAll();              // tất cả category
    List<Category> findByUserId(int userId); // category của 1 user (manager dùng)
    void create(Category category);
    void update(Category category);
    void delete(int id);
    Category findById(int id);
}
