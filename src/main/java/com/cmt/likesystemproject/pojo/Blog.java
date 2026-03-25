package com.cmt.likesystemproject.pojo;

public class Blog {
    private Long userId;
    private Long fansCount;
    private Long likeCount;


    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getFansCount() {
        return fansCount;
    }

    public void setFansCount(Long fansCount) {
        this.fansCount = fansCount;
    }

    public Long getLikeCount() {
        return likeCount;
    }

    public void setLikeCount(Long likeCount) {
        this.likeCount = likeCount;
    }

    public Blog() {
    }

    public Blog(Long userId, Long fansCount, Long likeCount) {
        this.userId = userId;
        this.fansCount = fansCount;
        this.likeCount = likeCount;
    }
}
