package com.cmt.likesystemproject.config;

import com.cmt.likesystemproject.control.MyUserDetail;
import com.cmt.likesystemproject.mapper.RolePermissionMapper;
import com.cmt.likesystemproject.mapper.VisitorMapper;
import com.cmt.likesystemproject.pojo.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.stream.Collectors;


//  TODO  在apifox中 SpringSecurity默认只接受形式参数username和password  不接受JSON格式
@Configuration
public class WebSecurityConfig implements UserDetailsService {

    @Autowired
    private RolePermissionMapper rolePermissionMapper;
    @Autowired
    private VisitorMapper userInfoMapper;

    @Autowired
    // TODO 由于存在多个RedisTemplate实例，所以需要指定自定义的方法名
    //  因为有一个是由RedisAutoConfiguration自己创建的
    @Qualifier("redisStringTemplate")
    private RedisTemplate<String,String> redisTemplate;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        // 根据用户名查询用户
        User userByPhone = userInfoMapper.selectByPhone(username);
        User userByEmail = userInfoMapper.selectByEmail(username);
        System.out.println("进入loadUserByUsername方法");

        if (userByPhone == null && userByEmail == null)
            throw new UsernameNotFoundException("用户不存在，请输入手机号或者邮箱");
        else if (userByPhone != null) {
            Long uid = userByPhone.getId();
            System.out.println(uid);
            // 存入用户角色到SpringSecurity上下文中
            List<SimpleGrantedAuthority> autorities = getRoleByUserId(uid);

            // list转string 需要去掉括号存redis
            String authStr = autorities.stream()
                    .map(auth -> auth.getAuthority())
                    .collect(Collectors.joining(","));
            redisTemplate.opsForValue().set("user:role:" + uid, authStr);
            // 自定义UserDetail 增加用户id到SpringSecurity上下文中 并且放到redis当中
            return new MyUserDetail(uid, userByPhone.getName(), userByPhone.getPassword(), autorities);
        } else {
            // 最后的else语句则是用户输入的邮箱
            Long uid = userByEmail.getId();
            // 存入用户角色到SpringSecurity上下文中
            List<SimpleGrantedAuthority> autorities = getRoleByUserId(uid);

            // list转string 需要去掉括号存redis
            String authStr = autorities.stream()
                    .map(auth -> auth.getAuthority())
                    .collect(Collectors.joining(","));
            redisTemplate.opsForValue().set("user:role:" + uid, authStr);
            return new MyUserDetail(uid, userByEmail.getName(), userByEmail.getPassword(), autorities);
        }
    }

    public List<SimpleGrantedAuthority> getRoleByUserId(Long userId) {
        List<String> authority = rolePermissionMapper.selectRolesByUserId(userId);
        return authority.stream().map(permission -> new SimpleGrantedAuthority("ROLE_" + permission))
                .toList();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
