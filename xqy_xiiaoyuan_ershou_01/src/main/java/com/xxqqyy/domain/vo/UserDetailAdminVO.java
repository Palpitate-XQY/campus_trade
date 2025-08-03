package com.xxqqyy.domain.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDetailAdminVO {
    private Long id;
    private String username;
    private String nickname;
    private String email;
    private String status;
    //是否认证用户（校园邮箱验证）
    private Integer isVerified;
    //所属校区ID
    private Long campusId;
    //用户角色：student/admin
    private String role;
    private Long productCount;
    private Long reportCount;

    private Date createdAt;
}
