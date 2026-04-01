package com.pigfollicle.db.repository;

import com.pigfollicle.db.entity.FollicleRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 卵泡发育记录数据访问层
 */
@Repository
public interface FollicleRecordRepository extends JpaRepository<FollicleRecord, Long> {

    /**
     * 根据母猪ID查询记录
     */
    List<FollicleRecord> findByPigId(Long pigId);

    /**
     * 根据数据库类型查询
     */
    List<FollicleRecord> findByDatabaseType(Integer databaseType);

    /**
     * 根据数据库类型和发育阶段查询
     */
    List<FollicleRecord> findByDatabaseTypeAndDevelopmentStage(Integer databaseType, String developmentStage);

    /**
     * 根据优势卵泡直径范围查询
     */
    @Query("SELECT f FROM FollicleRecord f WHERE f.dominantFollicleDiameter BETWEEN :minDiameter AND :maxDiameter")
    List<FollicleRecord> findByDominantFollicleDiameterRange(
            @Param("minDiameter") Double minDiameter,
            @Param("maxDiameter") Double maxDiameter);

    /**
     * 多条件查询
     */
    @Query("SELECT f FROM FollicleRecord f WHERE " +
            "(:databaseType IS NULL OR f.databaseType = :databaseType) AND " +
            "(:developmentStage IS NULL OR f.developmentStage = :developmentStage) AND " +
            "(:minDiameter IS NULL OR f.dominantFollicleDiameter >= :minDiameter) AND " +
            "(:maxDiameter IS NULL OR f.dominantFollicleDiameter <= :maxDiameter)")
    List<FollicleRecord> searchByConditions(
            @Param("databaseType") Integer databaseType,
            @Param("developmentStage") String developmentStage,
            @Param("minDiameter") Double minDiameter,
            @Param("maxDiameter") Double maxDiameter);

    /**
     * 统计某数据库类型的记录数
     */
    long countByDatabaseType(Integer databaseType);

    /**
     * 根据母猪ID和数据库类型查询
     */
    List<FollicleRecord> findByPigIdAndDatabaseType(Long pigId, Integer databaseType);
}
