
package com.zafu.service;

import com.zafu.pojo.dto.PoemUploadDTO;
import com.zafu.utils.PageResult; // 确保导入的是 utils 下的 PageResult
import com.zafu.pojo.vo.PoemDetailVO;
import com.zafu.pojo.vo.PoemListVO;

/**
 * 诗文模块 - 业务逻辑接口
 */
public interface PoemService {

    /**
     * 搜索/筛选诗文列表
     * 注意：返回值类型必须是 PageResult，和实现类保持一致
     */
    PageResult<PoemListVO> getPoemList(int page, int size, String dynasty, Integer authorId, Integer categoryId, String keyword);

    /**
     * 获取诗文详情
     */
    PoemDetailVO getPoemDetail(Integer id);

    /**
     * [新增] 上传诗文
     * @param dto 上传数据
     * @param userId 当前操作用户ID (用于权限校验)
     */
    void addPoem(PoemUploadDTO dto, Long userId);
}