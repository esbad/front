package com.zafu.service;

import com.zafu.utils.PageResult;
import com.zafu.pojo.vo.LocationDetailVO;
import com.zafu.pojo.vo.LocationListVO;

/**
 * 风景名胜模块 - 业务逻辑接口
 */
public interface LocationService {

    /**
     * 获取风景名胜列表 (分页 + 筛选)
     * @param page 页码
     * @param size 每页数量
     * @param district 地域筛选 (如：绍兴)
     * @param keyword 搜索关键词
     * @return 分页结果
     */
    PageResult<LocationListVO> getLocationList(int page, int size, String district, String type , String keyword);

    /**
     * 获取风景名胜详情
     * @param id 景点ID
     * @return 详情VO
     */
    LocationDetailVO getLocationDetail(Integer id);
}