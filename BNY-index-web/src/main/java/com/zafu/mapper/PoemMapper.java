package com.zafu.mapper;

import com.zafu.pojo.vo.PoemListVO;
import com.zafu.pojo.vo.PoemDetailVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 诗文数据访问层接口
 */
@Mapper
public interface PoemMapper {

    /**
     * 核心：查询诗文列表 (支持多条件筛选)
     * 对应 API: GET /poems
     *
     * @param dynasty    朝代 (可选)
     * @param authorId   作者ID (可选)
     * @param categoryId 分类ID (可选)
     * @param keyword    搜索关键词 (可选)
     * @return 列表VO对象
     */
    List<PoemListVO> selectPoemList(@Param("dynasty") String dynasty,
                                    @Param("authorId") Integer authorId,
                                    @Param("categoryId") Integer categoryId,
                                    @Param("keyword") String keyword);

    /**
     * 查询诗文详情
     * 对应 API: GET /poems/{id}
     */
    PoemDetailVO selectPoemDetailById(@Param("id") Integer id);
}