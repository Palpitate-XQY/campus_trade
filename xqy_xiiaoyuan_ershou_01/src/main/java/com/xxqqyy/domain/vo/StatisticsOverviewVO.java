package com.xxqqyy.domain.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StatisticsOverviewVO {
    private Long totalUsers;
    private Long totalProducts;
    private Long productsToday;
    private Long messagesToday;
    private Long reportUnhandled;
}
