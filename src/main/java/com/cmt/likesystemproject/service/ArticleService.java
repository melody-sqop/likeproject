package com.cmt.likesystemproject.service;

import com.cmt.likesystemproject.pojo.Blog;
import com.cmt.likesystemproject.pojo.Result;

import java.util.List;

public interface ArticleService {


    public Result getState(Long userId, Long articleId);

    public Result addLikeState(Long userId, Long articleId);

    public int deleteLike(Long userId, Long articleId);

    public Blog getBlog(Long userId);

    public List<Blog> getBatchBlog(Long count);

    public Result commentArticle(Long userId, Long articleId, String content);

    public Result scanArticle(Long userId, Long articleId);

    public Result collectArticle(Long userId, Long articleId);
}
