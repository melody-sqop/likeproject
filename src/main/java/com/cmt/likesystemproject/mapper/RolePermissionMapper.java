package com.cmt.likesystemproject.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.List;

@Mapper
public interface RolePermissionMapper {

    @Select("select p.code from user_role ur join role_permission rp on ur.rid=rp.rid join permission p on rp.pid = p.pid where ur.uid = #{userId};")
    public List<String> selectPermissionsByUserId(Long userId);


    @Select("select r.rcode from role r join user_role ur on ur.rid=r.rid join user u on u.id = ur.uid where u.id = #{userId};")
    public List<String> selectRolesByUserId(Long userId);

}
