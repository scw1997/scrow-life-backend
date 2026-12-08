package com.scw.scrowlifebackend.entity;

import jakarta.validation.constraints.NotNull;

public class Article {
    @NotNull(message = "文章ID不能为空")
    private Integer id;
    @NotNull(message = "文章标题不能为空")
    private String title;
    @NotNull(message = "文章摘要不能为空")
    private String summary; //摘要，创建时截取
    @NotNull(message = "文章内容不能为空")
    private String content;
    @NotNull(message = "文章作者ID不能为空")
    private Integer authorId;
    private String coverUrl;
    //设置默认值
    private Integer viewCount;
    @NotNull
    private Integer likeCount;
    @NotNull
    private Integer commentCount;
    @NotNull
    private Integer collectCount;
    private String createdAt;
    private String updatedAt;

    private Number isDelete; // 0: false, 1: true

}
