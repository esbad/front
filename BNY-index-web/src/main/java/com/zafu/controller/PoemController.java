package com.zafu.controller;

import com.zafu.pojo.Result; // 引用你项目里已有的 Result 类
import com.zafu.pojo.dto.PoemUploadDTO;
import com.zafu.utils.JwtUtils;
import com.zafu.utils.PageResult;
import com.zafu.pojo.vo.PoemDetailVO;
import com.zafu.pojo.vo.PoemListVO;
import com.zafu.service.PoemService;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 诗文模块 - 接口控制器
 * 对应 API 文档中的 "诗文库模块" 和 "诗文详情模块"
 */
@RestController
@RequestMapping("/api/poems") // 统一前缀，这一层的所有接口都以 /api/poems 开头
public class PoemController {

    @Autowired
    private PoemService poemService;
    @Autowired
    private JwtUtils jwtUtils;

    /**
     * 1. 诗文列表查询接口 (支持分页 + 多条件筛选)
     * URL: GET /api/poems?page=1&size=10&dynasty=唐代&keyword=明月
     */
    @GetMapping
    public Result<PageResult<PoemListVO>> list(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(required = false) String dynasty,    // 朝代
            @RequestParam(required = false) Integer authorId,  // 作者ID
            @RequestParam(required = false) Integer categoryId,// 分类ID
            @RequestParam(required = false) String keyword     // 搜索关键词
    ) {
        // 调用 Service
        PageResult<PoemListVO> pageResult = poemService.getPoemList(page, size, dynasty, authorId, categoryId, keyword);

        // 返回成功结果
        return Result.success(pageResult); // 假设你的 Result 类有 success 静态方法
        // 如果没有 success 方法，可以使用: return new Result(200, "success", pageResult);
    }

    /**
     * 2. 诗文详情查询接口
     * URL: GET /api/poems/{id}
     * 例子: /api/poems/1001
     */
    @GetMapping("/{id}")
    public Result<PoemDetailVO> detail(@PathVariable Integer id) {
        PoemDetailVO detail = poemService.getPoemDetail(id);

        if (detail == null) {
            return Result.error("诗文不存在"); // 假设你的 Result 类有 error 静态方法
            // 或者: return new Result(404, "诗文不存在", null);
        }

        return Result.success(detail);
    }

    /**
     * [新增] 上传诗文接口
     * 如果诗人不存在，会进行权限校验
     */
    @PostMapping("/add")
    public Result<String> add(@RequestBody PoemUploadDTO dto, HttpServletRequest request) {
        // 1. 获取 Token
        String token = request.getHeader("Authorization");

        // 2. 解析 Token 获取当前用户ID (这里假设 Interceptor 已经放行了，Token 是有效的)
        // 注意：WebConfig 中不要把这个接口 exclude 掉，否则 request 里没 token
        Claims claims = jwtUtils.getClaimsByToken(token);
        if (claims == null) {
            return Result.error(401, "未登录");
        }

        Long currentUserId = Long.valueOf(claims.get("userId").toString());

        try {
            // 3. 调用 Service
            poemService.addPoem(dto, currentUserId);
            return Result.success("上传成功", null);
        } catch (RuntimeException e) {
            return Result.error(e.getMessage());
        }
    }
}