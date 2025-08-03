package com.xxqqyy.controller;

import com.xxqqyy.common.ApiResponse;
import com.xxqqyy.common.ErrorCode;
import com.xxqqyy.domain.dto.LoginRequestDto;
import com.xxqqyy.domain.dto.RegisterRequestDto;
import com.xxqqyy.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.TimeUnit;

@RestController
@RequestMapping("/auth")
public class LoginController {

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public ApiResponse login(@RequestBody LoginRequestDto loginRequestDto) {
        return userService.login(loginRequestDto);
    }

    @PostMapping("/logout")
    public ApiResponse logout(HttpServletRequest request) {
        return userService.logout(request);
    }

    @PostMapping("/send-code")
    public ApiResponse sendCode(@RequestBody Map<String, String> payload) {
        String email = payload.get("email");
        if (email == null ) {
            return ApiResponse.fail(ErrorCode.OPERATION_FAILED.getCode() ,"请输入合法校园邮箱");
        }

        return userService.sendCode(email);


    }

    @PostMapping("/register")
    public ApiResponse register(@RequestBody RegisterRequestDto dto) {
        Boolean isVerify=userService.codeVerify(dto);

        if(!isVerify){
            return ApiResponse.fail(ErrorCode.OPERATION_FAILED);
        }

        Long count=userService.getEmailNum(dto.getEmail());

        if(count>0){
            return ApiResponse.fail(ErrorCode.EMAILEXIST);
        }
        Long count1=userService.getUsernameNum(dto.getUsername());
        if(count1>0){
            return ApiResponse.fail(ErrorCode.USERNAMEEXIST);
        }


        userService.register(dto);




        return ApiResponse.success("注册成功");
    }





}
