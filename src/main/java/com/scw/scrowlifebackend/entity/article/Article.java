package com.scw.scrowlifebackend.entity.article;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.scw.scrowlifebackend.enums.ArticleStatus;

import java.time.LocalDateTime;

import static com.fasterxml.jackson.annotation.JsonProperty.Access.WRITE_ONLY;

@TableName("article_list")
public class Article {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Integer authorId;
    private Integer categoryId;
    private Integer topCategoryId;
    private String title;
    private String summary; //摘要，创建时截取
    private String content;
    private String coverUrl;
    private ArticleStatus status; //'0草稿 1已发布 2下架 3删除'
    private Integer viewCount=0;
    private Integer likeCount=0;
    private Integer commentCount=0;
    private Integer collectCount=0;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    @JsonProperty(access = WRITE_ONLY)
    private Number isDelete=0; // 0: false, 1: true

}
