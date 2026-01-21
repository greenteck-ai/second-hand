package com.linshuo.second_hand.service;

import com.linshuo.second_hand.entity.User;
import java.util.List;

/**
 * 用户服务接口
 */
public interface UserService {

    // 根据ID获取用户
    List<User> select();

    // 创建用户
    void insert(User user);

    // 更新用户信息
    void update(User user);

    // 删除用户
    void delete(Integer id);


}