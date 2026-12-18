package com.scw.scrowlifebackend.entity.article;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@TableName("article_content")
public class ArticleContent {
    @TableId(type = IdType.INPUT)
    private Long articleId;
    private String content;
}
