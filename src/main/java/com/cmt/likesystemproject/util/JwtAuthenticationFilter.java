package com.cmt.likesystemproject.util;

import com.alibaba.fastjson2.JSON;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.*;

@Component
// TODO  应该可以修改成只拦截登录以外的请求 而减少判断是不是白名单路径的代码
public class JwtAuthenticationFilter extends OncePerRequestFilter {


    @Autowired
    @Qualifier("redisStringTemplate")
    private RedisTemplate<String, String> redisTemplate;

    @Override
    // 过滤器 用jwt令牌验证 保证未登录时无法访问
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        response.setContentType("application/json;charset=UTF-8");
        response.setCharacterEncoding("UTF-8");

        // 获取请求的 URI
        String uri = request.getRequestURI();

        // 定义不需要 token 的白名单路径
        // TODO 不知道这里为什么只能用/login 不能用/api/user/login  疑问???
        boolean isWhiteList = uri.startsWith("/api/user/login") ||
                uri.startsWith("/css/") ||
                uri.startsWith("/js/") ||
                uri.startsWith("/images/") ||
                "/".equals(uri) ||
                uri.isEmpty();

        String token = request.getHeader("token");

        // 如果是白名单路径，直接放行
        if (isWhiteList) {
            System.out.println("白名单路径，放行");
            filterChain.doFilter(request, response);
            return;
        }

        // 如果不是白名单路径且没有 token，返回 401
        if (!StringUtils.hasLength(token)) {
            System.out.println("受保护资源，缺少 token");
            response.setStatus(401);
            Map<String, Object> result = new HashMap<>();
            result.put("code", 401);
            result.put("message", "未授权访问，请先登录获取 token");
            result.put("success", false);
            response.getWriter().write(JSON.toJSONString(result));
            return;
        }


        try {
            // 通过redis存的角色信息重新保存到springsecurity上下文中 便于请求中获取授权信息
            Map<String, Object> claims = JwtUtil.parseJwt(token);
            Object obj = claims.get("userId");
            Long userId = Long.valueOf(obj.toString());

            // 根据id从redis中获取授权信息
            String role = redisTemplate.opsForValue().get("user:role:" + userId);

            ArrayList<SimpleGrantedAuthority> authorities = new ArrayList<>();

            if (role != null){
                authorities.add(new SimpleGrantedAuthority(role));

                UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken = new UsernamePasswordAuthenticationToken(userId, null, authorities);

                SecurityContextHolder.getContext().setAuthentication(usernamePasswordAuthenticationToken);
                System.out.println("usernamePassword = "+ usernamePasswordAuthenticationToken);
                filterChain.doFilter(request, response);
                return;
            }

            response.setStatus(401);
            Map<String, Object> result = new HashMap<>();
            result.put("code", 401);
            result.put("message", "角色授权信息已在redis已过期 请重新登录");
            result.put("success", false);
            response.getWriter().write(JSON.toJSONString(result));
            return;

//                    // jwt支持续期 不足30分钟自动续1个小时
//                 Date expiration = claim.getExpiration();
//                 if (JwtUtil.isNeedRenew(expiration)){
//                 // token过期时间不足20分钟
//                 String jwt = JwtUtil.getJwt(claim);
//                 Result jwtResult = Result.success(jwt);
//                 String jsonJWT = JSON.toJSONString(jwtResult);
//                 response.getWriter().write(jsonJWT);
//                 }
//
//                 System.out.println("claim =" + claim);

        } catch (Exception e) {

            System.out.println("异常信息 ： " + e.getMessage());
            // jwt解析失败 跳到SpringSecurity 处理
            filterChain.doFilter(request, response);

        }
    }
}

