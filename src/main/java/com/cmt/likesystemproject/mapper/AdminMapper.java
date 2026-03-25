package com.cmt.likesystemproject.mapper;

import com.cmt.likesystemproject.pojo.User;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface AdminMapper {

    // TODO 管理员角色

    // TODO 全量接口权限在SpringSecurity中配置

    //管控用户、内容、系统配置

    /**
     * TODO 管控用户
     * 查看用户列表
     * 禁用/启用用户账号  // 后续优化 增加额外字段
     * 删除违规用户      // 后续优化 增加额外字段
     * 修改用户信息
     * 分配用户角色和权
     */

    // 查看用户列表
    @Select("select * from user;")
    public List<User> getUserList();


    // 修改用户信息
    @Update("update user set name = #{name},phone = #{phone},email = #{email},password = #{password} where id = #{id}")
    public void updateUserInfo(String name, String phone, String email, String password, Long id);

    // 分配用户角色和权
    @Update("update user_role set rid = #{rid} where uid = #{uid}")
    public void updateUserRole(Long uid, Long rid);

    /**
     * TODO 管控内容(文章)
     * 与企业用户一样 直接增加该角色的全量接口
     */


    /**
     * TODO 管控系统配置  先不实现
     * 配置系统参数
     * 配置权限
     * 配置角色
     */


    // 分配审核员权限 可以增加删除或者修改审核员对于其他角色的权限 直接从数据库中中增删改查 但是需要为方法额外提供参数
    // 增
    @Insert("insert into role_permission values (5,#{pid})")
    public void addPermissionToRole(Long pid, Long rid);

    // 删
    @Delete("delete from role_permission where rid = 5 and pid = #{pid}")
    public void deletePermissionFromRole(Long rid, Long pid);

    // 修改
    @Update("update role_permission set pid = #{pid} where rid = 5")
    public void updatePermissionFromRole(Long pid);

    // 查询审核员的所有权限
    @Select("select * from role_permission where rid = 5")
    public List<Long> getPermissionFromRole();



}
