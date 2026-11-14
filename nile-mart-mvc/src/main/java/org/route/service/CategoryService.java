package org.route.service;

import org.route.model.Category;
import org.route.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class CategoryService {
    CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public List<Category> getCategoriesForDisplay() {
        List<Category> allCategories = categoryRepository.findAllCategories();

        List<Category> parents = allCategories.stream()
                .filter(c->c.getParentSlug()==null||c.getParentSlug().isBlank())
                .sorted(Comparator.comparingInt(Category::getDisplayOrder))
                .toList();

        List<Category> result = new ArrayList<>();

        for (Category parent : parents) {

            result.add(new Category(
                    parent.getName(),
                    parent.getSlug(),
                    "—",
                    parent.getDisplayOrder(),
                    parent.isActive()
            ));

            allCategories.stream()
                    .filter(c -> parent.getSlug().equals(c.getParentSlug()))
                    .sorted(Comparator.comparingInt(Category::getDisplayOrder))
                    .forEach(child -> result.add(new Category(
                            child.getName(),
                            child.getSlug(),
                            parent.getName(),
                            child.getDisplayOrder(),
                            child.isActive())));
        }

        return result;
    }
    public List<Category> getTopLevelCategories() {

        return categoryRepository.findAllCategories()
                .stream()
                .filter(c -> c.getParentSlug() == null
                        || c.getParentSlug().isBlank())
                .sorted(Comparator.comparingInt(Category::getDisplayOrder))
                .toList();
    }

    public void saveCategory(Category category) {
        categoryRepository.saveCategory(category);
    }

    public boolean isCategoryNameExist(String name) {
        return categoryRepository.findCategoryByName(name) != null;
    }

    public List<Category> getSubCategories() {
        return categoryRepository.findAllCategories().stream()
                .filter(category -> category.getParentSlug()!=null&&!category.getParentSlug().isBlank())
                .toList();
    }

    public boolean isSubCategory(String slug) {
        return categoryRepository.findAllCategories().stream()
                .anyMatch(c ->
                        c.getSlug().equals(slug)
                                && c.getParentSlug() != null
                                && !c.getParentSlug().isBlank()
                );
    }
}
