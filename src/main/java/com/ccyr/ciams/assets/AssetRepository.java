package com.ccyr.ciams.assets;

import java.util.Collection;
import java.util.List;

// import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface AssetRepository extends JpaRepository<Asset, Long> {
        boolean existsBySn(String sn);

        @Query("SELECT a.sn FROM Asset a WHERE LOWER(a.sn) IN :sns")
        List<String> findExistingSnsBySnInIgnoreCase(@Param("sns") Collection<String> normalizedSns);

        @Modifying(flushAutomatically = true, clearAutomatically = true)
        @Query("""
                        UPDATE Asset a
                        SET a.assetStatus = :targetStatus
                        WHERE a.product.id = :productId
                        AND a.assetStatus = :currentStatus
                        """)
        int updateProductAssetStatus(
                        @Param("productId") Long productId,
                        @Param("currentStatus") AssetStatus currentStatus,
                        @Param("targetStatus") AssetStatus targetStatus);

        // @Query("""
        // SELECT a
        // FROM Asset a
        // JOIN FETCH a.department d
        // JOIN FETCH a.building b
        // WHERE a.product.id = :productId
        // """)
        // --> For multiple nested collections such as this case join fetch is not efficient.
        // Also it's well known that count function can become resource expensive on large tables.
        @EntityGraph(attributePaths = { "department", "department.building" })
        Slice<Asset> findByProductId(@Param("productId") Long productId, Pageable pageable);
}
