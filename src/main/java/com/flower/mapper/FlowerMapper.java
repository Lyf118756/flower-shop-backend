package com.flower.mapper;

import com.flower.entity.Flower;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface FlowerMapper {
    
    @Select("SELECT * FROM flower")
    List<Flower> findAll();
    
    @Select("SELECT * FROM flower WHERE id = #{id}")
    Flower findById(@Param("id") Integer id);
    
    @Select("SELECT * FROM flower WHERE name LIKE CONCAT('%', #{keyword}, '%')")
    List<Flower> search(@Param("keyword") String keyword);
    
    @Update("UPDATE flower SET stock = stock - #{quantity} WHERE id = #{id} AND stock >= #{quantity}")
    int deductStock(@Param("id") Integer id, @Param("quantity") Integer quantity);
    
    // ===== 管理员方法 =====
    
    @Insert("INSERT INTO flower(name, category, price, stock, description, image_url) " +
            "VALUES(#{name}, #{category}, #{price}, #{stock}, #{description}, #{imageUrl})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Flower flower);
    
    @Update("UPDATE flower SET name=#{name}, category=#{category}, price=#{price}, " +
            "stock=#{stock}, description=#{description}, image_url=#{imageUrl} WHERE id=#{id}")
    int update(Flower flower);
    
    @Delete("DELETE FROM flower WHERE id = #{id}")
    int delete(@Param("id") Integer id);
}