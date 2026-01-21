package com.linshuo.second_hand.config;

import com.linshuo.second_hand.entity.enums.CategoryEnum;
import org.apache.ibatis.type.BaseTypeHandler;
import org.apache.ibatis.type.JdbcType;
import org.apache.ibatis.type.MappedTypes;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

@MappedTypes(CategoryEnum.class)
public class CategoryEnumTypeHandler extends BaseTypeHandler<CategoryEnum> {
    private static final Logger logger = LoggerFactory.getLogger(CategoryEnumTypeHandler.class);

    @Override
    public void setNonNullParameter(PreparedStatement ps, int i, CategoryEnum parameter, JdbcType jdbcType) throws SQLException {
        ps.setString(i, parameter.name());
    }

    @Override
    public CategoryEnum getNullableResult(ResultSet rs, String columnName) throws SQLException {
        String value = rs.getString(columnName);
        return convertToEnum(value);
    }

    @Override
    public CategoryEnum getNullableResult(ResultSet rs, int columnIndex) throws SQLException {
        String value = rs.getString(columnIndex);
        return convertToEnum(value);
    }

    @Override
    public CategoryEnum getNullableResult(CallableStatement cs, int columnIndex) throws SQLException {
        String value = cs.getString(columnIndex);
        return convertToEnum(value);
    }

    private CategoryEnum convertToEnum(String value) {
        if (value == null || value.trim().isEmpty()) return null;

        String upperValue = value.toUpperCase().trim();
        try {
            return CategoryEnum.valueOf(upperValue);
        } catch (IllegalArgumentException e) {
            CategoryEnum mapped = mapOldValueToNew(upperValue);
            if (mapped != null) return mapped;
            logger.error("无法转换: {}", value);
            return null;
        }
    }
    
    private CategoryEnum mapOldValueToNew(String oldValue) {
        return switch (oldValue) {
            case "ELECTRONICS" -> CategoryEnum.DIGITAL;
            case "CLOTHING" -> CategoryEnum.FASHION;
            default -> null;
        };
    }
}

