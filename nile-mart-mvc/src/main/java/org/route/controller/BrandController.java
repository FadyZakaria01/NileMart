package org.route.controller;

import jakarta.validation.Valid;
import org.route.model.Brand;
import org.route.service.BrandService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class BrandController {
    BrandService brandService;

    public BrandController(BrandService brandService) {
        this.brandService = brandService;
    }

    @GetMapping("/brands")
    public String getAllBrands(Model model) {
        List<Brand> brands= brandService.getAllBrands();
        model.addAttribute("availableBrands",brands);
        return "brands";
    }

    @GetMapping("/brands/new")
    public String showAddBrandForm(Model model) {
        Brand brand = new Brand();
        model.addAttribute("brand",brand);
        return "brandForm";
    }

    @PostMapping("brands")
    public String addBrand(@ModelAttribute("brand") @Valid Brand brand, BindingResult result){
        if (brandService.isBrandExist(brand.getSlug())) {
            result.rejectValue("slug", "400", "slug is already exist");
        }
        if (result.hasErrors()) {
            return "brandForm";
        }
        brandService.saveBrand(brand);
        return "redirect:/brands";
    }
}
