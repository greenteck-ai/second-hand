package com.linshuo.second_hand.service;

import com.linshuo.second_hand.entity.dto.ProductCreateDTO;
import com.linshuo.second_hand.entity.dto.ProductDetailVO;
import com.linshuo.second_hand.entity.dto.ProductListItemVO;
import com.linshuo.second_hand.entity.enums.ProductStatus;

import java.util.List;

/**
 * 商品服务接口
 * 定义商品相关的业务逻辑方法
 */
public interface ProductService {

    /**
     * 创建商品
     * @param productCreateDTO 商品创建信息
     * @param userId 发布者用户ID
     * @return 创建结果
     */
    boolean createProduct(ProductCreateDTO productCreateDTO, Long userId);

    /**
     * 获取商品列表（分页）
     * @param category 商品分类（可选，CategoryEnum的字符串形式）
     * @param pageNum 页码
     * @param pageSize 每页数量
     * @return 商品列表项VO列表
     */
    List<ProductListItemVO> getProductList(String category, Integer pageNum, Integer pageSize);

    /**
     * 根据ID获取商品详情
     * @param id 商品ID
     * @return 商品详情VO
     */
    ProductDetailVO getProductDetailById(Long id);

    /**
     * 获取我的商品列表
     * @param userId 用户ID
     * @return 商品列表项VO列表
     */
    List<ProductListItemVO> getMyProducts(Long userId);

    /**
     * 更新商品状态
     * @param id 商品ID
     * @param status 商品状态
     * @param userId 当前用户ID（用于权限验证）
     * @return 更新结果
     */
    boolean updateProductStatus(Long id, ProductStatus status, Long userId);

    /**
     * 关键字搜索商品（标题或描述），分页
     */
    List<ProductListItemVO> searchProducts(String keyword, Integer pageNum, Integer pageSize);
}
