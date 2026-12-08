package com.scw.scrowlifebackend.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import static com.fasterxml.jackson.annotation.JsonProperty.Access.WRITE_ONLY;

@Data
@RequiredArgsConstructor
@TableName("sys_user")
public class User {

    @TableId(type = IdType.AUTO)
    @NotNull(message = "用户ID不能为空")
    private Integer id;
    @NotBlank(message = "用户名不能为空")
    private String username;
    @NotBlank(message = "密码不能为空")
    @JsonProperty(access = WRITE_ONLY)
    private String password;
    @NotBlank(message = "邮箱不能为空")
    private String email;
    private String avatar;
    private String createdAt;
    @TableField(update = "NOW()")
    private String updatedAt;
    @JsonProperty(access = WRITE_ONLY)
    private Integer isDelete; // 0: false, 1: true
}
