package com.zafu.handler;

import org.apache.ibatis.type.BaseTypeHandler;
import org.apache.ibatis.type.JdbcType;
import org.springframework.util.StringUtils;

import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * 自定义 MyBatis 类型转换器
 * 作用：数据库里的 String ("A,B,C") <--> Java 里的 List<String> (["A", "B", "C"])
 */
public class ListTypeHandler extends BaseTypeHandler<List<String>> {

    /**
     * Java -> 数据库
     * 当保存数据时，把 List 转成逗号分隔的字符串
     */
    @Override
    public void setNonNullParameter(PreparedStatement ps, int i, List<String> parameter, JdbcType jdbcType) throws SQLException {
        if (parameter == null || parameter.isEmpty()) {
            ps.setString(i, null);
        } else {
            ps.setString(i, String.join(",", parameter));
        }
    }

    /**
     * 数据库 -> Java (根据列名获取)
     * 当查询数据时，把逗号分隔的字符串切分成 List
     */
    @Override
    public List<String> getNullableResult(ResultSet rs, String columnName) throws SQLException {
        return splitString(rs.getString(columnName));
    }

    /**
     * 数据库 -> Java (根据下标获取)
     */
    @Override
    public List<String> getNullableResult(ResultSet rs, int columnIndex) throws SQLException {
        return splitString(rs.getString(columnIndex));
    }

    /**
     * 数据库 -> Java (存储过程调用)
     */
    @Override
    public List<String> getNullableResult(CallableStatement cs, int columnIndex) throws SQLException {
        return splitString(cs.getString(columnIndex));
    }

    // 辅助方法：切割字符串
    private List<String> splitString(String str) {
        if (!StringUtils.hasLength(str)) {
            return Collections.emptyList();
        }
        return Arrays.asList(str.split(","));
    }
}