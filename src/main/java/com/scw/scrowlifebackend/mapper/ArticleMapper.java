package com.scw.scrowlifebackend.mapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.scw.scrowlifebackend.entity.article.Article;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ArticleMapper extends BaseMapper<Article> {
}
