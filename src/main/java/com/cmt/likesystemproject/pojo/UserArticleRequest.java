package com.cmt.likesystemproject.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

//用户点赞以及取消点赞
//储存前端需要返回给后端的值
@NoArgsConstructor
@AllArgsConstructor
@Data
public class UserArticleRequest {
    private Long userId;
    private Long articleId;

    private String content;


}
