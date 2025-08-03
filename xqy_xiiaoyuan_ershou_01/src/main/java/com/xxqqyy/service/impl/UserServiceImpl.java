package com.xxqqyy.service.impl;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xxqqyy.common.ApiResponse;
import com.xxqqyy.common.ErrorCode;
import com.xxqqyy.common.PageResponse;
import com.xxqqyy.domain.dto.*;
import com.xxqqyy.domain.entity.LoginUser;
import com.xxqqyy.domain.entity.Product;
import com.xxqqyy.domain.entity.Report;
import com.xxqqyy.domain.entity.User;
import com.xxqqyy.domain.vo.UserAdminVO;
import com.xxqqyy.domain.vo.UserDetailAdminVO;
import com.xxqqyy.domain.vo.UserInfoVO;
import com.xxqqyy.mapper.ProductMapper;
import com.xxqqyy.mapper.ReportMapper;
import com.xxqqyy.mapper.UserMapper;
import com.xxqqyy.service.UserService;
import com.xxqqyy.utils.BeanCopyUtils;
import com.xxqqyy.utils.JwtUtils;
import com.xxqqyy.utils.RedisCache;
import com.xxqqyy.utils.SecurityUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.TimeUnit;

/**
 * 用户信息表(User)表服务实现类
 *
 * @author makejava
 * @since 2025-07-09 14:31:08
 */
