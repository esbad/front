package com.zafu.service;

import com.zafu.utils.PageResult;
import com.zafu.pojo.vo.ClassicDetailVO;
import com.zafu.pojo.vo.ClassicListVO;
import java.util.List;
import java.util.Map;

/**
 * 典籍模块业务接口
 */
public interface ClassicService {

    /**
     * 获取典籍列表 (分页 + 筛选)
     * @param page 页码
     * @param size 每页数量
     * @param type 分类 (ancient, gazetteer...)
     * @param keyword 搜索关键词
     * @param sort 排序 (hot, year)
     */
    PageResult<ClassicListVO> getClassicList(int page, int size, String type, String keyword, String sort);

    /**
     * 获取典籍详情
     */
    ClassicDetailVO getClassicDetail(Integer id);

    /**
     * 获取典籍分类菜单 (用于左侧导航)
     */
    List<Map<String, String>> getCategories();
}