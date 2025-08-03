package com.xxqqyy.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductUpdateDto {
    private String title;
    private String description;
    private Double price;
    private Long campusId;
    private List<String> images;
    private List<String> tags;
}
