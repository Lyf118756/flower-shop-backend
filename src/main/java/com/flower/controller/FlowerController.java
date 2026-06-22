package com.flower.controller;

import com.flower.common.Result;
import com.flower.entity.Flower;
import com.flower.service.FlowerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/flowers")
@RequiredArgsConstructor
public class FlowerController {
    private final FlowerService flowerService;
    
    @GetMapping
    public Result<List<Flower>> list(@RequestParam(required = false) String keyword) {
        if (keyword != null && !keyword.isEmpty()) {
            return Result.success(flowerService.search(keyword));
        }
        return Result.success(flowerService.findAll());
    }
    
    @GetMapping("/{id}")
    public Result<Flower> detail(@PathVariable Integer id) {
        Flower flower = flowerService.findById(id);
        if (flower == null) {
            return Result.error(404, "花材不存在");
        }
        return Result.success(flower);
    }
}