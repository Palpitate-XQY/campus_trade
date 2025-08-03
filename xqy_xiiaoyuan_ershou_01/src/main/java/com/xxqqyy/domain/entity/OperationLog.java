package com.xxqqyy.domain.entity;
import java.util.Date;
import java.io.Serializable;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
/**
 * 管理员操作日志表(OperationLog)表实体类
 *
 * @author makejava
 * @since 2025-07-09 14:31:08
 */
@SuppressWarnings("serial")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("operation_log")
public class OperationLog {
    //日志ID
    @TableId
    private Long id;
    //操作管理员ID
    private Long adminId;
    //操作名称
    private String operation;
    //目标类型
    private String targetType;
    //目标数据ID
    private Long targetId;
    //操作IP地址
    private String ipAddress;
    //操作时间
    @TableField(fill = FieldFill.INSERT)
    private Date createdAt;
}
