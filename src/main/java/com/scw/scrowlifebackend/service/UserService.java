package com.scw.scrowlifebackend.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.scw.scrowlifebackend.dto.UserDto;
import com.scw.scrowlifebackend.entity.Jwt;
import com.scw.scrowlifebackend.group.UserGroup;
import com.scw.scrowlifebackend.mapper.UserMapper;
import com.scw.scrowlifebackend.entity.MyException;
import com.scw.scrowlifebackend.entity.User;
import com.scw.scrowlifebackend.vo.UserVo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.HashMap;
import java.util.Map;


@Service
@RequiredArgsConstructor
public class UserService {
    private final UserMapper userMapper;
    private final EmailCodeService emailService;


    @Transactional
    public void register(UserDto params) {
        // 1. 校验邮箱验证码（只有创建时才有这个字段）
        Boolean checked = emailService.checkCode(params.getEmailCode(),params.getEmail() );
        if (!checked) {
            throw new MyException(400, "邮箱验证码错误或已过期");
        }

        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUsername, params.getUsername()).or().eq(User::getEmail, params.getEmail());
        if(userMapper.exists(wrapper)) {
            throw new MyException(400, "用户名或邮箱已存在");
        }

       User user = new User();
       user.setUsername(params.getUsername());
       user.setPassword(params.getPassword());
       user.setEmail(params.getEmail());
       int count = userMapper.insert(user);
       if(count != 1){
            throw new MyException(500, "注册失败");
        }

    }

    public UserVo.LoginRes login( UserDto params){
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        //查找用户名或者邮箱与传递过来的username匹配并且密码正确的用户
        wrapper.and(w->w.eq(User::getUsername, params.getUsername()).or().eq(User::getEmail, params.getUsername())).eq(User::getPassword, params.getPassword());;
        User matchUser = userMapper.selectOne(wrapper);
        if(matchUser != null){
            Map<String, Object> claims = new HashMap<>() ;
            claims.put("id", matchUser.getId());
            claims.put("username", matchUser.getUsername());
            claims.put("email", matchUser.getEmail());
            String token = Jwt.generateToken("token",claims);
            return new UserVo.LoginRes(token, matchUser);
        }
        throw new MyException(400, "用户不存在或账号密码错误");
    }
}
