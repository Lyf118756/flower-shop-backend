package com.flower.service;

import com.flower.entity.Flower;
import com.flower.entity.Order;
import com.flower.dto.OrderCreateRequest;
import com.flower.mapper.OrderMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;

@Service
public class OrderService {
    
    @Autowired
    private OrderMapper orderMapper;
    
    @Autowired
    private FlowerService flowerService;
    
    private String generateOrderNo() {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss")) 
                + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
    }
    
    @Transactional(rollbackFor = Exception.class)
    public Order createOrder(Integer userId, OrderCreateRequest request) {
        Flower flower = flowerService.findById(request.getFlowerId());
        if (flower == null) {
            throw new RuntimeException("花材不存在");
        }
        if (flower.getStock() < request.getQuantity()) {
            throw new RuntimeException("库存不足，当前库存：" + flower.getStock());
        }
        
        boolean deducted = flowerService.deductStock(request.getFlowerId(), request.getQuantity());
        if (!deducted) {
            throw new RuntimeException("库存扣减失败，请重试");
        }
        
        Order order = new Order();
        order.setOrderNo(generateOrderNo());
        order.setUserId(userId);
        order.setFlowerId(request.getFlowerId());
        order.setQuantity(request.getQuantity());
        order.setTotalPrice(flower.getPrice().multiply(BigDecimal.valueOf(request.getQuantity())));
        order.setStatus(0);
        order.setReceiverName(request.getReceiverName());
        order.setReceiverPhone(request.getReceiverPhone());
        order.setReceiverAddress(request.getReceiverAddress());
        
        orderMapper.insert(order);
        return order;
    }
    
    public List<Order> getUserOrders(Integer userId) {
        return orderMapper.findByUserId(userId);
    }
    
    public Order findByOrderNo(String orderNo) {
        return orderMapper.findByOrderNo(orderNo);
    }
    
    public int updateStatus(Integer orderId, Integer status) {
        return orderMapper.updateStatus(orderId, status);
    }
    
    // 新增管理方法
    public List<Order> findAll() {
        return orderMapper.findAll();
    }
    
    public Order findById(Integer id) {
        return orderMapper.findById(id);
    }
    
    public void updateOrder(Order order) {
        orderMapper.update(order);
    }
    
    public void deleteOrder(Integer id) {
        orderMapper.delete(id);
    }
}