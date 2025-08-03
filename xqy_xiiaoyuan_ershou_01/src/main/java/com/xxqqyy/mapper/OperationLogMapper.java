package com.xxqqyy.mapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xxqqyy.domain.entity.OperationLog;
import org.apache.ibatis.annotations.Mapper;
/**
 * 管理员操作日志表(OperationLog)表数据库访问层
 *
 * @author makejava
 * @since 2025-07-09 14:31:08
 */
@Mapper
public interface OperationLogMapper extends BaseMapper<OperationLog> {
}

