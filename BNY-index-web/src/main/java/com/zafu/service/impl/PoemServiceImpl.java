package com.zafu.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo; // 关键：引入 PageInfo
import com.zafu.mapper.PoemMapper;
import com.zafu.mapper.PoetMapper;
import com.zafu.mapper.UserRoleMapper;
import com.zafu.pojo.Poem;
import com.zafu.pojo.Poet;
import com.zafu.pojo.dto.PoemUploadDTO;
import com.zafu.utils.PageResult; // 已修正：引入 utils 包下的 PageResult
import com.zafu.pojo.vo.PoemDetailVO;
import com.zafu.pojo.vo.PoemListVO;
import com.zafu.service.PoemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
public class PoemServiceImpl implements PoemService {

    @Autowired
    private PoemMapper poemMapper;

    @Autowired
    private PoetMapper poetMapper;

    @Autowired
    private UserRoleMapper userRoleMapper;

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

    @Override
    @Transactional // 涉及多表操作，开启事务
    public void addPoem(PoemUploadDTO dto, Long userId) {
        // 1. 根据名字查询诗人是否存在
        Poet poet = poetMapper.selectByName(dto.getAuthorName());
        Integer poetId;

        // 2. 如果诗人不存在
        if (poet == null) {
            // --- 权限校验开始 ---
            // 查询当前用户的所有角色
            List<String> roles = userRoleMapper.findRoleNamesByUserId(userId);

            // 检查是否包含 ROLE_EDITOR (编辑) 或 ROLE_ADMIN (管理员)
            boolean hasPermission = roles.contains("ROLE_EDITOR") || roles.contains("ROLE_ADMIN");

            if (!hasPermission) {
                throw new RuntimeException("操作失败：该诗人库中不存在。只有 [编辑] 或 [管理员] 权限可以新建诗人。");
            }
            // --- 权限校验通过 ---

            // 3. 自动创建新诗人
            Poet newPoet = new Poet();
            newPoet.setName(dto.getAuthorName());
            newPoet.setDynasty(dto.getDynasty()); // 使用诗文的朝代作为诗人朝代
            poetMapper.insert(newPoet);

            // 获取新插入的诗人ID
            poetId = newPoet.getId();
        } else {
            // 诗人已存在，直接使用ID
            poetId = poet.getId();
        }

        // 4. 插入诗文
        Poem poem = new Poem();
        poem.setTitle(dto.getTitle());
        poem.setPoetId(poetId); // 关联诗人ID
        poem.setDynasty(dto.getDynasty());
        poem.setContent(dto.getContent());

        poemMapper.insert(poem);
    }
}