package com.flower.service;

import com.flower.entity.Flower;
import com.flower.mapper.FlowerMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FlowerService {
    
    @Autowired
    private FlowerMapper flowerMapper;
    
    public List<Flower> findAll() {
        return flowerMapper.findAll();
    }
    
    public Flower findById(Integer id) {
        return flowerMapper.findById(id);
    }
    
    public List<Flower> search(String keyword) {
        return flowerMapper.search(keyword);
    }
    
    public boolean deductStock(Integer id, Integer quantity) {
        return flowerMapper.deductStock(id, quantity) > 0;
    }
    
    // 新增管理方法
    public void createFlower(Flower flower) {
        flowerMapper.insert(flower);
    }
    
    public void updateFlower(Flower flower) {
        flowerMapper.update(flower);
    }
    
    public void deleteFlower(Integer id) {
        flowerMapper.delete(id);
    }
}