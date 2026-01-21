package com.linshuo.second_hand.config;

import com.linshuo.second_hand.entity.enums.ProductStatus;
import org.apache.ibatis.type.BaseTypeHandler;
import org.apache.ibatis.type.JdbcType;
import org.apache.ibatis.type.MappedTypes;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * ProductStatus 类型处理器
 * 安全处理 NULL 值和格式不匹配的情况
 */
@MappedTypes(ProductStatus.class)
public class ProductStatusTypeHandler extends BaseTypeHandler<ProductStatus> {

    private static final Logger logger = LoggerFactory.getLogger(ProductStatusTypeHandler.class);

    @Override
    public void setNonNullParameter(PreparedStatement ps, int i, ProductStatus parameter, JdbcType jdbcType) throws SQLException {
        ps.setString(i, parameter.name());
    }

    @Override
    public ProductStatus getNullableResult(ResultSet rs, String columnName) throws SQLException {
        String value = rs.getString(columnName);
        return convertToEnum(value);
    }

    @Override
    public ProductStatus getNullableResult(ResultSet rs, int columnIndex) throws SQLException {
        String value = rs.getString(columnIndex);
        return convertToEnum(value);
    }

    @Override
    public ProductStatus getNullableResult(CallableStatement cs, int columnIndex) throws SQLException {
        String value = cs.getString(columnIndex);
        return convertToEnum(value);
    }

    private ProductStatus convertToEnum(String value) {
        if (value == null || value.trim().isEmpty()) {
            logger.warn("ProductStatus 字段为 NULL 或空字符串");
            return null;
        }

        try {
            return ProductStatus.valueOf(value.toUpperCase().trim());
        } catch (IllegalArgumentException e) {
            logger.error("无法将数据库值 '{}' 转换为 ProductStatus，可能的值: {}", 
                value, java.util.Arrays.toString(ProductStatus.values()));
            return null;
        }
    }
}

