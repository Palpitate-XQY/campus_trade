package com.xxqqyy.controller;

import com.xxqqyy.common.ApiResponse;
import com.xxqqyy.domain.dto.UserPasswordDto;
import com.xxqqyy.domain.dto.UserUpdateDto;
import com.xxqqyy.domain.vo.UserInfoVO;
import com.xxqqyy.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/me")
    public ApiResponse<UserInfoVO> getUserInfo() {
        return userService.getUserInfo();
    }

    @PutMapping("/me")
    public ApiResponse updateUserInfo(@RequestBody UserUpdateDto userUpdateDto ){
        return userService.updateUserInfo(userUpdateDto);
    }

    @PutMapping("/password")
    public ApiResponse updateUserPassword(@RequestBody UserPasswordDto userPasswordDto) {
        return userService.updateUserPassword(userPasswordDto);
    }

}
