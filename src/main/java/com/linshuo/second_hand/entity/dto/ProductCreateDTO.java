package com.linshuo.second_hand.entity.dto;

import com.linshuo.second_hand.entity.enums.CategoryEnum;
import lombok.Data;
import java.math.BigDecimal;
import java.util.List;

/**
 * 商品创建数据传输对象
 * 用于接收前端提交的商品创建信息
 */
@Data
public class ProductCreateDTO {

    /**
     * 商品分类
     */
    private CategoryEnum category;

    /**
     * 商品名称
     */
    private String title;

    /**
     * 商品详细描述
     */
    private String description;

    /**
     * 商品主图
     */
    private String mainImageUrl;

    /**
     * 商品价格
     */
    private BigDecimal price;

    /**
     * 卖家微信号
     */
    private String wechat;

    /**
     * 商品详情图URL列表
     * 前端预先上传的图片获得的
     */
     private List<String> imageUrls;


}