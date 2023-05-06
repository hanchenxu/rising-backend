package com.rising.backend.services;

import com.baomidou.mybatisplus.extension.service.IService;
import com.rising.backend.clients.dto.RisingRoleDAO;
import com.rising.backend.clients.response.R;

import java.util.List;

public interface RisingRoleService extends IService<RisingRoleDAO> {
    R queryRoleRoutes(Integer roleId);

    R setRoleRoutes(String roleId, List<Long> routes);
}
