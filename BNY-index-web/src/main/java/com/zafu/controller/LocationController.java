package com.zafu.controller;

import com.zafu.pojo.Result;
import com.zafu.utils.PageResult;
import com.zafu.pojo.vo.LocationDetailVO;
import com.zafu.pojo.vo.LocationListVO;
import com.zafu.service.LocationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 风景名胜模块 - 接口控制器
 * 对应 API 文档中的 "风景名胜列表查询" 和 "风景名胜详情查询"
 */
@RestController
@RequestMapping("/api/locations")
public class LocationController {

    @Autowired
    private LocationService locationService;

    /**
     * 1. 风景名胜列表查询 (支持分页 + 筛选)
     * URL: GET /api/locations?page=1&size=9&district=绍兴&keyword=天姥山
     */
    @GetMapping
    public Result<PageResult<LocationListVO>> list(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "9") int size,
            @RequestParam(required = false) String district, // 地域筛选 (如: 绍兴)
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String keyword   // 搜索关键词
    ) {
        PageResult<LocationListVO> result = locationService.getLocationList(page, size, district, type, keyword);
        return Result.success(result);
    }

    /**
     * 2. 风景名胜详情查询
     * URL: GET /api/locations/{id}
     */
    @GetMapping("/{id}")
    public Result<LocationDetailVO> detail(@PathVariable Integer id) {
        LocationDetailVO detail = locationService.getLocationDetail(id);

        if (detail == null) {
            return Result.error("景点不存在");
        }

        return Result.success(detail);
    }

    /**
     * 3. (可选) 获取所有行政区列表，用于前端筛选栏
     * URL: GET /api/locations/districts
     */
    // @GetMapping("/districts")
    // public Result<List<String>> getDistricts() {
    //     // 这个需要去 Service 和 Mapper 加一个 selectDistinctDistricts 方法
    //     // 目前先不写，前端可以先写死 ["绍兴", "台州", "宁波", "杭州"]
    //     return Result.success(List.of("绍兴", "台州", "宁波", "杭州"));
    // }
}