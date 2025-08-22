package ra.com.repository;

import ra.com.model.Category;

import java.util.List;

public interface CategoryRepo {
    List<Category> findAll();
}
