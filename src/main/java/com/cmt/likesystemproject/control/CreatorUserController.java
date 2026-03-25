package com.cmt.likesystemproject.control;

import com.cmt.likesystemproject.pojo.Result;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CreatorUserController {
    @PostMapping("/addCreatorRole")
    @PreAuthorize("hasRole('CREATOR')")
    public Result addCreatorRole(Long userId){
        System.out.println("添加创作者角色");
        return Result.error("添加成功");
    }
}
