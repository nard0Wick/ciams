package com.ccyr.ciams.user;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;


public interface UserRepository extends JpaRepository<User, Long>{
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
    // Page<User> findByRole(String role, Pageable pageable);
    // Page<User> findByBuildingId(Long buildingId, Pageable pageable);
    // Page<User> findByIsActive(boolean isActive, Pageable pageable);
    @Query("""
            SELECT u FROM User u
            WHERE (:role IS NULL OR u.role = :role)
            AND (:buildingId IS NULL OR u.building.id = :buildingId)
            AND (:isActive IS NULL OR u.isActive = :isActive)
            AND (:search IS NULL OR LOWER(u.name) LIKE LOWER(CONCAT('%', :search, '%'))
                                 OR LOWER(u.lastName) LIKE LOWER(CONCAT('%', :search, '%'))
                                 OR LOWER(u.email) LIKE LOWER(CONCAT('%', :search, '%')))
            """)
    Page<User> searchUsers(
        @Param ("role") Role role,
        @Param ("buildingId") Long buildingId,
        @Param ("isActive") Boolean isActive,
        @Param ("search") String search,
        Pageable pageable
    );
}
