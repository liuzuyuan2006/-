package com.pigfollicle.db.service;

import com.pigfollicle.db.entity.FollicleRecord;
import com.pigfollicle.db.repository.FollicleRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * 卵泡发育记录服务类
 */
@Service
public class FollicleRecordService {

    @Autowired
    private FollicleRecordRepository follicleRecordRepository;

    /**
     * 获取所有记录
     */
    public List<FollicleRecord> findAll() {
        return follicleRecordRepository.findAll();
    }

    /**
     * 根据ID查询记录
     */
    public Optional<FollicleRecord> findById(Long id) {
        return follicleRecordRepository.findById(id);
    }

    /**
     * 根据母猪ID查询记录
     */
    public List<FollicleRecord> findByPigId(Long pigId) {
        return follicleRecordRepository.findByPigId(pigId);
    }

    /**
     * 根据数据库类型查询
     */
    public List<FollicleRecord> findByDatabaseType(Integer databaseType) {
        return follicleRecordRepository.findByDatabaseType(databaseType);
    }

    /**
     * 根据数据库类型和发育阶段查询
     */
    public List<FollicleRecord> findByDatabaseTypeAndDevelopmentStage(Integer databaseType, String developmentStage) {
        return follicleRecordRepository.findByDatabaseTypeAndDevelopmentStage(databaseType, developmentStage);
    }

    /**
     * 根据卵泡直径范围查询
     */
    public List<FollicleRecord> findByDominantFollicleDiameterRange(Double minDiameter, Double maxDiameter) {
        return follicleRecordRepository.findByDominantFollicleDiameterRange(minDiameter, maxDiameter);
    }

    /**
     * 多条件搜索
     */
    public List<FollicleRecord> searchByConditions(Integer databaseType, String developmentStage, 
                                                    Double minDiameter, Double maxDiameter) {
        return follicleRecordRepository.searchByConditions(databaseType, developmentStage, minDiameter, maxDiameter);
    }

    /**
     * 保存记录
     */
    public FollicleRecord save(FollicleRecord record) {
        return follicleRecordRepository.save(record);
    }

    /**
     * 批量保存记录
     */
    public List<FollicleRecord> saveAll(List<FollicleRecord> records) {
        return follicleRecordRepository.saveAll(records);
    }

    /**
     * 删除记录
     */
    public void deleteById(Long id) {
        follicleRecordRepository.deleteById(id);
    }

    /**
     * 统计记录数
     */
    public long count() {
        return follicleRecordRepository.count();
    }

    /**
     * 按数据库类型统计记录数
     */
    public long countByDatabaseType(Integer databaseType) {
        return follicleRecordRepository.countByDatabaseType(databaseType);
    }
}
