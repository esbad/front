package com.zafu.mapper;

import com.zafu.pojo.vo.ClassicDetailVO;
import com.zafu.pojo.vo.ClassicListVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface ClassicMapper {

    /**
     * 查询典籍列表 (支持筛选、搜索、排序)
     * @param type 分类 (如: ancient, gazetteer)
     * @param keyword 关键词
     * @param sort 排序方式 (hot/year)
     */
    List<ClassicListVO> selectClassicList(@Param("type") String type,
                                          @Param("keyword") String keyword,
                                          @Param("sort") String sort);

    /**
     * 查询典籍详情
     */
    ClassicDetailVO selectClassicDetailById(@Param("id") Integer id);
}