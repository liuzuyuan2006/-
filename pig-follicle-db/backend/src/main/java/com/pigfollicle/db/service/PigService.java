package com.pigfollicle.db.service;

import com.pigfollicle.db.entity.Pig;
import com.pigfollicle.db.repository.PigRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * 母猪信息服务类
 */
@Service
public class PigService {

    @Autowired
    private PigRepository pigRepository;

    /**
     * 获取所有母猪
     */
    public List<Pig> findAll() {
        return pigRepository.findAll();
    }

    /**
     * 根据ID查询母猪
     */
    public Optional<Pig> findById(Long id) {
        return pigRepository.findById(id);
    }

    /**
     * 根据编号查询母猪
     */
    public Optional<Pig> findByPigNumber(String pigNumber) {
        return pigRepository.findByPigNumber(pigNumber);
    }

    /**
     * 根据类型查询母猪
     */
    public List<Pig> findByPigType(Integer pigType) {
        return pigRepository.findByPigType(pigType);
    }

    /**
     * 搜索母猪
     */
    public List<Pig> search(String keyword) {
        return pigRepository.searchByKeyword(keyword);
    }

    /**
     * 保存母猪
     */
    public Pig save(Pig pig) {
        return pigRepository.save(pig);
    }

    /**
     * 删除母猪
     */
    public void deleteById(Long id) {
        pigRepository.deleteById(id);
    }

    /**
     * 统计母猪数量
     */
    public long count() {
        return pigRepository.count();
    }

    /**
     * 按类型统计母猪数量
     */
    public long countByPigType(Integer pigType) {
        return pigRepository.countByPigType(pigType);
    }
}
