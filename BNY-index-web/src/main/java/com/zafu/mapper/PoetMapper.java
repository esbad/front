package com.zafu.mapper;

import com.zafu.pojo.Poet;
import com.zafu.pojo.vo.PoetDetailVO;
import com.zafu.pojo.vo.PoetListVO;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface PoetMapper {

    /**
     * 查询诗人列表
     * 这里需要关联查询出 poemCount (作品数)
     */
    List<PoetListVO> selectPoetList(@Param("keyword") String keyword,
                                    @Param("dynasty") String dynasty,
                                    @Param("letter") String letter);

    /**
     * 查询诗人详情
     */
    PoetDetailVO selectPoetDetailById(@Param("id") Integer id);

    /**
     * 根据姓名查询诗人
     */
    @Select("SELECT * FROM poet WHERE name = #{name} LIMIT 1")
    Poet selectByName(String name);

    /**
     * 插入新诗人 (返回自增ID)
     */
    @Insert("INSERT INTO poet (name, dynasty, created_at, updated_at) " +
            "VALUES (#{name}, #{dynasty}, NOW(), NOW())")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Poet poet);
}