package com.zafu.mapper;

import com.zafu.pojo.vo.QuoteListVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface QuoteMapper {

    /**
     * 查询名句列表 (支持搜索和筛选)
     */
    List<QuoteListVO> selectQuoteList(@Param("keyword") String keyword,
                                      @Param("author") String author,
                                      @Param("season") String season,
                                      @Param("sentiment") String sentiment);

    /**
     * 增加阅读量
     */
    void incrementViewCount(@Param("id") Integer id);
}