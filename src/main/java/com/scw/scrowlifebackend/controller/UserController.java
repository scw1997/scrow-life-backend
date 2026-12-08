package com.scw.scrowlifebackend.controller;

import com.scw.scrowlifebackend.dto.UserDto;
import com.scw.scrowlifebackend.entity.Jwt;
import com.scw.scrowlifebackend.entity.User;
import com.scw.scrowlifebackend.group.UserGroup;
import com.scw.scrowlifebackend.entity.Response;
import com.scw.scrowlifebackend.service.EmailCodeService;
import com.scw.scrowlifebackend.service.UserService;
import com.scw.scrowlifebackend.vo.UserVo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
@Slf4j
public class UserController {

    private final UserService userService;
    private final EmailCodeService emailService;

    @PostMapping("/register")
    public Response register(@RequestBody @Validated(UserGroup.CreateUserGroup.class) UserDto user ) {
        userService.register(user);
        return Response.success(null);
    }

    @PostMapping("/send_code")
    public Response sendCode(@RequestBody @Validated(UserGroup.SendCodeGroup.class) UserDto user) {
        emailService.sendCode(user.getEmail());
        return Response.success(null);
    }
    @PostMapping("/login")
    public Response login(@RequestBody @Validated(UserGroup.LoginGroup.class) UserDto params) {
        UserVo.LoginRes data = userService.login(params);
        return Response.success(data);
    }

    @PostMapping("/find_pwd")
    public Response findPwd(@RequestBody @Validated(UserGroup.CreateUserGroup.class) UserDto params) {
        User data = userService.findPwd(params);
        return Response.success(data);
    }
    @GetMapping("/get_my_info")
    public Response getMyInfo(@RequestHeader("Authorization") String token) {
        String formatToken = token.startsWith("Bearer ") ? token.substring(7) : token;
        int userid = Jwt.getClaim(formatToken,"id",Integer.class);
        User data = userService.getMyInfo(userid);
        return Response.success(data);
    }
}
