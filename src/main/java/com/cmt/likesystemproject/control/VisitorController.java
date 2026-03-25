package com.cmt.likesystemproject.control;

import com.cmt.likesystemproject.pojo.Result;
import com.cmt.likesystemproject.pojo.User;
import com.cmt.likesystemproject.service.VisitorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;


// TODO  业务功能 不属于任何角色权限 的接口
@RestController
@RequestMapping("/api/visitor")
public class VisitorController {

    @Autowired
    private VisitorService userService;


    // 注册接口
    @PostMapping("/register")
    public Result register(@RequestBody User user) {
        Long phone = user.getPhone();
        String password = user.getPassword();
        String name = user.getName();
        String email = user.getEmail();
        // 判断前端传的是手机号码还是邮箱 登录

        if (phone != null) {
            return userService.registerByPhone(name, phone, password);
        }
        if (StringUtils.hasText(email)) {
            return userService.registerByEmail(name, email, password);
        }
        return Result.error("请输入手机号或者邮箱");
    }

    //TODO   SpringSecurity框架已经实现了login 方法 不需要自己再写一次
//    /**
//     * 在@RequestBody注解中 如果前端没有传JSON 那Springboot会直接抛出异常
//     * @param user
//     * @return
//     */
//    @PostMapping("/login")
//    public Result login(@RequestBody User user) {
//
//
//        System.out.println("执行了login页面");
//
//        if (user.getPhone() != null) {
//            return userService.loginUserByPhone(user.getPhone(), user.getPassword());
//        } else if (StringUtils.hasText(user.getEmail())) {
//            return userService.loginUserByEmail(user.getEmail(), user.getPassword());
//        }
//
//        return Result.error("请输入手机号码或者邮箱进行登录");
//
//
//    }

    // 邮箱和手机号码更新统一设置成一个接口
    @PostMapping("/updatePassword")
    public Result updatePassword(@RequestBody User user) {
        Long phone = user.getPhone();
        String password = user.getPassword();
        String newpassword = user.getNewpassword();
        String name = user.getName();
        String email = user.getEmail();
        // 判断前端传的是手机号码还是邮箱 登录

        if (password != null && newpassword != null) {
            System.out.println(phone + password + name);
            if (phone != null) {
                return userService.updateByPhone(phone, password, newpassword);
            } else if (StringUtils.hasText(email)) {
                return userService.updateByEmail(email, password, newpassword);
            }
        } else {
            return Result.error("请输入正确的手机号码/邮箱");

        }
        return Result.error("请输入原密码以及要修改的密码");

    }
}

