package com.cmt.likesystemproject.mapper;

import org.apache.ibatis.annotations.*;

@Mapper
public interface CreatorUser {

    //TODO  企业用户角色

    // 批量创作 应该是批量插入 通过Controller传入批量数据 先不写
    // 普通用户角色id=1  创作者角色id=2
    // 员工管理 (增删)改查创作者角色
    // 增删的理解： 将普通用户角色更改为创作者角色
    @Update("update user_role set rid = 2 where uid = #{userId}")
    public void addCreatorRole(Long userId);

    // (删改)的理解： 将创作者角色更改为普通用户角色
    @Update("update user_role set rid = 1 where uid = #{userId}")
    public void deleteCreatorRole(Long userId);

    // 查的理解 ： 去查用户当前的角色是什么
    // service中增加判断 ： 只对普通用户和创作者有查的权限
    @Select("select name,uid,rname from role join user_role on role.rid = user_role.rid join user on user.id=user_role.uid")
    public String selectRole(Long userId);

    // 文章编辑
    @Update("update article set content = #{content} where article_id = #{articleId}")
    public void updateArticle(Long articleId, String content);

    // 文章删除
    @Delete("delete from article where article_id = #{articleId}")
    public void deleteArticle(Long articleId);

    //TODO 商业变现权限 未实现

}
