package com.zafu.mapper;

import com.zafu.pojo.Poem;
import com.zafu.pojo.vo.PoemListVO;
import com.zafu.pojo.vo.PoemDetailVO;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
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
     *                   @Param("dynasty") 就是那个“接头暗号”。它告诉 MyBatis：“嘿，一会儿你在 XML 里看到
     *                   #{dynasty} 或者 test="dynasty..." 的时候，就用我手里这个 String dynasty 变量的值！”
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

    /**
     * 插入新诗文
     */
    @Insert("INSERT INTO poem (title, poet_id, dynasty, content, created_at, updated_at) " +
            "VALUES (#{title}, #{poetId}, #{dynasty}, #{content}, NOW(), NOW())")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Poem poem);
}