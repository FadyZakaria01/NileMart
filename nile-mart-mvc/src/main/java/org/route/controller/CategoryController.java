package org.route.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Size;
import org.route.model.Category;
import org.route.service.CategoryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class CategoryController {
    CategoryService categoryService;
    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping("/categories")
    public String getAllCategories(Model model) {
        List<Category>result=categoryService.getCategoriesForDisplay();
        model.addAttribute("resultCategories",result);
        return  "categories";
    }

    @GetMapping("/categories/new")
    public String showNewCategoryForm(Model model) {

        model.addAttribute("category", new Category());
        model.addAttribute("parents", categoryService.getTopLevelCategories());
        return "categoryForm";
    }

    @PostMapping("/categories")
    public String saveCategory(@ModelAttribute @Valid Category category, BindingResult result) {
        if (categoryService.isCategoryNameExist(category.getName())) {
            result.rejectValue(
                    "name",
                    "category.name.exists",
                    "A category with this name already exists"
            );
        }
        if (result.hasErrors()) {
            return "categoryForm";
        }
       categoryService.saveCategory(category);
       return "redirect:/categories";
    }
}
