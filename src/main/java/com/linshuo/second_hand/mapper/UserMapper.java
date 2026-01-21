package com.linshuo.second_hand.mapper;

import com.linshuo.second_hand.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 用户数据访问接口
 */
@Mapper
public interface UserMapper  {

   int insert(User user);

   int update(User user);

   int delete(Integer id);

   List<User> select();

   /**
    * 通过用户名(user_name)查询
    */
   User selectByUserName(@Param("userName") String userName);

   /**
    * 通过手机号(phone_number)查询
    */
   User selectByPhoneNumber(@Param("phoneNumber") String phoneNumber);

}