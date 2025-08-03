package com.xxqqyy.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReportHandleDto {
    private String result; // 如“举报有效，商品已下架”
}
