package com.pigfollicle.db.repository;

import com.pigfollicle.db.entity.Pig;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * 母猪信息数据访问层
 */
@Repository
public interface PigRepository extends JpaRepository<Pig, Long> {

    /**
     * 根据母猪编号查询
     */
    Optional<Pig> findByPigNumber(String pigNumber);

    /**
     * 根据母猪类型查询
     */
    List<Pig> findByPigType(Integer pigType);

    /**
     * 根据品种查询
     */
    List<Pig> findByBreedContaining(String breed);

    /**
     * 根据编号模糊查询
     */
    @Query("SELECT p FROM Pig p WHERE p.pigNumber LIKE %:keyword% OR p.breed LIKE %:keyword%")
    List<Pig> searchByKeyword(@Param("keyword") String keyword);

    /**
     * 统计母猪数量
     */
    long countByPigType(Integer pigType);
}
