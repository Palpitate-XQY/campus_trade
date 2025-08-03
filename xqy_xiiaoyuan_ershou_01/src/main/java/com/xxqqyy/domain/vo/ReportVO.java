package com.xxqqyy.domain.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReportVO {
    private Long id;
    private String type; // 商品举报 / 留言举报
    private String targetTitle;
    private String reason;
    private String status;
    private Date createdAt;
}
