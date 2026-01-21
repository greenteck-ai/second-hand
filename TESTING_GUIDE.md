# 二手交易项目单元测试指南

## 概述

本文档详细说明了如何为二手交易项目编写单元测试，包括测试的设计原则、实现方法和最佳实践。

## 为什么需要单元测试？

### 1. 质量保证
- **早期发现问题**：在开发阶段就能发现bug，避免问题蔓延到生产环境
- **回归测试**：确保新功能不会破坏现有功能
- **代码质量**：强制开发者思考代码的边界情况和异常处理

### 2. 重构安全
- **重构信心**：有了测试覆盖，重构时更有信心
- **设计改进**：测试过程中会发现代码设计问题，促进重构

### 3. 文档作用
- **使用示例**：测试代码展示了如何正确使用被测试的类
- **行为说明**：测试描述了类在各种情况下的预期行为

## 测试框架选择

### JUnit 5 + Mockito
- **JUnit 5**：最新的Java测试框架，支持参数化测试、嵌套测试等高级特性
- **Mockito**：强大的模拟框架，用于创建测试替身（Test Double）

### 为什么选择这个组合？
1. **JUnit 5**是Spring Boot默认集成的测试框架
2. **Mockito**与JUnit 5完美集成，语法简洁
3. 社区支持好，文档丰富，学习资源多

## 测试结构设计

### 1. 测试类命名规范
```
被测试类名 + Test
例如：ProductPublishDTOTest, ProductServiceTest
```

### 2. 测试方法命名规范
```
test + 被测试方法名 + _ + 测试场景
例如：testPublishProduct_Success, testPublishProduct_Failure
```

### 3. 测试方法结构（AAA模式）
```java
@Test
void testMethodName_Scenario() {
    // Arrange（准备）：设置测试数据和模拟对象
    when(mockObject.method()).thenReturn(expectedValue);
    
    // Act（执行）：调用被测试的方法
    Result result = service.method(input);
    
    // Assert（断言）：验证结果
    assertNotNull(result);
    assertEquals(expectedValue, result.getValue());
}
```

## 具体实现示例

### 1. DTO层测试（ProductPublishDTOTest）

#### 为什么测试DTO？
- **数据完整性**：确保getter/setter方法正确工作
- **边界值处理**：验证在极端值下的行为
- **空值处理**：确保null值和空字符串被正确处理

#### 测试覆盖点：
```java
// 基本功能测试
@Test
void testBasicGettersAndSetters() {
    // 验证所有字段都能正确设置和获取
}

// 边界值测试
@Test
void testMinimumInventory() {
    // 测试最小库存值
}

// 空值处理测试
@ParameterizedTest
@NullAndEmptySource
void testEmptyStrings(String input) {
    // 测试空字符串处理
}
```

#### 使用@Nested注解组织测试：
```java
@Nested
@DisplayName("边界值测试")
class BoundaryValueTests {
    // 相关的边界值测试方法
}
```

### 2. Service层测试（ProductServiceTest）

#### 为什么使用Mock？
- **隔离测试**：只测试业务逻辑，不依赖数据库
- **快速执行**：不需要启动数据库，测试运行快
- **可控环境**：可以模拟各种异常情况

#### Mock对象设置：
```java
@Mock
private ProductMapper productMapper;  // 模拟数据访问层

@InjectMocks
private ProductServiceImpl productService;  // 注入模拟对象
```

#### 测试场景设计：
```java
// 成功场景
@Test
void testPublishProduct_Success() {
    when(productMapper.insert(any(Product.class))).thenReturn(1);
    boolean result = productService.publishProduct(dto, userId);
    assertTrue(result);
}

// 失败场景
@Test
void testPublishProduct_Failure() {
    when(productMapper.insert(any(Product.class))).thenReturn(0);
    boolean result = productService.publishProduct(dto, userId);
    assertFalse(result);
}

// 权限验证
@Test
void testUpdateProduct_NoPermission() {
    // 测试权限不足的情况
}
```

## 测试最佳实践

### 1. 测试数据管理
```java
@BeforeEach
void setUp() {
    // 在每个测试前初始化测试数据
    // 确保测试之间的独立性
}
```

### 2. 辅助方法
```java
private Product createTestProduct(Integer id, String name, double price) {
    // 创建测试用的商品对象
    // 减少重复代码，提高可维护性
}
```

### 3. 断言选择
```java
// 基本断言
assertEquals(expected, actual);
assertNotNull(object);
assertTrue(condition);

// 集合断言
assertEquals(3, list.size());
assertTrue(list.stream().allMatch(item -> condition));

// 异常断言
assertThrows(RuntimeException.class, () -> {
    service.methodThatThrowsException();
});
```

### 4. Mock验证
```java
// 验证方法被调用
verify(mockObject, times(1)).method();

// 验证方法没有被调用
verify(mockObject, never()).method();

// 验证参数
verify(mockObject).method(argThat(arg -> 
    arg.getName().equals("expectedName")
));
```

## 测试覆盖率

### 目标覆盖率
- **行覆盖率**：80%以上
- **分支覆盖率**：70%以上
- **方法覆盖率**：90%以上

### 如何提高覆盖率？
1. **边界值测试**：测试最小值、最大值、null值等
2. **异常路径测试**：测试各种异常情况
3. **参数化测试**：使用@ParameterizedTest测试多种输入
4. **集成测试**：补充单元测试无法覆盖的场景

## 运行测试

### 命令行运行
```bash
# 运行所有测试
mvn test

# 运行特定测试类
mvn test -Dtest=ProductPublishDTOTest

# 运行特定测试方法
mvn test -Dtest=ProductPublishDTOTest#testBasicGettersAndSetters
```

### IDE运行
- 在IntelliJ IDEA中右键测试类或方法，选择"Run"
- 使用快捷键Ctrl+Shift+F10运行当前测试

## 常见问题和解决方案

### 1. 测试数据污染
**问题**：测试之间相互影响
**解决**：使用@BeforeEach重新初始化数据

### 2. Mock对象配置复杂
**问题**：Mock配置代码过多
**解决**：使用辅助方法创建测试数据

### 3. 测试维护困难
**问题**：业务逻辑变化后测试需要大量修改
**解决**：测试应该关注行为而不是实现细节

## 总结

单元测试是保证代码质量的重要手段，通过合理的测试设计，可以：

1. **提高代码质量**：及早发现问题，减少bug
2. **增强开发信心**：重构和修改时更有底气
3. **改善代码设计**：测试过程中发现设计问题
4. **提供使用文档**：测试代码展示了类的正确用法

记住：**好的测试不是测试代码，而是测试行为**。测试应该关注"做什么"而不是"怎么做"。
