package com.xxqqyy.domain.dto;

import com.xxqqyy.domain.entity.Tag;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductPublishDto {
    private String title;
    private String description;
    private Double price;

    private Long campusId;
    private List<String> images;
    private List<String> tags;
}
