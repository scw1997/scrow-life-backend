package com.scw.scrowlifebackend.vo;

import com.scw.scrowlifebackend.entity.User;
import lombok.AllArgsConstructor;
import lombok.Data;

public class UserVo {
    @Data
    @AllArgsConstructor
    static public class LoginRes{
        private String token;
        private User user;
    }

}
