package com.xxqqyy.mapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xxqqyy.domain.entity.Campus;
import com.xxqqyy.domain.vo.CampusVo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 校区信息表(Campus)表数据库访问层
 *
 * @author makejava
 * @since 2025-07-09 14:26:02
 */
@Mapper
public interface CampusMapper extends BaseMapper<Campus> {
    List<CampusVo> selectCampus();
}

