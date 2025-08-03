package com.xxqqyy.domain.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PurchaseSimpleVO {
    private Long id;
    private String title;
    private Double price;
    private Long campusId;
    private List<String> tags;
}
