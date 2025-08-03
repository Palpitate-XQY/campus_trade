package com.xxqqyy.domain.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserAdminVO {
    private Long id;
    private String username;
    private String nickname;
    private String email;
    private Integer isVerified;
    //所属校区ID
    private Long campusId;
    private String role;
    private String status; // active / disabled
    private Date createdAt;
}
