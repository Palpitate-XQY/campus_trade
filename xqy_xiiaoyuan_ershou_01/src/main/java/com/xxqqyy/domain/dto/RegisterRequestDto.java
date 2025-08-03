package com.xxqqyy.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RegisterRequestDto {
    private String username;
    //密码（加密存储）
    private String password;
    //邮箱
    private String email;

    private String code;
    //校区id
    private Long campusId;


}
