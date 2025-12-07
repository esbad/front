package com.zafu.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.zafu.mapper.QuoteMapper;
import com.zafu.pojo.vo.QuoteListVO;
import com.zafu.service.QuoteService;
import com.zafu.utils.PageResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuoteServiceImpl implements QuoteService {

    @Autowired
    private QuoteMapper quoteMapper;

    @Override
    public PageResult<QuoteListVO> getQuoteList(int page, int size, String keyword, String author, String season ,String sentiment) {
        PageHelper.startPage(page, size);
        List<QuoteListVO> list = quoteMapper.selectQuoteList(keyword, author, season, sentiment);
        PageInfo<QuoteListVO> pageInfo = new PageInfo<>(list);
        return new PageResult<>(pageInfo.getTotal(), pageInfo.getList());
    }
}