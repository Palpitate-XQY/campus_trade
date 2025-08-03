package com.xxqqyy.mapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xxqqyy.domain.entity.Notification;
import org.apache.ibatis.annotations.Mapper;
/**
 * 系统通知表(Notification)表数据库访问层
 *
 * @author makejava
 * @since 2025-07-09 14:30:51
 */
@Mapper
public interface NotificationMapper extends BaseMapper<Notification> {
}

