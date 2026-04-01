package com.pigfollicle.db;

import com.pigfollicle.db.service.DatabaseCategoryService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

/**
 * 批次化母猪卵泡发育B超影像数据库应用启动类
 */
@SpringBootApplication
public class PigFollicleDbApplication {

    public static void main(String[] args) {
        SpringApplication.run(PigFollicleDbApplication.class, args);
    }

    /**
     * 应用启动时初始化默认数据
     */
    @Bean
    public CommandLineRunner initData(DatabaseCategoryService categoryService) {
        return args -> {
            // 初始化数据库分类
            categoryService.initDefaultCategories();
            System.out.println("数据库分类初始化完成！");
        };
    }
}
