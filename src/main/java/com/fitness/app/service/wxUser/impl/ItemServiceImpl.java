package com.fitness.app.service.wxUser.impl;

import com.fitness.app.mapper.ItemMapper;
import com.fitness.app.service.wxUser.ItemService;
import com.fitness.pojo.Item.FoodCard;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class ItemServiceImpl implements ItemService {

    @Resource
    private ItemMapper itemMapper;

    @Override
    public FoodCard getFoodCardById(Long id) {
        log.info("查询食物实体卡片{}", id);
        FoodCard foodCard = itemMapper.getFoodCardById(id);
        return foodCard;
    }
}
