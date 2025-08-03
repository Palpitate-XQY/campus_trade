package com.xxqqyy.adminController;

import com.xxqqyy.common.ApiResponse;
import com.xxqqyy.domain.dto.AdminLoginDto;
import com.xxqqyy.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/admin")
public class AdminLoginController {

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public ApiResponse login(@RequestBody AdminLoginDto adminLoginDto) {
        return userService.adminLogin(adminLoginDto);
    }
    @DeleteMapping("/logout")
    public ApiResponse logout(HttpServletRequest request) {
        return userService.adminLogout(request);
    }

}
