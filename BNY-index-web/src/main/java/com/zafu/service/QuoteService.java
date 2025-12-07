package com.zafu.service;

import com.zafu.utils.PageResult;
import com.zafu.pojo.vo.QuoteListVO;

public interface QuoteService {

    /**
     * 获取名句列表
     */
    PageResult<QuoteListVO> getQuoteList(int page, int size, String keyword, String author, String season, String sentiment);

}