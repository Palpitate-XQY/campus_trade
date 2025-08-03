package com.xxqqyy.adminController;

import com.xxqqyy.common.ApiResponse;
import com.xxqqyy.common.PageResponse;
import com.xxqqyy.domain.vo.UserAdminVO;
import com.xxqqyy.domain.vo.UserDetailAdminVO;
import com.xxqqyy.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/user")
public class AdminUserController {

    @Autowired
    private UserService userService;
    @GetMapping("/list")
    public ApiResponse<PageResponse<UserAdminVO>> getUserList(Integer page,Integer size,String keyword,String status){
        return userService.getUserList(page, size, keyword, status);
    }

    @PutMapping("/{id}/disable")
    public ApiResponse disableUser(@PathVariable("id") Long id){
        return userService.disableUserById(id);
    }
    @PutMapping("/{id}/enable")
    public ApiResponse enableUser(@PathVariable("id") Long id){
        return userService.enableUserById(id);
    }

    @GetMapping("/{id}")
    public ApiResponse<UserDetailAdminVO> getUserDetail(@PathVariable("id") Long id){
        return userService.getUserDetailById(id);
    }
}
