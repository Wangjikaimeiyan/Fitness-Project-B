package com.fitness.app.mapper;

import com.fitness.pojo.Item.FoodCard;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ItemMapper {

    //    查询食物实体卡片
    @Select("SELECT * FROM t_food_card WHERE id = #{id}")
    FoodCard getFoodCardById(Long id);

    /**
     * 获取所有食物实体卡片
     * @return 食物实体卡片列表
     */
    @Select("SELECT * FROM t_food_card")
    List<FoodCard> getAllFoodCards();
}
