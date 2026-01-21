package com.linshuo.second_hand.service.impl;

import com.linshuo.second_hand.entity.User;
import com.linshuo.second_hand.mapper.UserMapper;
import com.linshuo.second_hand.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 用户服务实现类
 */
@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public List<User> select() {
        return userMapper.select();
    }


    @Override
    public void insert(User user) {
        userMapper.insert(user) ;
    }

    @Override
    public void update(User user) {
        userMapper.update(user) ;
    }

    @Override
    public void delete(Integer id) {
        userMapper.delete(id);
    }


}