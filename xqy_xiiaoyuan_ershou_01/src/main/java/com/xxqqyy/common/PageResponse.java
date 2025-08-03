package com.xxqqyy.common;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 分页响应结果统一封装
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PageResponse<T> {
    private long total;         // 总记录数
    private long pages;         // 总页数
    private long current;       // 当前页码
    private long size;          // 每页记录数
    private List<T> records;    // 当前页数据列表

    public static <T> PageResponse<T> of(long total, long pages, long current, long size, List<T> records) {
        return new PageResponse<>(total, pages, current, size, records);
    }
}
