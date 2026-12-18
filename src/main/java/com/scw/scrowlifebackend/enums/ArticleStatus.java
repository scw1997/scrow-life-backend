package com.scw.scrowlifebackend.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;

public enum ArticleStatus {

    DRAFT(0, "草稿"),
    PUBLISHED(1, "已发布"),
    OFFLINE(2, "已下架"),
    DELETED(3, "已删除");

    @EnumValue // 告诉 MyBatis-Plus：数据库里存这个值
    @JsonValue
    private final int code;
    private final String label;

    ArticleStatus(int code, String label) {
        this.code = code;
        this.label = label;
    }
}

