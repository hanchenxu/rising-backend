package com.rising.backend.clients.dto;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

@ApiModel(description = "用户类")
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("rising_users")
public class RisingUserDAO {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "用户ID",example = "1")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @ApiModelProperty("用户名称")
    @TableField("username")
    private String username;

    @ApiModelProperty("用户密码")
    @TableField("password")
    private String password;

    @ApiModelProperty("用户昵称")
    @TableField("nickname")
    private String nickname;

    @ApiModelProperty("用户头像")
    @TableField("avatar")
    private String avatar;

    @ApiModelProperty("用户性别，0：女 1：男 2：其他")
    @TableField(value = "gender")
    private Integer gender;

    @ApiModelProperty("用户电话")
    @TableField("phone")
    private String phone;

    @ApiModelProperty("用户邮箱")
    @TableField("email")
    private String email;

    @ApiModelProperty("用户地址")
    @TableField("residence")
    private String residence;

    @ApiModelProperty("用户简介")
    @TableField("intro")
    private String intro;

    @ApiModelProperty("用户角色ID")
    @TableField(value = "role_id")
    private Integer roleId;

    @ApiModelProperty("用户状态")
    @TableField(value = "user_state",fill = FieldFill.INSERT)
    private Integer userState;

    @ApiModelProperty("创建时间")
    @TableField(value = "gmt_create",fill = FieldFill.INSERT)
    private Date gmtCreate;

    @ApiModelProperty("更新时间")
    @TableField(value = "gmt_modified",fill = FieldFill.INSERT_UPDATE)
    private Date gmtModified;

    @TableField(exist = false)
    private String roleName;
}
