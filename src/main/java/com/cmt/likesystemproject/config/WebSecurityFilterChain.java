package com.cmt.likesystemproject.config;

import com.alibaba.fastjson2.JSON;
import com.cmt.likesystemproject.control.MyUserDetail;
import com.cmt.likesystemproject.util.JwtAuthenticationFilter;
import com.cmt.likesystemproject.util.JwtUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@Configuration
@EnableWebSecurity
@EnableGlobalMethodSecurity(prePostEnabled = true)  // ← 必须开启
public class WebSecurityFilterChain {

    @Autowired
    private JwtAuthenticationFilter jwtAuthenticationFilter;


    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                // 根据需求未登录就进行访问的页面则拦截并返回401
                .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )
                .exceptionHandling(exception -> exception
                        .authenticationEntryPoint(authenticationEntryPoint())

//                        .accessDeniedHandler(accessDeniedHandler())

                )
                .authorizeHttpRequests(auth -> auth
                        //指定某些特定的请求路径可以无需认证直接访问
                        .requestMatchers("/api/visitor/login", "/css/**", "/js/**", "/images/**").permitAll()
                        // 匹配所有未被前面 .requestMatchers() 处理过的请求 需要认证
                        .anyRequest().authenticated()
                )
                // formLogin的重定向优先级比异常处理高 所以注释
                .formLogin(form -> form
                                .loginPage("/api/visitor/login")
                                // 登录成功后跳转的页面 true参数代表忘记用户在未登录前强行跳转的路径  需求中不要求重定向不需要使用
//                        .defaultSuccessUrl("/", true)
                                .successHandler(authenticationSuccessHandler())
                                .failureUrl("/login?error")
                                .permitAll()
                )

                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/login?logout")
                        .invalidateHttpSession(true)
                        .clearAuthentication(true)
                        .permitAll()
                )
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }


    @Bean
    public AuthenticationEntryPoint authenticationEntryPoint() {
        return (request, response, authException) -> {
            response.setStatus(401);
            response.setContentType("application/json;charset=UTF-8");

            Map<String, Object> result = new HashMap<>();
            result.put("code", 401);
            result.put("message", "未登录，请先登录");
            result.put("success", false);

            response.getWriter().write(JSON.toJSONString(result));
        };
    }

    // TODO 方法没被执行 可能是依赖以及冲突问题 后期改
//    // 当用户访问没权限的接口时返回403
//    @Bean
//    public AccessDeniedHandler accessDeniedHandler() {
//        return new AccessDeniedHandler() {
//            @Override
//            public void handle(HttpServletRequest request, HttpServletResponse response, AccessDeniedException accessDeniedException) throws IOException, ServletException {
//                // 设置响应状态码
//                response.setStatus(HttpServletResponse.SC_FORBIDDEN);
//
//                System.out.println("AcessDeniedHandler被执行了");
//                // 设置响应类型为JSON
//                response.setContentType("application/json;charset=UTF-8");
//
//                // 构建返回数据
//                Map<String, Object> result = new HashMap<>();
//                result.put("code", 403);
//                result.put("message", "权限不足，无法访问该资源");
//                result.put("data", null);
//                result.put("timestamp", System.currentTimeMillis());
//
//                // 写入响应
//                PrintWriter out = response.getWriter();
//                out.write(new ObjectMapper().writeValueAsString(result));
//                out.flush();
//                out.close();
//            }
//        };
//    }


    // 用户登录成功后的执行逻辑  增加一个jwt的token令牌返回给前端 这样前端才有jwt令牌
    @Bean
    public AuthenticationSuccessHandler authenticationSuccessHandler() {
        return new AuthenticationSuccessHandler() {
            @Override
            public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication)
                    throws IOException, ServletException {
                response.setContentType("application/json;charset=UTF-8");
                MyUserDetail user = (MyUserDetail) authentication.getPrincipal();
                // 生成 JWT
                Map<String, Object> claims = new HashMap<>();
                // 将用户id放到JWT中生成token  id主键有唯一性
                claims.put("userId", user.getUserId());
                String token = JwtUtil.getJwt(claims);

                // 返回 JSON 数据
                Map<String, Object> result = new HashMap<>();
                result.put("code", 200);
                result.put("userName", user.getUsername());
                result.put("success", true);
                result.put("message", "登录成功");
                result.put("token", token);

                response.getWriter().write(JSON.toJSONString(result));

            }


        };
    }
}