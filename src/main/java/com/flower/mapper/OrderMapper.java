package com.flower.mapper;

import com.flower.entity.Order;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface OrderMapper {
    
    @Insert("INSERT INTO `order`(order_no, user_id, flower_id, quantity, total_price, " +
            "receiver_name, receiver_phone, receiver_address) " +
            "VALUES(#{orderNo}, #{userId}, #{flowerId}, #{quantity}, #{totalPrice}, " +
            "#{receiverName}, #{receiverPhone}, #{receiverAddress})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Order order);
    
    @Select("SELECT * FROM `order` WHERE user_id = #{userId} ORDER BY created_time DESC")
    List<Order> findByUserId(@Param("userId") Integer userId);
    
    @Select("SELECT * FROM `order` WHERE order_no = #{orderNo}")
    Order findByOrderNo(@Param("orderNo") String orderNo);
    
    @Update("UPDATE `order` SET status = #{status} WHERE id = #{id}")
    int updateStatus(@Param("id") Integer id, @Param("status") Integer status);
    
    // ===== 以下是管理员方法 =====
    
    @Select("SELECT * FROM `order` ORDER BY created_time DESC")
    List<Order> findAll();
    
    @Select("SELECT * FROM `order` WHERE id = #{id}")
    Order findById(@Param("id") Integer id);
    
    @Update("UPDATE `order` SET status=#{status}, receiver_name=#{receiverName}, " +
            "receiver_phone=#{receiverPhone}, receiver_address=#{receiverAddress} WHERE id=#{id}")
    int update(Order order);
    
    @Delete("DELETE FROM `order` WHERE id = #{id}")
    int delete(@Param("id") Integer id);
}