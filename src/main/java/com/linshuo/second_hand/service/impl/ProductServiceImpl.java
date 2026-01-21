package com.linshuo.second_hand.service.impl;

import com.linshuo.second_hand.entity.Product;
import com.linshuo.second_hand.entity.ProductImage;
import com.linshuo.second_hand.entity.dto.ProductCreateDTO;
import com.linshuo.second_hand.entity.dto.ProductDetailVO;
import com.linshuo.second_hand.entity.dto.ProductListItemVO;
import com.linshuo.second_hand.entity.enums.CategoryEnum;
import com.linshuo.second_hand.entity.enums.ProductStatus;
import com.linshuo.second_hand.mapper.ProductImageMapper;
import com.linshuo.second_hand.mapper.ProductMapper;
import com.linshuo.second_hand.service.ProductService;
import com.linshuo.second_hand.utils.ProductConverter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductMapper productMapper;

    @Autowired
    private ProductImageMapper productImageMapper;

    @Autowired
    private ProductConverter productConverter;

    @Override
    @Transactional
    public boolean createProduct(ProductCreateDTO dto, Long userId) {
        if (dto == null || userId == null) throw new IllegalArgumentException("参数不能为空");
        if (!StringUtils.hasText(dto.getTitle())) throw new IllegalArgumentException("商品标题不能为空");
        if (dto.getPrice() == null || dto.getPrice().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("商品价格必须大于0");
        }
        if (dto.getCategory() == null) throw new IllegalArgumentException("商品分类不能为空");

        Product product = new Product();
        product.setUserId(userId);
        product.setCategory(dto.getCategory());
        product.setTitle(dto.getTitle());
        product.setDescription(dto.getDescription());
        product.setWechat(dto.getWechat());
        product.setPrice(dto.getPrice());
        if (dto.getMainImageUrl() != null && !dto.getMainImageUrl().isEmpty()) {
            product.setMainImageUrl(dto.getMainImageUrl());
        } else if (dto.getImageUrls() != null && !dto.getImageUrls().isEmpty()) {
            product.setMainImageUrl(dto.getImageUrls().get(0));
        }
        product.setStatus(ProductStatus.ON_SALE);
        product.setCreateTime(LocalDateTime.now());
        product.setUpdateTime(LocalDateTime.now());

        if (productMapper.insert(product) <= 0 || product.getId() == null) {
            throw new IllegalStateException("商品创建失败");
        }

        if (dto.getImageUrls() != null && !dto.getImageUrls().isEmpty()) {
            List<ProductImage> images = new ArrayList<>();
            for (int i = 0; i < dto.getImageUrls().size(); i++) {
                ProductImage image = new ProductImage();
                image.setProductId(product.getId());
                image.setUrl(dto.getImageUrls().get(i));
                image.setSortOrder(i + 1);
                image.setCreateTime(LocalDateTime.now());
                images.add(image);
            }
            productImageMapper.insertBatch(images);
        }
        return true;
    }

    @Override
    public List<ProductListItemVO> getProductList(String category, Integer pageNum, Integer pageSize) {
        if (pageNum == null || pageNum < 1) pageNum = 1;
        if (pageSize == null || pageSize < 1) pageSize = 10;
        
        CategoryEnum categoryEnum = null;
        if (StringUtils.hasText(category)) {
            try {
                categoryEnum = CategoryEnum.valueOf(category.toUpperCase());
            } catch (IllegalArgumentException ignored) {}
        }
        
        String categoryStr = categoryEnum != null ? categoryEnum.name() : null;
        List<Product> products = productMapper.selectByPage(categoryStr, null, null, null,
                (pageNum - 1) * pageSize, pageSize);
        return productConverter.toListItemVOList(products);
    }

    @Override
    public ProductDetailVO getProductDetailById(Long id) {
        if (id == null) return null;
        Product product = productMapper.selectById(id);
        return product != null ? productConverter.toDetailVO(product) : null;
    }

    @Override
    public List<ProductListItemVO> getMyProducts(Long userId) {
        if (userId == null) return List.of();
        return productConverter.toListItemVOList(productMapper.selectByUserId(userId));
    }

    @Override
    public List<ProductListItemVO> searchProducts(String keyword, Integer pageNum, Integer pageSize) {
        if (pageNum == null || pageNum < 1) pageNum = 1;
        if (pageSize == null || pageSize < 1) pageSize = 10;
        if (!StringUtils.hasText(keyword)) return List.of();

        return productConverter.toListItemVOList(
                productMapper.searchByKeyword(keyword, (pageNum - 1) * pageSize, pageSize));
    }

    @Override
    @Transactional
    public boolean updateProductStatus(Long id, ProductStatus status, Long userId) {
        if (id == null || status == null || userId == null) {
            throw new IllegalArgumentException("参数不能为空");
        }

        Product product = productMapper.selectById(id);
        if (product == null) throw new IllegalArgumentException("商品不存在");
        if (!product.getUserId().equals(userId)) throw new IllegalArgumentException("只能更新自己发布的商品");

        product.setStatus(status);
        product.setUpdateTime(LocalDateTime.now());
        
        if (productMapper.update(product) <= 0) {
            throw new IllegalStateException("商品状态更新失败");
        }
        return true;
    }
}
