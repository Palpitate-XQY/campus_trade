package com.xxqqyy.domain.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductSimpleVO {
    private Long id;
    private String title;
    private Double price;
    private String cover; // 第一张图
    private List<String> tags;
    private Date createdAt;
}
