package com.cmt.likesystemproject.service;

import com.cmt.likesystemproject.pojo.Result;

public interface VisitorService {

    public Result registerByPhone(String name,Long phone, String password);

    public Result registerByEmail(String name, String email, String password);

    public Result loginUserByEmail(String email,String password);

    public Result loginUserByPhone(Long phone, String password);

    public Result updateByPhone(Long phone, String password,String newpassword);

    public Result updateByEmail(String email, String password, String newpassword);

}
