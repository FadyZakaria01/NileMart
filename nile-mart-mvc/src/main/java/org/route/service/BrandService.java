package org.route.service;

import org.route.model.Brand;
import org.route.repository.BrandRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BrandService {
    BrandRepository brandRepository;

    public BrandService(BrandRepository brandRepository) {
        this.brandRepository = brandRepository;
    }

    public List<Brand> getAllBrands() {
        return brandRepository.findAllBrands();
    }

    public void saveBrand(Brand brand) {
        brandRepository.saveBrand(brand);
    }
    public boolean isBrandExist(String sku) {
        return brandRepository.findBrandBySlug(sku) != null;
    }

    public List<Brand> getActiveBrands() {
        return brandRepository.findAllBrands().stream()
                .filter(Brand::isActive)
                .toList();
    }
    public boolean isBrandActive(String slug) {
        return slug != null &&
                brandRepository.findAllBrands().stream()
                        .anyMatch(b -> b.getSlug().equals(slug) && b.isActive());
    }
}
