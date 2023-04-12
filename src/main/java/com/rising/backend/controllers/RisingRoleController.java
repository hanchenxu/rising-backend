package com.rising.backend.controllers;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.rising.backend.clients.dto.RisingRoleDTO;
import com.rising.backend.clients.response.R;
import com.rising.backend.mappers.RisingRoleMapper;
import com.rising.backend.services.RisingRoleService;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Api(tags = "角色路由")
@RestController
@RequestMapping("/backend/role")
@CrossOrigin
public class RisingRoleController {

    @Autowired
    RisingRoleService risingRoleService;

    @GetMapping("/queryRoles")
    public R queryRoles(){
        QueryWrapper<RisingRoleDTO> wrapper = new QueryWrapper<>();
        wrapper.eq("role_state",1);
        List<RisingRoleDTO> roleDTOS = risingRoleService.list(wrapper);
        return R.ok().data("roles",roleDTOS);
    }

    @GetMapping("/queryRoleRoutes/{roleId}")
    public R queryRoleRoutes(@PathVariable Integer roleId){
        return risingRoleService.queryRoleRoutes(roleId);
    }

    @PostMapping("/setRoleRoutes/{roleId}")
    public R setRoleRoutes(@PathVariable String roleId, @RequestBody List<Long> routes){
        System.out.println(roleId);
        System.out.println(routes);

        return risingRoleService.setRoleRoutes(roleId,routes);
    }
}
