package com.flower.dto;

import lombok.Data;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
public class OrderCreateRequest {
    @NotNull(message = "花材ID不能为空")
    private Integer flowerId;
    @NotNull(message = "数量不能为空")
    @Min(value = 1, message = "数量至少为1")
    private Integer quantity;
    @NotBlank(message = "收货人不能为空")
    private String receiverName;
    @NotBlank(message = "联系电话不能为空")
    private String receiverPhone;
    @NotBlank(message = "收货地址不能为空")
    private String receiverAddress;
}