package org.codewithsandesh.store.repository;



import org.codewithsandesh.store.entities.Products;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProductRepository extends JpaRepository<Products, Long> {
    @EntityGraph(attributePaths = "category")
    List<Products> findByCategoryId(Byte categoryId);

    @EntityGraph(attributePaths = "category")
    @Query("SELECT p FROM Products p")
    List<Products> findAllWithCategory();
}