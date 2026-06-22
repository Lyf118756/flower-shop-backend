package com.flower.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class Order {
    private Integer id;
    private String orderNo;
    private Integer userId;
    private Integer flowerId;
    private Integer quantity;
    private BigDecimal totalPrice;
    private Integer status;  // 0-待支付 1-已支付 2-已发货 3-已完成 4-已取消
    private String receiverName;
    private String receiverPhone;
    private String receiverAddress;
    private LocalDateTime createdTime;
    private LocalDateTime updatedTime;
}