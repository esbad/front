package com.zafu.mapper;

import com.zafu.pojo.vo.LocationDetailVO;
import com.zafu.pojo.vo.LocationListVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface LocationMapper {

    /**
     * 查询风景名胜列表 (支持筛选 + 统计关联诗文数)
     * @param district 地域筛选 (如: 绍兴)
     * @param keyword 关键词搜索 (搜名字或亮点)
     */
    List<LocationListVO> selectLocationList(@Param("district") String district,
                                            @Param("type") String type,
                                            @Param("keyword") String keyword);

    /**
     * 查询详情
     */
    LocationDetailVO selectLocationDetailById(@Param("id") Integer id);

    /**
     * 阅读量 +1
     */
    void incrementViewCount(@Param("id") Integer id);
}