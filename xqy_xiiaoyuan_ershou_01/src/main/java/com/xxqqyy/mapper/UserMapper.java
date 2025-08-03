package com.xxqqyy.mapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xxqqyy.domain.entity.User;
import org.apache.ibatis.annotations.Mapper;
/**
 * 用户信息表(User)表数据库访问层
 *
 * @author makejava
 * @since 2025-07-09 14:31:08
 */
@Mapper
public interface UserMapper extends BaseMapper<User> {
}

