package com.cmt.likesystemproject.service.Imp;

import com.cmt.likesystemproject.mapper.ArticleMapper;
import com.cmt.likesystemproject.mapper.VisitorMapper;
import com.cmt.likesystemproject.pojo.Blog;
import com.cmt.likesystemproject.pojo.Result;
import com.cmt.likesystemproject.pojo.User;
import com.cmt.likesystemproject.service.ArticleService;
import com.cmt.likesystemproject.service.VisitorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ArticleServiceImpl implements ArticleService {


    @Autowired
    private ArticleMapper articleMapper;

    @Autowired
    private VisitorMapper visitorMapper;


    // TODO 统一模板 获取请求的用户id或文章id是否存在
    @Override
    public Result getState(Long userId, Long articleId) {
        User user = visitorMapper.selectById(userId);
        // TODO articleMapper.
        if (user == null) {
            return Result.error("用户不存在");
        }
        return Result.success();
    }

    @Override
    public Result addLikeState(Long userId, Long articleId) {

        // 先判断是否已经点赞
        Integer result = articleMapper.getLikeState(userId, articleId);
        result = result == null ? 0 : 1;
        // 0 为用户还没点赞 所以进行添加到数据库进行点赞
        if (result == 0) {
            articleMapper.addArticleLike(userId, articleId);
            return Result.success("点赞成功");
        } else {
            return Result.error(400, "用户:" + userId + "已对文章id" + articleId + "进行点赞 无法重复点赞");
        }

    }

    @Override
    public int deleteLike(Long userId, Long articleId) {
        Integer result = articleMapper.getLikeState(userId, articleId);
        result = result == null ? 0 : 1;

        if (result == 1)
            // 在article_like中 用户id和文章id同时只会对应一条记录
            return articleMapper.deleteLikeByUser(userId, articleId);

        return result;
    }

    @Override
    public Blog getBlog(Long userId) {
        return articleMapper.getBlogById(userId);
    }

    @Override
    public List<Blog> getBatchBlog(Long count) {
        List<Blog> listBlog = articleMapper.getBlogByCount(count);
        return listBlog;
    }

    @Override
    public Result commentArticle(Long userId, Long articleId, String content) {
        Integer count = articleMapper.getCommentState(userId, articleId);
        if (count > 0)
            return Result.error(400, "您已经评论过");
        // 评论文章必定增加浏览数
        articleMapper.addBrowse(userId, articleId);
        return articleMapper.addComment(userId, articleId, content) == 1 ? Result.success("评论成功") : Result.error("评论失败");
    }

    @Override
    public Result scanArticle(Long userId, Long articleId) {
        // 先获取浏览状态 避免重复浏览添加数据量
        Integer count = articleMapper.getBrowseState(userId, articleId);
        if (count > 0)
            return Result.error(400, "您已经浏览过");
        return articleMapper.addBrowse(userId, articleId) == 1 ? Result.success("浏览成功") : Result.error("浏览失败");
    }

    @Override
    public Result collectArticle(Long userId, Long articleId) {
        // 先获取收藏状态 避免重复收藏添加数据量
        Integer count = articleMapper.getCollectState(userId, articleId);
        if (count > 0)
            return Result.error(400, "您已经收藏过");
        // 收藏文章必定增加浏览数
        articleMapper.addBrowse(userId, articleId);
        return articleMapper.addCollect(userId, articleId) == 1 ? Result.success("收藏成功") : Result.error("收藏失败");
    }


}
