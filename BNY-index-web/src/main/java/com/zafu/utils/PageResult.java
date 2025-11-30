package com.zafu.utils;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

/**
 * 通用分页结果包装类
 * 无论前端要什么列表，都用这个包一下
 * * @param <T> 列表里数据的类型 (比如 PoemListVO)
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PageResult<T> implements Serializable {

    // 总记录数 (比如数据库里总共有 100 首诗)
    private Long total;

    // 当前页的数据列表 (比如这页的 10 首诗)
    private List<T> rows;

    // (可选) 总页数，有些前端组件需要
    // private Integer totalPages;
}