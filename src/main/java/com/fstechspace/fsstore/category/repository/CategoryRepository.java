package com.fstechspace.fsstore.category.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.fstechspace.fsstore.category.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    boolean existsByNameIgnoreCase(String name);

    boolean existsByNameIgnoreCaseAndIdNot(String name, Long id);

}
