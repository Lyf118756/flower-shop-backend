package com.flower.controller;

import com.flower.common.Result;
import com.flower.common.ResultCode;
import com.flower.entity.Flower;
import com.flower.entity.Order;
import com.flower.entity.User;
import com.flower.service.FlowerService;
import com.flower.service.OrderService;
import com.flower.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final FlowerService flowerService;
    private final OrderService orderService;
    private final UserService userService;

    // ========== 花材管理 ==========
    
    @GetMapping("/flowers")
    public Result<List<Flower>> getAllFlowers() {
        return Result.success(flowerService.findAll());
    }

    @GetMapping("/flowers/{id}")
    public Result<Flower> getFlowerById(@PathVariable Integer id) {
        Flower flower = flowerService.findById(id);
        if (flower == null) {
            return Result.error(ResultCode.NOT_FOUND, "花材不存在");
        }
        return Result.success(flower);
    }

    @PostMapping("/flowers")
    public Result<Flower> createFlower(@Valid @RequestBody Flower flower) {
        flowerService.createFlower(flower);
        return Result.success(flower);
    }

    @PutMapping("/flowers/{id}")
    public Result<Flower> updateFlower(@PathVariable Integer id, @Valid @RequestBody Flower flower) {
        flower.setId(id);
        flowerService.updateFlower(flower);
        return Result.success(flower);
    }

    @DeleteMapping("/flowers/{id}")
    public Result<Void> deleteFlower(@PathVariable Integer id) {
        flowerService.deleteFlower(id);
        return Result.success();
    }

    // ========== 订单管理 ==========

    @GetMapping("/orders")
    public Result<List<Order>> getAllOrders() {
        return Result.success(orderService.findAll());
    }

    @GetMapping("/orders/{id}")
    public Result<Order> getOrderById(@PathVariable Integer id) {
        Order order = orderService.findById(id);
        if (order == null) {
            return Result.error(ResultCode.NOT_FOUND, "订单不存在");
        }
        return Result.success(order);
    }

    @PutMapping("/orders/{id}")
    public Result<Order> updateOrder(@PathVariable Integer id, @Valid @RequestBody Order order) {
        order.setId(id);
        orderService.updateOrder(order);
        return Result.success(order);
    }

    @DeleteMapping("/orders/{id}")
    public Result<Void> deleteOrder(@PathVariable Integer id) {
        orderService.deleteOrder(id);
        return Result.success();
    }

    // ========== 用户管理 ==========

    @GetMapping("/users")
    public Result<List<User>> getAllUsers() {
        return Result.success(userService.findAll());
    }

    @GetMapping("/users/{id}")
    public Result<User> getUserById(@PathVariable Integer id) {
        User user = userService.findById(id);
        if (user == null) {
            return Result.error(ResultCode.NOT_FOUND, "用户不存在");
        }
        return Result.success(user);
    }

    @PutMapping("/users/{id}/role")
    public Result<Void> updateUserRole(@PathVariable Integer id, @RequestParam String role) {
        userService.updateUserRole(id, role);
        return Result.success();
    }

    @DeleteMapping("/users/{id}")
    public Result<Void> deleteUser(@PathVariable Integer id) {
        userService.deleteUser(id);
        return Result.success();
    }

    // ========== 系统配置 ==========

    @GetMapping("/config")
    public Result<SystemConfig> getSystemConfig() {
        return Result.success(SystemConfig.getDefaultConfig());
    }

    @PutMapping("/config")
    public Result<SystemConfig> updateSystemConfig(@RequestBody SystemConfig config) {
        // 这里可以保存到数据库或配置文件
        return Result.success(config);
    }

    // 系统配置类
    public static class SystemConfig {
        private String siteName = "🌸 花店管理系统";
        private String siteDescription = "用心传递每一份美好";
        private String contactPhone = "400-888-8888";
        private String contactEmail = "service@flowershop.com";
        private String address = "北京市朝阳区花店路1号";
        private Integer deliveryFee = 15;
        private Integer freeShippingThreshold = 199;
        private String businessHours = "9:00 - 21:00";

        // getters and setters
        public String getSiteName() { return siteName; }
        public void setSiteName(String siteName) { this.siteName = siteName; }
        public String getSiteDescription() { return siteDescription; }
        public void setSiteDescription(String siteDescription) { this.siteDescription = siteDescription; }
        public String getContactPhone() { return contactPhone; }
        public void setContactPhone(String contactPhone) { this.contactPhone = contactPhone; }
        public String getContactEmail() { return contactEmail; }
        public void setContactEmail(String contactEmail) { this.contactEmail = contactEmail; }
        public String getAddress() { return address; }
        public void setAddress(String address) { this.address = address; }
        public Integer getDeliveryFee() { return deliveryFee; }
        public void setDeliveryFee(Integer deliveryFee) { this.deliveryFee = deliveryFee; }
        public Integer getFreeShippingThreshold() { return freeShippingThreshold; }
        public void setFreeShippingThreshold(Integer freeShippingThreshold) { this.freeShippingThreshold = freeShippingThreshold; }
        public String getBusinessHours() { return businessHours; }
        public void setBusinessHours(String businessHours) { this.businessHours = businessHours; }

        public static SystemConfig getDefaultConfig() {
            return new SystemConfig();
        }
    }
}