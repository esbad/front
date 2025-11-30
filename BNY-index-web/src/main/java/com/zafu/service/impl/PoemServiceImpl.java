package com.zafu.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo; // 关键：引入 PageInfo
import com.zafu.mapper.PoemMapper;
import com.zafu.utils.PageResult; // 已修正：引入 utils 包下的 PageResult
import com.zafu.pojo.vo.PoemDetailVO;
import com.zafu.pojo.vo.PoemListVO;
import com.zafu.service.PoemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
public class PoemServiceImpl implements PoemService {

    @Autowired
    private PoemMapper poemMapper;

    @Override
    public PageResult<PoemListVO> getPoemList(int page, int size, String dynasty, Integer authorId, Integer categoryId, String keyword) {

        // 1. 开启分页拦截
        PageHelper.startPage(page, size);

        // 2. 查询数据 (此时 list 已经是被 PageHelper 代理过的列表了)
        List<PoemListVO> list = poemMapper.selectPoemList(dynasty, authorId, categoryId, keyword);

        // 3. 数据加工 (处理摘要等)
        for (PoemListVO vo : list) {
            if (StringUtils.hasText(vo.getPreview()) && vo.getPreview().length() > 40) {
                vo.setPreview(vo.getPreview().substring(0, 40) + "...");
            }
        }

        // 4. (核心步骤) 使用 PageInfo 获取分页信息
        // PageInfo 会自动计算 total (总条数)，不需要我们自己写 count(*) SQL
        PageInfo<PoemListVO> pageInfo = new PageInfo<>(list);

        // 5. 打包返回
        // pageInfo.getTotal() 就是数据库里的总条数
        // pageInfo.getList() 就是当前页的数据
        return new PageResult<>(pageInfo.getTotal(), pageInfo.getList());
    }

    @Override
    public PoemDetailVO getPoemDetail(Integer id) {
        // (保持之前的代码不变)
        return poemMapper.selectPoemDetailById(id);
    }
}