package com.pigfollicle.db.controller;

import com.pigfollicle.db.entity.Pig;
import com.pigfollicle.db.service.PigService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 母猪信息控制器
 */
@RestController
@RequestMapping("/api/pigs")
@CrossOrigin(origins = "*")
public class PigController {

    @Autowired
    private PigService pigService;

    /**
     * 获取所有母猪
     */
    @GetMapping
    public ResponseEntity<List<Pig>> getAllPigs() {
        return ResponseEntity.ok(pigService.findAll());
    }

    /**
     * 根据ID获取母猪
     */
    @GetMapping("/{id}")
    public ResponseEntity<Pig> getPigById(@PathVariable Long id) {
        return pigService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * 根据编号获取母猪
     */
    @GetMapping("/number/{pigNumber}")
    public ResponseEntity<Pig> getPigByNumber(@PathVariable String pigNumber) {
        return pigService.findByPigNumber(pigNumber)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * 根据类型获取母猪
     */
    @GetMapping("/type/{pigType}")
    public ResponseEntity<List<Pig>> getPigsByType(@PathVariable Integer pigType) {
        return ResponseEntity.ok(pigService.findByPigType(pigType));
    }

    /**
     * 搜索母猪
     */
    @GetMapping("/search")
    public ResponseEntity<List<Pig>> searchPigs(@RequestParam String keyword) {
        return ResponseEntity.ok(pigService.search(keyword));
    }

    /**
     * 创建母猪
     */
    @PostMapping
    public ResponseEntity<Pig> createPig(@RequestBody Pig pig) {
        return ResponseEntity.ok(pigService.save(pig));
    }

    /**
     * 更新母猪
     */
    @PutMapping("/{id}")
    public ResponseEntity<Pig> updatePig(@PathVariable Long id, @RequestBody Pig pig) {
        pig.setId(id);
        return ResponseEntity.ok(pigService.save(pig));
    }

    /**
     * 删除母猪
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePig(@PathVariable Long id) {
        pigService.deleteById(id);
        return ResponseEntity.ok().build();
    }

    /**
     * 获取统计信息
     */
    @GetMapping("/stats/count")
    public ResponseEntity<Map<String, Long>> getStats() {
        Map<String, Long> stats = new HashMap<>();
        stats.put("total", pigService.count());
        stats.put("gilts", pigService.countByPigType(1));  // 后备母猪
        stats.put("sows", pigService.countByPigType(2));   // 经产母猪
        return ResponseEntity.ok(stats);
    }
}
