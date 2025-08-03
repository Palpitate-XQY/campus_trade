package com.xxqqyy.domain.entity;
import java.util.Date;
import java.io.Serializable;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 用户信息表(User)表实体类
 *
 * @author makejava
 * @since 2025-07-09 14:31:08
 */
@SuppressWarnings("serial")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("user")
public class User implements Serializable{
    //用户ID
    @TableId
    private Long id;
    //用户名
    private String username;
    //密码（加密存储）
    private String nickname;
    private String password;
    //邮箱
    private String email;
    //是否认证用户（校园邮箱验证）
    private Integer isVerified;
    //所属校区ID
    private Long campusId;
    //用户角色：student/admin
    private String role;
    //头像地址
    private String avatarUrl;
    //账号状态
    private String status;
    //注册时间
    @TableField(fill = FieldFill.INSERT)
    private Date createdAt;
    //更新时间
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Date updatedAt;
    @TableLogic
    private Integer isDeleted;
}
