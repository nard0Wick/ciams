package com.ccyr.ciams.building;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface BuildingRepository extends JpaRepository<Building, Long> {

    Optional<Building> findByIsMainTrue();

    @Query("""
            SELECT b from Building b
            WHERE (:isActive is NULL OR b.isActive = :isActive)
            AND (:search is NULL OR LOWER(b.name) LIKE LOWER(CONCAT('%', :search, '%'))
            AND (:isMain is NULL OR b.isMain = :isMain))
            """)
    Page<Building> searchBuildings(
            @Param("isActive") Boolean isActive,
            @Param("search") String search,
            @Param("isMain") Boolean isMain,
            Pageable pageable
        );

    boolean existsByName(String name);

    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Query("""
        UPDATE Building b
        SET b.isMain = CASE
            WHEN b.id = :id THEN TRUE
            ELSE FALSE
        END
        WHERE b.isMain = TRUE OR b.id = :id
    """)
    void setIsMainById(@Param("id") Long id);
}
