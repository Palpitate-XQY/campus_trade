package com.xxqqyy.service;
import com.baomidou.mybatisplus.extension.service.IService;
import com.xxqqyy.common.ApiResponse;
import com.xxqqyy.common.PageResponse;
import com.xxqqyy.domain.dto.*;
import com.xxqqyy.domain.entity.User;
import com.xxqqyy.domain.vo.UserAdminVO;
import com.xxqqyy.domain.vo.UserDetailAdminVO;
import com.xxqqyy.domain.vo.UserInfoVO;

import javax.servlet.http.HttpServletRequest;

/**
 * 用户信息表(User)表服务接口
 *
 * @author makejava
 * @since 2025-07-09 14:31:08
 */
public interface UserService extends IService<User> {
    ApiResponse login(LoginRequestDto loginRequestDto);

    ApiResponse logout(HttpServletRequest request);

    ApiResponse sendCode(String email);

    Boolean codeVerify(RegisterRequestDto dto);

    Long getEmailNum(String email);

    void register(RegisterRequestDto dto);

    Long getUsernameNum(String username);


    String getUserNameById(Long id);

    ApiResponse<UserInfoVO> getUserInfo();

    ApiResponse updateUserInfo(UserUpdateDto userUpdateDto);

    ApiResponse updateUserPassword(UserPasswordDto userPasswordDto);

    ApiResponse<PageResponse<UserAdminVO>> getUserList(Integer page , Integer size , String keyword , String status);

    ApiResponse disableUserById(Long id);

    ApiResponse enableUserById(Long id);

    ApiResponse<UserDetailAdminVO> getUserDetailById(Long id);

    ApiResponse adminLogin(AdminLoginDto adminLoginDto);

    ApiResponse adminLogout(HttpServletRequest request);

    Long getTotalUsers();
}
