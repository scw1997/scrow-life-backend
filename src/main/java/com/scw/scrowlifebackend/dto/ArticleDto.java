package com.scw.scrowlifebackend.dto;

import com.scw.scrowlifebackend.enums.ArticleStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;


public class ArticleDto {
    @Data
    static public class getList{
        @NotNull(message = "pageNo不能为空")
        private Integer pageNo;
        @NotNull(message = "pageSize不能为空")
        private Integer pageSize;
        private String categoryId;
    }
    static public class getCategoryTree{

    }
    static public class release{
        @NotNull(message = "文章ID不能为空")
        private Long id;
        @NotNull(message = "文章作者ID不能为空")
        private Integer authorId;
        @NotNull(message = "文章分类ID不能为空")
        private Integer categoryId;
        @NotNull(message = "文章顶层分类ID不能为空")
        private Integer topCategoryId;
        @NotNull(message = "文章标题不能为空")
        private String title;
        @NotNull(message = "文章摘要不能为空")
        private String summary; //摘要，创建时截取
        @NotBlank(message = "文章内容不能为空")
        private String content;
        private String coverUrl;
        private ArticleStatus status; //'0草稿 1已发布 2下架 3删除'
    }
    static public class edit extends release{

    }


}
