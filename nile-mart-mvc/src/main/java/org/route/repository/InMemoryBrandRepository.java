package org.route.repository;

import jakarta.annotation.PostConstruct;
import org.route.model.Brand;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
@Repository
public class InMemoryBrandRepository implements BrandRepository {

    List<Brand> brands = new ArrayList<>();

    @PostConstruct
    public void init() {
        brands.add(Brand.builder()
                .name("Samsung")
                .slug("samsung")
                .active(true)
                .build());

        brands.add(Brand.builder()
                .name("Asus")
                .slug("asus")
                .active(true)
                .build());

        brands.add(Brand.builder()
                .name("Anker")
                .slug("anker")
                .active(true)
                .build());

        brands.add(Brand.builder()
                .name("Tefal")
                .slug("tefal")
                .active(true)
                .build());

        brands.add(Brand.builder()
                .name("Old Brand")
                .slug("old-brand")
                .active(false)
                .build());
    }

    @Override
    public List<Brand> findAllBrands() {
        return brands;
    }

    @Override
    public Brand findBrandBySlug(String slug) {
        for (Brand brand : brands) {
            if (brand.getSlug().equals(slug)) {
                return brand;
            }
        }
        return null;
    }

    @Override
    public void saveBrand(Brand brand) {
        brands.add(brand);
    }
}
