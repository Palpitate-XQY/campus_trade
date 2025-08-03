package com.xxqqyy.domain.entity;
import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
/**
 * 求购与标签关联表(PurchaseRequestTag)表实体类
 *
 * @author makejava
 * @since 2025-07-09 14:31:08
 */
@SuppressWarnings("serial")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("purchase_request_tag")
public class PurchaseRequestTag {
    //求购ID
    @TableId
    private Long purchaseRequestId;
    //标签ID

    private Long tagId;
}
