package com.ccyr.ciams.product;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


public interface ProductRepository  extends JpaRepository<Product, Long>{
    Page<Product> findByName(String name, Pageable pageable);
    Page<Product> findByNameContainingIgnoreCase(String name, Pageable pageable);
    Page<Product> findByModel(String model, Pageable pageable);
    // Page<Product> findByDepartmentId(Long departmentId, Pageable pageable);
    Page<Product> findByIsActive(boolean isActive, Pageable pageable);
    // Page<Product> findByIsActiveTrue(Pageable pageable);
    
    @Query ("""
            SELECT p FROM Product p
            WHERE (:isActive IS NULL OR  p.isActive = :isActive)
            AND (:search IS NULL OR LOWER(p.name) LIKE LOWER(CONCAT('%', :search, '%'))
                                 OR LOWER(p.model) LIKE LOWER(CONCAT('%', :search, '%')))
            """)
    Page<Product> searchProducts(
        @Param ("search") String search,
        @Param ("isActive") Boolean isActive,
        Pageable pageable
    );

    boolean existsByModelIgnoreCase(String model);
    
}
