package com.scw.scrowlifebackend.dto;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

public class UserDto {
    @Data
    static public class Register{
        @NotBlank(message = "用户名不可为空")
        private String username;
        @NotBlank(message = "密码不可为空")
        private String password;
        @NotBlank(message = "邮箱不可为空")
        private String email;
        @NotBlank(message = "确认密码不可为空")
        private String confirmPassword;
        @NotBlank(message = "邮箱验证码不可为空")
        private String emailCode;
    }
    @Data
    static public class Login{
        @NotBlank(message = "用户名不可为空")
        private String username;
        @NotBlank(message = "密码不可为空")
        private String password;
    }
    @Data
    static public class SendCode{
        @NotBlank(message = "用户ID不可为空")
        private Integer id;
        @NotBlank(message = "邮箱不可为空")
        private String email;
    }
    @Data
    static public class FindPwd extends Register{
    }
}
