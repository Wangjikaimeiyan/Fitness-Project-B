package com.fitness.pojo.Item;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.sql.Time;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FoodCard {
    @JsonPropertyDescription("食物卡片ID")
    private Long id;
    @JsonPropertyDescription("食物名称")
    private String name;
    @JsonPropertyDescription("食物描述")
    private String description;
    @JsonPropertyDescription("默认图片URL")
    private String defaultImageUrl;
    @JsonPropertyDescription("每100克卡路里")
    private BigDecimal kcalPer100g;
    @JsonPropertyDescription("每100克蛋白质")
    private BigDecimal proteinPer100g;
    @JsonPropertyDescription("每100克脂肪")
    private BigDecimal fatPer100g;
    @JsonPropertyDescription("每100克碳水化合物")
    private BigDecimal carbPer100g;
    @JsonPropertyDescription("默认份量")
    private BigDecimal defaultGrams;
    @JsonPropertyDescription("状态")
    private String status;
//    创建时间
    @JsonPropertyDescription("创建时间")
    private LocalDateTime createdAt;
//    更新时间
    @JsonPropertyDescription("更新时间")
    private LocalDateTime updatedAt;
}
