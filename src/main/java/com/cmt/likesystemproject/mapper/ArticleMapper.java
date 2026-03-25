package com.cmt.likesystemproject.mapper;

import com.cmt.likesystemproject.pojo.Blog;
import com.cmt.likesystemproject.pojo.Result;
import com.cmt.likesystemproject.pojo.User;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface ArticleMapper {


    // 创作者角色

    // 内容创作
    @Insert("insert into article(user_id,content) value (#{userId},#{content})")
    public void addArticle(Long userId, String content);

    // 内容编辑
    @Update("update article set content = #{content} where article_id = #{articleId}")
    public void updateArticle(Long articleId, String content);

    // 内容删除
    @Delete("delete from article where article_id = #{articleId}")
    public void deleteArticle(Long articleId);

    // 互动管理 包含多种权限

    // 1. 查看文章的互动数据（点赞数、评论数等统计）
    @Select("select count(*) from article_like al join article a on al.article_id = a.article_id where a.article_id = {articleId}")
    public Integer getArticleInteractData(Long articleId);

    // 2. 查看谁点了赞（获取点赞用户列表）
    @Select("select id,name from user join article_like on user.id = article_like.user_id where article_id = #{articleId};")
    public List<User> getLikeUserList(Long articleId);

    // 3. 查看评论用户id 用户名以及评论内容
    @Select("select u.id,u.name,a.content from user u join article_comment a on u.id = a.user_id where a.article_id = #{articleId};")
    public List<User> getCommentUserList(Long articleId);

    //TODO 可查看自身内容审核进度 未实现

    @Select("select good from article_like where user_id= #{userId} and article_id = #{articleId}")
    public Integer getLikeState(Long userId, Long articleId);

    @Insert("insert into article_like value (#{articleId},#{userId},1)")
    public void addArticleLike(Long userId, Long articleId);

    @Delete("delete from article_like where user_id = #{userId} and article_id = #{articleId}")
    public Integer deleteLikeByUser(Long userId, Long articleId);

    @Select("select * from blog where user_id = #{userId}")
    public Blog getBlogById(Long userId);

    @Select("select * from article where article_id = #{articleId}")
    public Integer getArticle(Long article);

    @Select("select * from blog limit #{count}")
    public List<Blog> getBlogByCount(Long count);

    @Select("select * from article_comment where user_id =  #{userId} and article_id = #{articleId}")
    public Integer getCommentState(Long userId, Long articleId);

    @Insert("insert into article_comment(user_id,article_id,content) values(#{userId},#{articleId},#{content})")
    public Integer addComment(Long userId, Long articleId, String content);

    @Select("select * from article_browse where uid =  #{userId} and aid = #{articleId}")
    public Integer getBrowseState(Long userId, Long articleId);

    @Insert("insert into article_browse(uid,aid) values(#{userId},#{articleId})")
    public Integer addBrowse(Long userId, Long articleId);

    @Select("select * from article_collection where uid =  #{userId} and aid = #{articleId}")
    public Integer getCollectState(Long userId, Long articleId);

    @Insert("insert into article_collection(uid,aid) values(#{userId},#{articleId})")
    public Integer addCollect(Long userId, Long articleId);
}
