package com.cmt.likesystemproject.control;

import com.cmt.likesystemproject.pojo.Result;
import com.cmt.likesystemproject.pojo.UserArticleRequest;
import com.cmt.likesystemproject.service.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.concurrent.ConcurrentHashMap;

//点赞的Controller
@RestController
@RequestMapping("/api/article")
public class LikeController {

    //设置全局唯一性锁 用户通过自己的userId得到自己独立的锁
    private static final ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();

    @Autowired
    private ArticleService articleService;

    // 缺少点击文章后进入文章主题方法
//    @GetMapping("/article/{id}")




    //用户触发点赞
    //由前端调用并监听触发路径
    /**
     * 关于幂等性ai提出的方案：
     * 给点赞接口加幂等性保障（如基于用户 + 文章的分布式锁、唯一 token），
     * 或数据库行锁（如 UPDATE article SET like_count = like_count +1 WHERE article_id=? 原子操作）。
      */
    //自己的解决方案：在查询数据库前加锁 直至数据库查询完毕得到改变后的结果后释放锁
    @PostMapping("/like")
    public Result addLike(@RequestBody UserArticleRequest userArticleRequest){
        Long userId = userArticleRequest.getUserId();
        Long articleId = userArticleRequest.getArticleId();

        if ( userId ==0 || articleId == 0)
            return Result.error(400,"用户id和文章id不存在");

        // 这里insert和get应该用不到锁 后期优化
        try{
            concurrentHashMap.put(userId,1);
            int result = articleService.addLikeState(userId, articleId);

            // result为1代表用户已经对该文章进行点赞 为0则为没有点过赞
            if (result == 1){
                return Result.error(400,"用户:"+userId+"已对文章id"+articleId+"进行点赞 无法重复点赞");
            }else {
                return Result.success("用户点赞成功");
            }
        }finally {
            concurrentHashMap.remove(userId);
        }

    }

    // 用户取消点赞
    @PostMapping("/unlike")
    public Result deleteLike(@RequestBody UserArticleRequest userArticleRequest){
        Long userId = userArticleRequest.getUserId();
        Long articleId = userArticleRequest.getArticleId();
        if ( userId ==0 || articleId == 0)
            return Result.error(400,"用户id和文章id不存在 无法取消");

        int result  = articleService.deleteLike(userId,articleId);
        if (result == 1)
            return Result.success("用户id： " + userId + "已对文章id为 " + articleId + "取消点赞");
        return Result.error("用户id： " + userId + "对文章id为 " + articleId + "取消点赞失败");
    }


    @PostMapping("/getBlog")
    public Result getBlog(@RequestParam("userId") Long userId){
        //这里默认前端传来的博客id一定会有 而不会出现虚假id 所以没进行判断
        return Result.success("获取博客成功，id为 "+userId,articleService.getBlog(userId));
    }

    //批量获取博客
    @PostMapping("/getBatchBlog")
    public Result getBatchBlog(@RequestParam("count") Long count){
        System.out.println(count);
        return Result.success("获取总数为"+count+" 的博客成功",articleService.getBatchBlog(count));
    }

}
