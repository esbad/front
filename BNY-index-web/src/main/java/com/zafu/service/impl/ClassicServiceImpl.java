package com.zafu.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.zafu.mapper.ClassicMapper;
import com.zafu.pojo.vo.ClassicDetailVO;
import com.zafu.pojo.vo.ClassicListVO;
import com.zafu.service.ClassicService;
import com.zafu.utils.PageResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ClassicServiceImpl implements ClassicService {

    @Autowired
    private ClassicMapper classicMapper;

    @Override
    public PageResult<ClassicListVO> getClassicList(int page, int size, String type, String keyword, String sort) {
        PageHelper.startPage(page, size);
        List<ClassicListVO> list = classicMapper.selectClassicList(type, keyword, sort);
        PageInfo<ClassicListVO> pageInfo = new PageInfo<>(list);
        return new PageResult<>(pageInfo.getTotal(), pageInfo.getList());
    }

    @Override
    public ClassicDetailVO getClassicDetail(Integer id) {
        // 这里可以加 incrementViewCount 逻辑
        return classicMapper.selectClassicDetailById(id);
    }

    @Override
    public List<Map<String, String>> getCategories() {
        // 模拟数据库或配置中的分类，对应 UI 左侧菜单
        List<Map<String, String>> categories = new ArrayList<>();

        categories.add(createCategory("all", "全部典籍"));
        categories.add(createCategory("ancient", "古籍善本"));
        categories.add(createCategory("gazetteer", "地方方志"));
        categories.add(createCategory("research", "现代学术"));
        categories.add(createCategory("media", "音画档案"));

        return categories;
    }

    private Map<String, String> createCategory(String key, String name) {
        Map<String, String> map = new HashMap<>();
        map.put("key", key);
        map.put("name", name);
        return map;
    }
}