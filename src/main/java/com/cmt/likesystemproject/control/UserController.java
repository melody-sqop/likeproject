package com.cmt.likesystemproject.control;

import com.cmt.likesystemproject.pojo.Result;
import com.cmt.likesystemproject.pojo.User;
import com.cmt.likesystemproject.pojo.UserArticleRequest;
import com.cmt.likesystemproject.service.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


// TODO 普通用户接口  包含普通用户所属权限
@RequestMapping("/api/user")
@RestController
public class UserController {

    @Autowired
    private ArticleService articleService;

    // 基础点赞
    @PostMapping("/addLike")
    public Result addLike(@RequestBody UserArticleRequest userArticleRequest){
        return articleService.addLikeState(userArticleRequest.getUserId(),userArticleRequest.getArticleId());
    }

    // 评论文章
    @PostMapping("/comment")
    public Result commentArticle(@RequestBody UserArticleRequest userArticleRequest){

        return articleService.commentArticle(userArticleRequest.getUserId(),userArticleRequest.getArticleId(),userArticleRequest.getContent());
    }

    // 浏览文章
    @PostMapping("/scan")
    public Result scanArticle(@RequestBody UserArticleRequest userArticleRequest){
        return articleService.scanArticle(userArticleRequest.getUserId(),userArticleRequest.getArticleId());
    }

    // 收藏文章
    @PostMapping("/collect")
    public Result collectArticle(@RequestBody UserArticleRequest userArticleRequest){
        return articleService.collectArticle(userArticleRequest.getUserId(),userArticleRequest.getArticleId());
    }
}
