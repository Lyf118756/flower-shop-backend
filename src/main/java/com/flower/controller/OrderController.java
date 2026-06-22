package com.flower.controller;

import com.flower.common.Result;
import com.flower.dto.OrderCreateRequest;
import com.flower.entity.Order;
import com.flower.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;
    
    @PostMapping
    public Result<Order> create(@Validated @RequestBody OrderCreateRequest request,
                                HttpServletRequest httpRequest) {
        Integer userId = (Integer) httpRequest.getAttribute("userId");
        Order order = orderService.createOrder(userId, request);
        return Result.success(order);
    }
    
    @GetMapping
    public Result<List<Order>> list(HttpServletRequest httpRequest) {
        Integer userId = (Integer) httpRequest.getAttribute("userId");
        return Result.success(orderService.getUserOrders(userId));
    }
    
    @GetMapping("/{orderNo}")
    public Result<Order> detail(@PathVariable String orderNo) {
        Order order = orderService.findByOrderNo(orderNo);
        if (order == null) {
            return Result.error(404, "订单不存在");
        }
        return Result.success(order);
    }
    
    @PutMapping("/{orderId}/status")
    public Result<Void> updateStatus(@PathVariable Integer orderId,
                                     @RequestParam Integer status) {
        int updated = orderService.updateStatus(orderId, status);
        if (updated == 0) {
            return Result.error(404, "订单不存在");
        }
        return Result.success();
    }
}