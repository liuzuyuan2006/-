package com.pigfollicle.db.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 卵泡发育记录实体类
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "follicle_records")
public class FollicleRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 关联的母猪
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pig_id", nullable = false)
    private Pig pig;

    /**
     * 数据库类型：
     * 1-后备母猪自然发情周期
     * 2-经产母猪哺乳期及断奶后
     * 3-批次化后备母猪
     * 4-批次化经产母猪断奶后
     * 5-卵泡影像与解剖学对比
     */
    @Column(name = "database_type", nullable = false)
    private Integer databaseType;

    /**
     * 发育阶段/天数 (如 D1, D2, 断奶当天等)
     */
    @Column(name = "development_stage", nullable = false)
    private String developmentStage;

    /**
     * 左侧卵巢卵泡数量
     */
    @Column(name = "left_follicle_count")
    private Integer leftFollicleCount;

    /**
     * 左侧卵巢卵泡直径(mm)
     */
    @Column(name = "left_follicle_diameter")
    private Double leftFollicleDiameter;

    /**
     * 右侧卵巢卵泡数量
     */
    @Column(name = "right_follicle_count")
    private Integer rightFollicleCount;

    /**
     * 右侧卵巢卵泡直径(mm)
     */
    @Column(name = "right_follicle_diameter")
    private Double rightFollicleDiameter;

    /**
     * 优势卵泡直径(mm)
     */
    @Column(name = "dominant_follicle_diameter")
    private Double dominantFollicleDiameter;

    /**
     * 优势卵泡数量
     */
    @Column(name = "dominant_follicle_count")
    private Integer dominantFollicleCount;

    /**
     * 黄体数量
     */
    @Column(name = "corpus_luteum_count")
    private Integer corpusLuteumCount;

    /**
     * 卵巢大小 - 长度(mm)
     */
    @Column(name = "ovary_length")
    private Double ovaryLength;

    /**
     * 卵巢大小 - 宽度(mm)
     */
    @Column(name = "ovary_width")
    private Double ovaryWidth;

    /**
     * 卵巢大小 - 厚度(mm)
     */
    @Column(name = "ovary_thickness")
    private Double ovaryThickness;

    /**
     * B超影像路径
     */
    @Column(name = "ultrasound_image_path")
    private String ultrasoundImagePath;

    /**
     * 解剖学照片路径（对比数据库用）
     */
    @Column(name = "anatomy_image_path")
    private String anatomyImagePath;

    /**
     * 卵巢形态描述
     */
    @Column(name = "ovary_morphology")
    private String ovaryMorphology;

    /**
     * 卵泡形态描述
     */
    @Column(name = "follicle_morphology")
    private String follicleMorphology;

    /**
     * 记录时间
     */
    @Column(name = "record_time")
    private LocalDateTime recordTime;

    /**
     * 检查日期
     */
    @Column(name = "check_date")
    private LocalDate checkDate;

    /**
     * 操作人员
     */
    private String operator;

    /**
     * 备注
     */
    private String remark;
}
