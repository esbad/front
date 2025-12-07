package com.zafu.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.zafu.mapper.PoetMapper;
import com.zafu.utils.PageResult;
import com.zafu.pojo.vo.PoetDetailVO;
import com.zafu.pojo.vo.PoetListVO;
import com.zafu.service.PoetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
public class PoetServiceImpl implements PoetService {

    @Autowired
    private PoetMapper poetMapper;

    @Override
    public PageResult<PoetListVO> getPoetList(int page, int size, String keyword, String dynasty, String letter) {
        // 1. 开启分页
        PageHelper.startPage(page, size);

        // 2. 查询数据 (Mapper XML 里写了复杂的统计 SQL)
        List<PoetListVO> list = poetMapper.selectPoetList(keyword, dynasty, letter);

        // 3. 数据简单加工 (例如简介截断，防止列表页文字太多)
        for (PoetListVO vo : list) {
            if (StringUtils.hasText(vo.getBio()) && vo.getBio().length() > 50) {
                vo.setBio(vo.getBio().substring(0, 50) + "...");
            }
            // 如果头像是空的，可以给个默认图
            if (!StringUtils.hasText(vo.getAvatarUrl())) {
                // vo.setAvatarUrl("http://默认头像.jpg");
            }
        }

        // 4. 封装分页结果
        PageInfo<PoetListVO> pageInfo = new PageInfo<>(list);
        return new PageResult<>(pageInfo.getTotal(), pageInfo.getList());
    }

    @Override
    public PoetDetailVO getPoetDetail(Integer id) {
        return poetMapper.selectPoetDetailById(id);
    }
}