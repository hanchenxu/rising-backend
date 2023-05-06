package com.rising.backend.clients.dto;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

@ApiModel(description = "路由类")
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("rising_routes")
public class RisingRouteDAO {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "路由ID",example = "1")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @ApiModelProperty("父ID")
    @TableField("parent_id")
    private Long parentId;

    @ApiModelProperty("标题")
    @TableField("title")
    private String title;

    @ApiModelProperty("路径")
    @TableField("path")
    private String path;

    @ApiModelProperty("是否显示菜单")
    @TableField("is_menu")
    private Long isMenu;

    @ApiModelProperty("用户状态")
    @TableField(value = "route_state",fill = FieldFill.INSERT)
    private Integer routeState;

    @ApiModelProperty("创建时间")
    @TableField(value = "gmt_create",fill = FieldFill.INSERT)
    private Date gmtCreate;

    @ApiModelProperty("更新时间")
    @TableField(value = "gmt_modified",fill = FieldFill.INSERT_UPDATE)
    private Date gmtModified;
}
