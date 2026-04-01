package com.pigfollicle.db.controller;

import com.pigfollicle.db.entity.FollicleRecord;
import com.pigfollicle.db.service.FollicleRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 卵泡发育记录控制器
 */
@RestController
@RequestMapping("/api/follicle-records")
@CrossOrigin(origins = "*")
public class FollicleRecordController {

    @Autowired
    private FollicleRecordService follicleRecordService;

    /**
     * 获取所有记录
     */
    @GetMapping
    public ResponseEntity<List<FollicleRecord>> getAllRecords() {
        return ResponseEntity.ok(follicleRecordService.findAll());
    }

    /**
     * 根据ID获取记录
     */
    @GetMapping("/{id}")
    public ResponseEntity<FollicleRecord> getRecordById(@PathVariable Long id) {
        return follicleRecordService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * 根据母猪ID获取记录
     */
    @GetMapping("/pig/{pigId}")
    public ResponseEntity<List<FollicleRecord>> getRecordsByPigId(@PathVariable Long pigId) {
        return ResponseEntity.ok(follicleRecordService.findByPigId(pigId));
    }

    /**
     * 根据数据库类型获取记录
     */
    @GetMapping("/database-type/{databaseType}")
    public ResponseEntity<List<FollicleRecord>> getRecordsByDatabaseType(@PathVariable Integer databaseType) {
        return ResponseEntity.ok(follicleRecordService.findByDatabaseType(databaseType));
    }

    /**
     * 根据数据库类型和发育阶段获取记录
     */
    @GetMapping("/database-type/{databaseType}/stage/{developmentStage}")
    public ResponseEntity<List<FollicleRecord>> getRecordsByTypeAndStage(
            @PathVariable Integer databaseType,
            @PathVariable String developmentStage) {
        return ResponseEntity.ok(follicleRecordService.findByDatabaseTypeAndDevelopmentStage(databaseType, developmentStage));
    }

    /**
     * 根据卵泡直径范围查询
     */
    @GetMapping("/diameter-range")
    public ResponseEntity<List<FollicleRecord>> getRecordsByDiameterRange(
            @RequestParam Double minDiameter,
            @RequestParam Double maxDiameter) {
        return ResponseEntity.ok(follicleRecordService.findByDominantFollicleDiameterRange(minDiameter, maxDiameter));
    }

    /**
     * 多条件搜索
     */
    @GetMapping("/search")
    public ResponseEntity<List<FollicleRecord>> searchRecords(
            @RequestParam(required = false) Integer databaseType,
            @RequestParam(required = false) String developmentStage,
            @RequestParam(required = false) Double minDiameter,
            @RequestParam(required = false) Double maxDiameter) {
        return ResponseEntity.ok(follicleRecordService.searchByConditions(databaseType, developmentStage, minDiameter, maxDiameter));
    }

    /**
     * 创建记录
     */
    @PostMapping
    public ResponseEntity<FollicleRecord> createRecord(@RequestBody FollicleRecord record) {
        return ResponseEntity.ok(follicleRecordService.save(record));
    }

    /**
     * 批量创建记录
     */
    @PostMapping("/batch")
    public ResponseEntity<List<FollicleRecord>> createRecords(@RequestBody List<FollicleRecord> records) {
        return ResponseEntity.ok(follicleRecordService.saveAll(records));
    }

    /**
     * 更新记录
     */
    @PutMapping("/{id}")
    public ResponseEntity<FollicleRecord> updateRecord(@PathVariable Long id, @RequestBody FollicleRecord record) {
        record.setId(id);
        return ResponseEntity.ok(follicleRecordService.save(record));
    }

    /**
     * 删除记录
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRecord(@PathVariable Long id) {
        follicleRecordService.deleteById(id);
        return ResponseEntity.ok().build();
    }

    /**
     * 获取统计信息
     */
    @GetMapping("/stats/count")
    public ResponseEntity<Map<String, Long>> getStats() {
        Map<String, Long> stats = new HashMap<>();
        stats.put("total", follicleRecordService.count());
        stats.put("type1", follicleRecordService.countByDatabaseType(1));
        stats.put("type2", follicleRecordService.countByDatabaseType(2));
        stats.put("type3", follicleRecordService.countByDatabaseType(3));
        stats.put("type4", follicleRecordService.countByDatabaseType(4));
        stats.put("type5", follicleRecordService.countByDatabaseType(5));
        return ResponseEntity.ok(stats);
    }
}
