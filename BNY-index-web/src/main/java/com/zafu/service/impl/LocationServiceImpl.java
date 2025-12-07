package com.zafu.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.zafu.mapper.LocationMapper;
// import com.zafu.mapper.PoemMapper; // 待 PoemMapper 增加对应方法后解开
import com.zafu.pojo.vo.PoemListVO;
import com.zafu.utils.PageResult;
import com.zafu.pojo.vo.LocationDetailVO;
import com.zafu.pojo.vo.LocationListVO;
import com.zafu.service.LocationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
public class LocationServiceImpl implements LocationService {

    @Autowired
    private LocationMapper locationMapper;

    // @Autowired
    // private PoemMapper poemMapper; // 需要注入 PoemMapper 来查关联诗文

    @Override
    public PageResult<LocationListVO> getLocationList(int page, int size, String district, String type, String keyword) {
        // 1. 开启分页
        PageHelper.startPage(page, size);

        // 2. 查询数据 (Mapper XML 里已经写了子查询来统计 poemCount)
        List<LocationListVO> list = locationMapper.selectLocationList(district,type, keyword);

        // 3. 数据加工 (处理摘要等)
        for (LocationListVO vo : list) {
            if (StringUtils.hasText(vo.getDescription()) && vo.getDescription().length() > 80) {
                vo.setDescription(vo.getDescription().substring(0, 80) + "...");
            }
        }

        // 3. 封装分页结果
        PageInfo<LocationListVO> pageInfo = new PageInfo<>(list);
        return new PageResult<>(pageInfo.getTotal(), pageInfo.getList());
    }

    @Override
    public LocationDetailVO getLocationDetail(Integer id) {
        // 1. 查详情
        LocationDetailVO detail = locationMapper.selectLocationDetailById(id);

        if (detail != null) {
            // 2. 增加浏览量
            locationMapper.incrementViewCount(id);

            // 3. TODO: 补充关联的前3首热门诗文
            // 目前 PoemMapper 还没有 selectByLocationId 方法，等以后加上了再把这块放开
            /*
            PageHelper.startPage(1, 3); // 只取前3条
            List<PoemListVO> topPoems = poemMapper.selectPoemListByLocationId(id);
            detail.setTopPoems(topPoems);
            */
        }

        return detail;
    }
}