package com.scw.scrowlifebackend.entity.article;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

import static com.fasterxml.jackson.annotation.JsonProperty.Access.WRITE_ONLY;

@Data
@AllArgsConstructor
@TableName("article_category")
public class ArticleCategory {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String code;
    private String name;
    private Integer status; //0或1，1表示正常，0表示禁用
    private Integer parentId; //父ID（父菜单此值为0）
    private Integer sort; //排序（只针对同级别）
    private Integer level; //级别（1表示一级菜单，2表示二级菜单，依此类推）
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    @JsonProperty(access = WRITE_ONLY)
    private Number isDelete=0; // 0: false, 1: true
}
