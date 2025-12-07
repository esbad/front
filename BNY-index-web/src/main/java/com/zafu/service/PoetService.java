package com.zafu.service;

import com.zafu.utils.PageResult;
import com.zafu.pojo.vo.PoetDetailVO;
import com.zafu.pojo.vo.PoetListVO;

/**
 * 诗人模块业务逻辑接口
 */
public interface PoetService {

    /**
     * 获取诗人列表 (分页 + 筛选 + 统计诗歌数)
     * @param page 页码
     * @param size 每页数量
     * @param keyword 搜索关键词
     * @param dynasty 朝代
     * @param letter 首字母 (预留功能)
     */
    PageResult<PoetListVO> getPoetList(int page, int size, String keyword, String dynasty, String letter);

    /**
     * 获取诗人详情
     */
    PoetDetailVO getPoetDetail(Integer id);
}