package com.fitness.app.mapper;

import com.fitness.pojo.Item.FoodCard;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface ItemMapper {

    //    查询食物实体卡片
    @Select("SELECT * FROM t_food_card WHERE id = #{id}")
    FoodCard getFoodCardById(Long id);

}
