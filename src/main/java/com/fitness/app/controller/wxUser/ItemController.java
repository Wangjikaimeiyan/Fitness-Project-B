package com.fitness.app.controller.wxUser;


import com.fitness.app.service.wxUser.ItemService;
import com.fitness.pojo.Item.FoodCard;
import com.fitness.pojo.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/item")
@Tag(name = "item", description = "查询实体卡片类")
@RequiredArgsConstructor // 作用：自动生成构造函数
public class ItemController {

    @Resource
    private final ItemService itemService;

    //    查询单个食物实体卡片，id
    @GetMapping("/FoodCard/{id}")
    @Operation(summary = "查询单个实体卡片", description = "根据id查询单个实体卡片")
    public Result getItemById(@PathVariable("id") Long id) {
        log.info("查询单个食物实体卡片，id：{}", id);
        FoodCard foodCard = itemService.getFoodCardById(id);
        return Result.success(foodCard);
    }

//    查询ALl食物卡片,分页查询
    @GetMapping("/FoodCard")
    @Operation(summary = "查询所有实体卡片", description = "查询所有实体卡片")
    public Result getAllFoodCards(@RequestParam("pageNum") Integer pageNum, @RequestParam("pageSize") Integer pageSize) {
        log.info("查询所有食物实体卡片");
        List<FoodCard> foodCards = itemService.getAllFoodCards(pageNum, pageSize);
        return Result.success(foodCards);
    }

}
