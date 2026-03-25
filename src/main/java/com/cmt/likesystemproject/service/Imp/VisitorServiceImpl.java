package com.cmt.likesystemproject.service.Imp;

import com.cmt.likesystemproject.pojo.Result;
import com.cmt.likesystemproject.mapper.VisitorMapper;
import com.cmt.likesystemproject.pojo.User;
import com.cmt.likesystemproject.service.VisitorService;
import com.cmt.likesystemproject.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;

@Service
public class VisitorServiceImpl implements VisitorService {
    @Autowired
    private VisitorMapper userInfoMapper;

    @Autowired
    private PasswordEncoder passwordEncoder;
    @Override
    public Result registerByPhone(String name, Long phone, String password) {
        Integer result = 0;
        if (phone.toString().length() == 11)
            result = userInfoMapper.selectByNumber(phone);
        else
            return Result.error(400, "手机格式出错(11位) 请重试");
        if (result == null) {
            String encodePassword = passwordEncoder.encode(password);
            userInfoMapper.insertByPhone(name, phone, encodePassword);
            return Result.success("手机号码注册成功");
        } else {
            return Result.error("手机号码已存在 请重新输入");
        }
    }

    @Override
    public Result registerByEmail(String name, String email, String password) {
        User user = userInfoMapper.selectByEmail(email);
        if (user == null) {
            String encodePassword = passwordEncoder.encode(password);
            userInfoMapper.insertByEmail(name, email, encodePassword);
            return Result.success("邮箱注册成功");
        } else {
            return Result.error("邮箱已存在 请重新输入");
        }
    }

    @Override
    public Result loginUserByEmail(String email, String password) {
        Integer result = userInfoMapper.selectByEmailAndPassword(email, password);
        if (result == null)
            return Result.error("邮箱不存在或密码错误");
        else{
            // 登录成功增加jwt令牌
            HashMap<String, Object> claims = new HashMap<>();
            claims.put("email",email);
            String jwt = JwtUtil.getJwt(claims);
            return Result.success(jwt);

        }
    }


    // interceptor 拦截器loginByPhone
    @Override
    public Result loginUserByPhone(Long phone, String password) {
        Integer result = userInfoMapper.selectByPhoneAndPassword(phone,password);
        if (result == null)
            return Result.error("手机号码不存在或密码错误");
        else{
            // 登录成功增加jwt令牌
            HashMap<String, Object> claims = new HashMap<>();
            claims.put("phone",phone);
            String jwt = JwtUtil.getJwt(claims);
            return Result.success(jwt);
        }
    }

    @Override
    public Result updateByPhone(Long phone, String password, String newpassword) {
        // 1. 获取数据库的加密密码
        String dbPassword = userInfoMapper.selectByPhone(phone.toString()).getPassword();
        // 2. 将加密后的密码与数据库的密码进行passEncoder匹配是否正确
        boolean matches = passwordEncoder.matches(password, dbPassword);
        if (!matches){
            return Result.error("手机号码不存在或原密码错误");
        }
        // 3. 匹配正确后再进行加密更改数据库的密码
        String newPassword = passwordEncoder.encode(newpassword);
        userInfoMapper.updatePasswordByPhone(phone,newPassword);
        return Result.success("修改密码成功");
    }

    @Override
    public Result updateByEmail(String email, String password, String newpassword) {
        // 1. 获取数据库的加密密码
        String dbPassword = userInfoMapper.selectByEmail(email).getPassword();
        System.out.println("dbPassword"+dbPassword);
        System.out.println("Password"+password);
        // 2. 将加密后的密码与数据库的密码进行passEncoder匹配是否正确
        boolean matches = passwordEncoder.matches(password, dbPassword);
        System.out.println("matches =  "+matches);
        if (!matches){
            return Result.error("邮箱不存在或原密码错误");
        }
        // 3. 匹配正确后再进行加密更改数据库的密码
        String newPassword = passwordEncoder.encode(newpassword);
        userInfoMapper.updatePasswordByEmail(email,newPassword);
        return Result.success("修改密码成功");
    }

}
