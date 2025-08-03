package com.xxqqyy.mapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xxqqyy.domain.entity.Report;
import org.apache.ibatis.annotations.Mapper;
/**
 * 举报信息表(Report)表数据库访问层
 *
 * @author makejava
 * @since 2025-07-09 14:31:08
 */
@Mapper
public interface ReportMapper extends BaseMapper<Report> {
}

