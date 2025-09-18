package vn.iotstar.services.Impl;

import java.util.List;
import vn.iotstar.dao.CategoryDao;
import vn.iotstar.dao.Impl.CategoryDaoImpl;
import vn.iotstar.entity.Category;
import vn.iotstar.services.CategoryService;

public class CategoryServiceImpl implements CategoryService {

    private CategoryDao cateDao = new CategoryDaoImpl();

    @Override
    public List<Category> findAll() {
        return cateDao.findAll();
    }

    @Override
    public List<Category> findByUserId(int userId) {
        return cateDao.findAll().stream()
                .filter(c -> c.getUser().getId() == userId)
                .toList();
    }

    @Override
    public void create(Category category) {
        if (category == null || category.getCategoryName() == null || category.getCategoryName().isBlank())
            throw new IllegalArgumentException("Category name cannot be empty");
        cateDao.create(category);
    }

    @Override
    public void update(Category category) {
        if (category == null || category.getCategoryName() == null || category.getCategoryName().isBlank())
            throw new IllegalArgumentException("Category name cannot be empty");
        cateDao.update(category);
    }

    @Override
    public void delete(int id) {
        cateDao.delete(id);
    }

    @Override
    public Category findById(int id) {
        return cateDao.findById(id);
    }
}
