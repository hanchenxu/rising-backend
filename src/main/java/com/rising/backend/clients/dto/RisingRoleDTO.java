package com.rising.backend.clients.dto;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

@Data
@ApiModel(description = "角色类")
@EqualsAndHashCode(callSuper = false)
@TableName("rising_roles")
public class RisingRoleDTO {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "角色ID",example = "1")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @ApiModelProperty("角色名称")
    @TableField("role_name")
    private String roleName;

    @ApiModelProperty("可访问路由ID")
    @TableField("route_ids")
    private String routeIds;

    @ApiModelProperty("角色状态")
    @TableField(value = "role_state",fill = FieldFill.INSERT)
    private Integer roleState;

    @ApiModelProperty("创建时间")
    @TableField(value = "gmt_create",fill = FieldFill.INSERT)
    private Date gmtCreate;

    @ApiModelProperty("更新时间")
    @TableField(value = "gmt_modified",fill = FieldFill.INSERT_UPDATE)
    private Date gmtModified;
}
