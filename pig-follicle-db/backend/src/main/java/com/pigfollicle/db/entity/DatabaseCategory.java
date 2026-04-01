package com.pigfollicle.db.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

/**
 * 数据库分类实体类
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "database_categories")
public class DatabaseCategory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 分类编码
     * 1-后备母猪自然发情周期
     * 2-经产母猪哺乳期及断奶后
     * 3-批次化后备母猪
     * 4-批次化经产母猪断奶后
     * 5-卵泡影像与解剖学对比
     */
    @Column(name = "category_code", nullable = false, unique = true)
    private Integer categoryCode;

    /**
     * 分类名称
     */
    @Column(name = "category_name", nullable = false)
    private String categoryName;

    /**
     * 分类描述
     */
    private String description;

    /**
     * 数据记录数量
     */
    @Column(name = "record_count")
    private Integer recordCount;

    /**
     * 母猪数量
     */
    @Column(name = "pig_count")
    private Integer pigCount;

    /**
     * 创建时间
     */
    @Column(name = "create_time")
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @Column(name = "update_time")
    private LocalDateTime updateTime;

    /**
     * 排序号
     */
    @Column(name = "sort_order")
    private Integer sortOrder;
}
