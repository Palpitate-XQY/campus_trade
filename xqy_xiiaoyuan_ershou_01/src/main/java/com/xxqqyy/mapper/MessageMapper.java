package com.xxqqyy.mapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xxqqyy.domain.entity.Message;
import org.apache.ibatis.annotations.Mapper;
/**
 * 商品留言评论表(Message)表数据库访问层
 *
 * @author makejava
 * @since 2025-07-09 14:30:41
 */
@Mapper
public interface MessageMapper extends BaseMapper<Message> {
}

