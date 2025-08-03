package com.xxqqyy.service.impl;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xxqqyy.common.ApiResponse;
import com.xxqqyy.domain.entity.Campus;
import com.xxqqyy.domain.vo.CampusVo;
import com.xxqqyy.mapper.CampusMapper;
import com.xxqqyy.service.CampusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 校区信息表(Campus)表服务实现类
 *
 * @author makejava
 * @since 2025-07-09 14:26:02
 */
@Service
public class CampusServiceImpl extends ServiceImpl<CampusMapper, Campus> implements CampusService {
    @Autowired
    private CampusMapper campusMapper;

    @Override
    public ApiResponse<List<CampusVo>> getCampusList() {
        List<CampusVo> campusVoList=campusMapper.selectCampus();
        return ApiResponse.success(campusVoList);
    }
}
