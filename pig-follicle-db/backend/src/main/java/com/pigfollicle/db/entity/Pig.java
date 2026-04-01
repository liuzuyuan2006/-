package com.pigfollicle.db.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDate;
import java.util.List;

/**
 * 母猪信息实体类
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "pigs")
public class Pig {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 母猪编号
     */
    @Column(name = "pig_number", nullable = false, unique = true)
    private String pigNumber;

    /**
     * 母猪类型：1-后备母猪，2-经产母猪
     */
    @Column(name = "pig_type", nullable = false)
    private Integer pigType;

    /**
     * 品种
     */
    private String breed;

    /**
     * 日龄/胎次
     */
    @Column(name = "age_or_parity")
    private String ageOrParity;

    /**
     * 体重(kg)
     */
    private Double weight;

    /**
     * 背膘厚度(mm)
     */
    @Column(name = "backfat_thickness")
    private Double backfatThickness;

    /**
     * 创建时间
     */
    @Column(name = "create_time")
    private LocalDate createTime;

    /**
     * 备注
     */
    private String remark;

    /**
     * 关联的卵泡记录
     */
    @OneToMany(mappedBy = "pig", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<FollicleRecord> follicleRecords;
}
