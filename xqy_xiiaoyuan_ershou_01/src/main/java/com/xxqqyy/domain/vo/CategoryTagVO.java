package com.xxqqyy.domain.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategoryTagVO {
    private Long id;
    private String name;
    private List<String> tags;
}
