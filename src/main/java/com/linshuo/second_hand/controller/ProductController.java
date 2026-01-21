package com.linshuo.second_hand.controller;

import com.linshuo.second_hand.common.Result;
import com.linshuo.second_hand.entity.dto.ProductCreateDTO;
import com.linshuo.second_hand.entity.dto.ProductDetailVO;
import com.linshuo.second_hand.entity.enums.ProductStatus;
import com.linshuo.second_hand.service.ProductService;
import com.linshuo.second_hand.utils.FileUploadUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController extends BaseController {

    @Autowired
    private ProductService productService;

    @Autowired
    private FileUploadUtil fileUploadUtil;

    @PostMapping("/upload")
    public Result uploadImages(@RequestParam("files") MultipartFile[] files, HttpServletRequest request) throws IOException {
        getCurrentUserId(request);
        if (files == null || files.length == 0) throw new IllegalArgumentException("请至少上传一张图片");
        if (files.length > 9) throw new IllegalArgumentException("最多只能上传9张图片");
        return Result.success(fileUploadUtil.uploadImages(files));
    }

    @PostMapping("/create")
    public Result createProduct(@RequestBody ProductCreateDTO dto, HttpServletRequest request) {
        productService.createProduct(dto, getCurrentUserId(request));
        return Result.success("商品创建成功");
    }

    @GetMapping("/list")
    public Result getProductList(@RequestParam(required = false) String category,
                                 @RequestParam(defaultValue = "1") Integer pageNum,
                                 @RequestParam(defaultValue = "10") Integer pageSize) {
        return Result.success(productService.getProductList(category, pageNum, pageSize));
    }

    @GetMapping("/search")
    public Result searchProducts(@RequestParam(required = false) String keyword,
                                 @RequestParam(defaultValue = "1") Integer pageNum,
                                 @RequestParam(defaultValue = "10") Integer pageSize) {
        if (keyword == null || keyword.isBlank()) return Result.success(List.of());
        return Result.success(productService.searchProducts(keyword, pageNum, pageSize));
    }

    @GetMapping("/detail/{id}")
    public Result getProductDetail(@PathVariable Long id) {
        ProductDetailVO product = productService.getProductDetailById(id);
        if (product == null) throw new IllegalArgumentException("商品不存在");
        return Result.success(product);
    }

    @GetMapping("/my")
    public Result getMyProducts(HttpServletRequest request) {
        return Result.success(productService.getMyProducts(getCurrentUserId(request)));
    }

    @PutMapping("/{id}/status")
    public Result updateProductStatus(@PathVariable Long id, @RequestParam ProductStatus status, HttpServletRequest request) {
        productService.updateProductStatus(id, status, getCurrentUserId(request));
        return Result.success("商品状态更新成功");
    }
}
