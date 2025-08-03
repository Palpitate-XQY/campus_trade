package com.xxqqyy.domain.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PurchaseDetailVO {
    private Long id;
    private String title;
    private String description;
    private Double price;
    private List<String> tags;
    private String status;
    private Long campusId;
    private Date createdAt;
}
