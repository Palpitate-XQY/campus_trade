package com.xxqqyy.domain.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductAdminVO {
    private Long id;
    private String title;
    private Double price;
    private String status;
    private Date createdAt;
    private String sellerUsername;

    private List<String> tags;

}
