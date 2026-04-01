package com.pigfollicle.db.repository;

import com.pigfollicle.db.entity.DatabaseCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * 数据库分类数据访问层
 */
@Repository
public interface DatabaseCategoryRepository extends JpaRepository<DatabaseCategory, Long> {

    /**
     * 根据分类编码查询
     */
    Optional<DatabaseCategory> findByCategoryCode(Integer categoryCode);

    /**
     * 根据分类名称查询
     */
    Optional<DatabaseCategory> findByCategoryName(String categoryName);

    /**
     * 检查分类编码是否存在
     */
    boolean existsByCategoryCode(Integer categoryCode);
}
