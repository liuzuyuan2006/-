package com.pigfollicle.db.service;

import com.pigfollicle.db.entity.DatabaseCategory;
import com.pigfollicle.db.repository.DatabaseCategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * 数据库分类服务类
 */
@Service
public class DatabaseCategoryService {

    @Autowired
    private DatabaseCategoryRepository databaseCategoryRepository;

    /**
     * 获取所有分类
     */
    public List<DatabaseCategory> findAll() {
        return databaseCategoryRepository.findAll();
    }

    /**
     * 根据ID查询分类
     */
    public Optional<DatabaseCategory> findById(Long id) {
        return databaseCategoryRepository.findById(id);
    }

    /**
     * 根据分类编码查询
     */
    public Optional<DatabaseCategory> findByCategoryCode(Integer categoryCode) {
        return databaseCategoryRepository.findByCategoryCode(categoryCode);
    }

    /**
     * 保存分类
     */
    public DatabaseCategory save(DatabaseCategory category) {
        if (category.getCreateTime() == null) {
            category.setCreateTime(LocalDateTime.now());
        }
        category.setUpdateTime(LocalDateTime.now());
        return databaseCategoryRepository.save(category);
    }

    /**
     * 删除分类
     */
    public void deleteById(Long id) {
        databaseCategoryRepository.deleteById(id);
    }

    /**
     * 初始化默认分类数据
     */
    public void initDefaultCategories() {
        String[][] categories = {
            {"1", "后备母猪自然发情周期", "记录后备母猪从D1到D21的发情周期卵泡发育全过程"},
            {"2", "经产母猪哺乳期及断奶后", "记录经产母猪哺乳期和断奶后的卵泡发育变化"},
            {"3", "批次化后备母猪", "记录停喂烯丙孕素后备母猪的卵泡发育过程"},
            {"4", "批次化经产母猪断奶后", "记录批次化经产母猪断奶后的卵泡发育规律"},
            {"5", "卵泡影像与解剖学对比", "对比B超影像与解剖学特征，建立影像标准"}
        };

        for (String[] cat : categories) {
            Integer code = Integer.parseInt(cat[0]);
            if (!databaseCategoryRepository.existsByCategoryCode(code)) {
                DatabaseCategory category = new DatabaseCategory();
                category.setCategoryCode(code);
                category.setCategoryName(cat[1]);
                category.setDescription(cat[2]);
                category.setCreateTime(LocalDateTime.now());
                category.setUpdateTime(LocalDateTime.now());
                category.setSortOrder(code);
                databaseCategoryRepository.save(category);
            }
        }
    }
}
