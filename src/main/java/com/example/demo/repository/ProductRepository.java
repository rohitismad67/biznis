package com.example.demo.repository;

import com.example.demo.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // For searching specific items in the master list, ignoring spaces and case
    @Query("SELECT p FROM Product p WHERE LOWER(REPLACE(p.name, ' ', '')) LIKE LOWER(CONCAT('%', REPLACE(:name, ' ', ''), '%'))")
    List<Product> findByNameContainingIgnoreCaseIgnoreSpaces(@Param("name") String name);

    // Filter by category (e.g., all "Agricultural" products)
    List<Product> findByCategoryId(Long categoryId);
}
