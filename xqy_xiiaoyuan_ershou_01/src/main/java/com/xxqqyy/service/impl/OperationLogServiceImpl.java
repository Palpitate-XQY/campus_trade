package com.xxqqyy.service.impl;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xxqqyy.domain.entity.OperationLog;
import com.xxqqyy.mapper.OperationLogMapper;
import com.xxqqyy.service.OperationLogService;
import org.springframework.stereotype.Service;
/**
 * 管理员操作日志表(OperationLog)表服务实现类
 *
 * @author makejava
 * @since 2025-07-09 14:31:08
 */
@Service
public class OperationLogServiceImpl extends ServiceImpl<OperationLogMapper, OperationLog> implements OperationLogService {
}
