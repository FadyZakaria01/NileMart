package org.route.repository;

import org.route.model.Category;
import org.route.model.Product;

import java.util.List;

public interface CategoryRepository {
    List<Category> findAllCategories();

    Category findCategoryByName(String name);

    void saveCategory(Category category);
}
