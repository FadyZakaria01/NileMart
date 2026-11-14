package org.route.repository;

import org.route.model.Brand;
import org.route.model.Category;

import java.util.List;

public interface BrandRepository {
    List<Brand> findAllBrands();

    Brand findBrandBySlug(String slug);

    void saveBrand(Brand brand);
}
