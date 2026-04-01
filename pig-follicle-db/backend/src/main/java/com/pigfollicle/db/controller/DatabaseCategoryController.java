package com.pigfollicle.db.controller;

import com.pigfollicle.db.entity.DatabaseCategory;
import com.pigfollicle.db.service.DatabaseCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 数据库分类控制器
 */
@RestController
@RequestMapping("/api/categories")
@CrossOrigin(origins = "*")
public class DatabaseCategoryController {

    @Autowired
    private DatabaseCategoryService databaseCategoryService;

    /**
     * 获取所有分类
     */
    @GetMapping
    public ResponseEntity<List<DatabaseCategory>> getAllCategories() {
        return ResponseEntity.ok(databaseCategoryService.findAll());
    }

    /**
     * 根据ID获取分类
     */
    @GetMapping("/{id}")
    public ResponseEntity<DatabaseCategory> getCategoryById(@PathVariable Long id) {
        return databaseCategoryService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * 根据分类编码获取分类
     */
    @GetMapping("/code/{categoryCode}")
    public ResponseEntity<DatabaseCategory> getCategoryByCode(@PathVariable Integer categoryCode) {
        return databaseCategoryService.findByCategoryCode(categoryCode)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * 创建分类
     */
    @PostMapping
    public ResponseEntity<DatabaseCategory> createCategory(@RequestBody DatabaseCategory category) {
        return ResponseEntity.ok(databaseCategoryService.save(category));
    }

    /**
     * 更新分类
     */
    @PutMapping("/{id}")
    public ResponseEntity<DatabaseCategory> updateCategory(@PathVariable Long id, @RequestBody DatabaseCategory category) {
        category.setId(id);
        return ResponseEntity.ok(databaseCategoryService.save(category));
    }

    /**
     * 删除分类
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id) {
        databaseCategoryService.deleteById(id);
        return ResponseEntity.ok().build();
    }

    /**
     * 初始化默认分类数据
     */
    @PostMapping("/init")
    public ResponseEntity<String> initCategories() {
        databaseCategoryService.initDefaultCategories();
        return ResponseEntity.ok("分类数据初始化成功");
    }
}
