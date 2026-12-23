package com.fitness.app.service.wxUser;

import com.fitness.pojo.Item.FoodCard;

import java.util.List;

public interface ItemService {
    /**
     * 根据id获取食物卡片
     */
    FoodCard getFoodCardById(Long id);
    /**
     * 获取所有食物卡片
     */
    List<FoodCard> getAllFoodCards(Integer pageNum,Integer pageSize);
}
