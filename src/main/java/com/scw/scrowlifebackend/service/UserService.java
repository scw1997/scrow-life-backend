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
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.HashMap;
import java.util.Map;


@Slf4j
@Service
@RequiredArgsConstructor
public class UserService {
    private final UserMapper userMapper;
    private final EmailCodeService emailService;
    private final StringRedisTemplate redisTemplate;


    @Transactional
    public void register(UserDto params) {
        // 1. 校验邮箱验证码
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

    @Transactional
    public UserVo.LoginRes login( UserDto params){
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        //查找用户名或者邮箱与传递过来的username匹配并且密码正确的用户
        wrapper.and(w->w.eq(User::getUsername, params.getUsername()).or().eq(User::getEmail, params.getUsername())).eq(User::getPassword, params.getPassword());;
        User matchUser = userMapper.selectOne(wrapper);
        String username = matchUser.getUsername();
        if(matchUser != null){
            Map<String, Object> claims = new HashMap<>() ;
            claims.put("id", matchUser.getId());
            claims.put("username", username);
            claims.put("email", matchUser.getEmail());
            //将当前用户的token存入redis，设置跟token一样的过期时间。用于控制一个账号不能同时多处登录
            String token = Jwt.generateToken(username,claims);
            String tokenRedisKey = "user:token:"+username;
            redisTemplate.opsForValue().set(tokenRedisKey, token, Jwt.EXPIRE_MILLIS, java.util.concurrent.TimeUnit.MILLISECONDS);
            return new UserVo.LoginRes(token, matchUser);
        }
        throw new MyException(400, "用户不存在或账号密码错误");
    }

    public User findPwd(UserDto params) {
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        //查找用户名或者邮箱与传递过来的username匹配并且密码正确的用户
        wrapper.eq(User::getUsername, params.getUsername()).eq(User::getEmail, params.getEmail());
        User matchUser = userMapper.selectOne(wrapper);
        if(matchUser != null){
            // 1. 校验邮箱验证码（只有创建时才有这个字段）
            Boolean checked = emailService.checkCode(params.getEmailCode(),params.getEmail() );
            if (!checked) {
                throw new MyException(400, "邮箱验证码错误或已过期");
            }
            matchUser.setPassword(params.getConfirmPassword());
            userMapper.updateById(matchUser);
            return matchUser;

        }
        throw new MyException(400, "用户不存在或账号密码错误");
    }

    public User getMyInfo(Integer userid) {
        User user = userMapper.selectById(userid);

        return user;
    }
}