@Service
@Slf4j
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtils jwtUtils;


    @Autowired
    private RedisCache redisCache;

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private ProductMapper productMapper;
    @Autowired
    private ReportMapper reportMapper;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Override
    public ApiResponse login(LoginRequestDto loginRequestDto) {

        String username = loginRequestDto.getUsername();
        String password = loginRequestDto.getPassword();

        UsernamePasswordAuthenticationToken authToken =
                new UsernamePasswordAuthenticationToken(username,password);

        Authentication authenticate = authenticationManager.authenticate(authToken);
        SecurityContextHolder.getContext().setAuthentication(authenticate);

        LoginUser loginUser = (LoginUser)authenticate.getPrincipal();

        User user = loginUser.getUser();
        Long id = user.getId();

        String jwt = jwtUtils.generateToken(user);

//        redisTemplate.opsForValue().set("login:token:" + jwt, JSON.toJSONString(id), 1, TimeUnit.DAYS);


        redisCache.setCacheObject("login:token" + jwt, loginUser, 1, TimeUnit.DAYS);


        Map<String,String> map =new HashMap<>();
        map.put("token",jwt);

        log.info("用户[{}]登录成功，token已生成", username);

        return ApiResponse.success(map);
    }

    @Override
    public ApiResponse logout(HttpServletRequest request) {
        String authHeader = request.getHeader("Authorization");

        String token = null;
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            token = authHeader.substring(7);
        }else {
            return ApiResponse.fail(ErrorCode.NO_AUTH,"未登录");
        }


        redisCache.deleteObject("login:token"+token);

        return ApiResponse.success("退出登录成功");
    }

    @Override
    public ApiResponse sendCode(String email) {
        String code = String.valueOf(new Random().nextInt(900000) + 100000);

        redisCache.setCacheObject("register:code:" + email, code, 5, TimeUnit.MINUTES);

        // TODO: 实际调用邮件服务
        System.out.println("模拟发送邮件验证码：" + code + " 到邮箱：" + email);
        return ApiResponse.success("验证码已发送，请查收");

    }


    @Override
    public ApiResponse<UserInfoVO> getUserInfo() {
        Long userId = SecurityUtils.getUserId();

        User user = userMapper.selectById(userId);
        UserInfoVO userInfoVo = BeanCopyUtils.copy(user , UserInfoVO.class);

        return ApiResponse.success(userInfoVo);
    }

    @Override
    public ApiResponse updateUserInfo(UserUpdateDto userUpdateDto) {
        Long userId = SecurityUtils.getUserId();
        LambdaUpdateWrapper<User> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.eq(User::getId, userId)
                .set(StringUtils.hasText(userUpdateDto.getNickname()) ,User::getNickname, userUpdateDto.getNickname())
                .set(StringUtils.hasText(userUpdateDto.getAvatar()),User::getAvatarUrl, userUpdateDto.getAvatar())
                .set(userUpdateDto.getCampusId()!=null,User::getCampusId, userUpdateDto.getCampusId());
        userMapper.update(null, updateWrapper);
        return ApiResponse.success();
    }

    @Override
    public ApiResponse updateUserPassword(UserPasswordDto userPasswordDto) {
        if (!StringUtils.hasText(userPasswordDto.getCode())) {
            return ApiResponse.fail(ErrorCode.INVALID_CODE, "验证码不能为空");
        }
        if (!StringUtils.hasText(userPasswordDto.getNewPassword()) || !StringUtils.hasText(userPasswordDto.getConfirmPassword())) {
            return ApiResponse.fail(ErrorCode.INVALID_CODE, "新密码和确认密码不能为空");
        }

        Long userId = SecurityUtils.getUserId();
        User user = userMapper.selectById(userId);
        if (user == null) {
            return ApiResponse.fail(ErrorCode.USER_NOT_FOUND);
        }
        String email = user.getEmail();
        String redisKey = "register:code:" + email;
        String code = redisCache.getCacheObject(redisKey);
        if (code == null || !code.equals(userPasswordDto.getCode())) {
            return ApiResponse.fail(ErrorCode.INVALID_CODE);
        }
        if(!userPasswordDto.getNewPassword().equals(userPasswordDto.getConfirmPassword())){
            return ApiResponse.fail(ErrorCode.OPERATION_FAILED,"两次密码输入不一致");
        }
        String encodedPassword = passwordEncoder.encode(userPasswordDto.getNewPassword());
        LambdaUpdateWrapper<User> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.eq(User::getId, userId)
                .set(User::getPassword, encodedPassword);
        userMapper.update(null, updateWrapper);
        return ApiResponse.success("密码更新成功");
    }

    @Override
    public ApiResponse<PageResponse<UserAdminVO>> getUserList(Integer page , Integer size , String keyword , String status) {
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(keyword)) {
            queryWrapper.and(wrapper -> wrapper
                    .like(User::getUsername, keyword)
                    .or()
                    .like(User::getNickname, keyword)
                    .or()
                    .like(User::getEmail, keyword));
        }
        if (StringUtils.hasText(status)) {
            queryWrapper.eq(User::getStatus, status);
        }
        queryWrapper.orderByDesc(User::getCreatedAt);

        Page<User> userPage = new Page(page,size);
        page(userPage, queryWrapper);
        List<User> userPageRecords = userPage.getRecords();
        List<UserAdminVO> userAdminVOS = BeanCopyUtils.copyList(userPageRecords , UserAdminVO.class);

        PageResponse<UserAdminVO> response=new PageResponse<>(userPage.getTotal(),userPage.getPages(),page,size,userAdminVOS);
        return ApiResponse.success(response);
    }

    @Override
    public ApiResponse disableUserById(Long id) {
        LambdaUpdateWrapper<User> lambdaUpdateWrapper=new LambdaUpdateWrapper<>();
        lambdaUpdateWrapper.eq(User::getId,id)
                .set(User::getStatus,"disable");
        userMapper.update(lambdaUpdateWrapper);

        return ApiResponse.success();
    }

    @Override
    public ApiResponse enableUserById(Long id) {
        LambdaUpdateWrapper<User> lambdaUpdateWrapper=new LambdaUpdateWrapper<>();
        lambdaUpdateWrapper.eq(User::getId,id)
                .set(User::getStatus,"active");
        userMapper.update(lambdaUpdateWrapper);

        return ApiResponse.success();
    }

    @Override
    public ApiResponse<UserDetailAdminVO> getUserDetailById(Long id) {
        User user = userMapper.selectById(id);
        if(user == null){
            return ApiResponse.fail(ErrorCode.USER_NOT_FOUND);
        }
        UserDetailAdminVO userDetailAdminVO = BeanCopyUtils.copy(user, UserDetailAdminVO.class);
        userDetailAdminVO.setProductCount(getProductCountByUserId(id));
        userDetailAdminVO.setReportCount(getReportCountByUserId(id));
        return ApiResponse.success(userDetailAdminVO);
    }

    @Override
    public ApiResponse adminLogin(AdminLoginDto adminLoginDto) {
        String username = adminLoginDto.getUsername();
        String password = adminLoginDto.getPassword();
        UsernamePasswordAuthenticationToken authToken =
                new UsernamePasswordAuthenticationToken(username,password);

        Authentication authenticate = authenticationManager.authenticate(authToken);
        SecurityContextHolder.getContext().setAuthentication(authenticate);

        LoginUser loginUser = (LoginUser)authenticate.getPrincipal();

        User user = loginUser.getUser();
        Long id = user.getId();

        String jwt = jwtUtils.generateToken(user);

//        redisTemplate.opsForValue().set("login:token:" + jwt, JSON.toJSONString(id), 1, TimeUnit.DAYS);


        redisCache.setCacheObject("login:token" + jwt, loginUser, 1, TimeUnit.DAYS);


        Map<String,String> map =new HashMap<>();
        map.put("token",jwt);

        log.info("用户[{}]登录成功，token已生成", username);

        return ApiResponse.success(map);

    }

    @Override
    public ApiResponse adminLogout(HttpServletRequest request) {
        String authHeader = request.getHeader("Authorization");

        String token = null;
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            token = authHeader.substring(7);
        }else {
            return ApiResponse.fail(ErrorCode.NO_AUTH,"未登录");
        }


        redisCache.deleteObject("login:token"+token);

        return ApiResponse.success("退出登录成功");
    }

    @Override
    public Long getTotalUsers() {
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getStatus, "active");
        Long count = userMapper.selectCount(queryWrapper);
        return count != null ? count : 0L;
    }

    private Long getReportCountByUserId(Long id) {
        LambdaUpdateWrapper<Report> reportQueryWrapper = new LambdaUpdateWrapper<>();
        reportQueryWrapper.eq(Report::getReporterId, id);
        return reportMapper.selectCount(reportQueryWrapper);

    }

    private Long getProductCountByUserId(Long id) {
        LambdaQueryWrapper<Product> productQueryWrapper = new LambdaQueryWrapper<>();
        productQueryWrapper.eq(Product::getSellerId, id);
        return productMapper.selectCount(productQueryWrapper);
    }

    @Override
    public Boolean codeVerify(RegisterRequestDto dto) {
        String redisKey = "register:code:" + dto.getEmail();
        String code1 = dto.getCode();

        String code = redisCache.getCacheObject(redisKey);


        if(code1.equals(code)){
            return true;
        }else{
            return false;
        }

    }

    @Override
    public Long getEmailNum(String email) {
        return userMapper.selectCount(new LambdaQueryWrapper<User>().eq(User::getEmail,email));
    }

    @Override
    public void register(RegisterRequestDto dto) {
        dto.setPassword(passwordEncoder.encode(dto.getPassword()));
        User copy = BeanCopyUtils.copy(dto , User.class);



        copy.setIsVerified(1);
        copy.setRole("student");
        copy.setStatus("active");

        String redisKey = "register:code:" + dto.getEmail();
        userMapper.insert(copy);
        redisCache.deleteObject(redisKey);
    }

    @Override
    public Long getUsernameNum(String username) {
        return userMapper.selectCount(new LambdaQueryWrapper<User>().eq(User::getUsername,username));
    }

    @Override
    public String getUserNameById(Long id) {
        User user = userMapper.selectById(id);
        if(user!=null){
            return user.getUsername();
        }
        return null;
    }




}
