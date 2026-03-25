package com.cmt.likesystemproject.mapper;

import com.cmt.likesystemproject.pojo.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

//TODO  普通用户
//TODO  注册成功的用户默认为普通用户 在Service中额外调用接口实现
@Mapper
public interface VisitorMapper {



    @Select("select id from user where phone = #{phone}")
    public Integer selectByNumber(Long phone);

    // 用手机号码修改登录密码
    @Update("update user set password = #{password} where phone = #{phone}")
    public void updatePasswordByPhone(Long phone, String password);

    // 用邮箱修改登录密码
    @Update("update user set password = #{password} where email = #{email}")
    public void updatePasswordByEmail(String email, String password);

    @Insert("insert into user(name, phone, password) values(#{name},#{phone},#{password}) ")
    public void insertByPhone(String name,Long phone, String password);

    @Select("select * from user where email = #{email}")
    public User selectByEmail(String email);

    @Select("select * from user where phone = #{phone};")
    public User selectByPhone(String phone);

    @Select("select * from user where email = #{email} and password = #{password}")
    public Integer selectByEmailAndPassword(String email, String password);
    @Insert("insert into user(name,email,password) values(#{name},#{email},#{password})")
    public void insertByEmail(String name, String email, String password);

    @Select("select * from user where phone = #{phone} and password = #{password}")
    public Integer selectByPhoneAndPassword(Long phone, String password);


    @Select("select * from user where id = #{userId}")
    public User selectById(Long userId);
}
