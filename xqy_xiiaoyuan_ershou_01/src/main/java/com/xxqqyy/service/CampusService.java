package com.xxqqyy.service;
import com.baomidou.mybatisplus.extension.service.IService;
import com.xxqqyy.common.ApiResponse;
import com.xxqqyy.domain.entity.Campus;
import com.xxqqyy.domain.vo.CampusVo;

import java.util.List;

/**
 * 校区信息表(Campus)表服务接口
 *
 * @author makejava
 * @since 2025-07-09 14:26:02
 */
public interface CampusService extends IService<Campus> {
    ApiResponse<List<CampusVo>> getCampusList();
}
