package com.ccyr.ciams.department;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface DepartmentRepository extends JpaRepository<Department, Long>{
    
    List<Department> findByName(String name);
    //@Query ("SELECT d FROM Department d WHERE d.building.id = :id")
    // List<Department> findByBuildingId(Long buildingId);
    //@Query("SELECT d FROM Department d WHERE d.building.id = :id AND d.name = :name")
    @Query("""
            SELECT d from Department d 
            WHERE (:buildingId IS NULL OR d.building.id = :buildingId)
            AND (:name IS NULL OR LOWER(d.name) LIKE LOWER(CONCAT('%', :name, '%')))
            """)
    Page<Department> findByBuildingIdAndName(
        @Param("buildingId") Long buildingId, 
        @Param("name") String name,
        Pageable pageable
    );
    @Query("""
        SELECT CASE WHEN COUNT(d) > 0 THEN true ELSE false END
        FROM Department d 
        WHERE LOWER(d.name) = LOWER(:name) AND d.building.id = :buildingId 
        """)
    boolean existsByBuildingIdAndName (@Param ("buildingId")Long buildingId, @Param("name")String name);

    boolean existsByIdAndIsActiveTrue(Long id);
}
