package com.rising.backend.services.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.rising.backend.clients.dto.RisingRoleDTO;
import com.rising.backend.clients.dto.RisingRouteDTO;
import com.rising.backend.clients.dto.RisingUserDTO;
import com.rising.backend.clients.request.QueryRoutesRequest;
import com.rising.backend.clients.response.R;
import com.rising.backend.clients.response.UserRoute;
import com.rising.backend.mappers.RisingRoleMapper;
import com.rising.backend.mappers.RisingRouteMapper;
import com.rising.backend.mappers.RisingUserMapper;
import com.rising.backend.services.RisingRouteService;
import com.rising.backend.utils.UserTokenOperate;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class RisingRouteServiceImpl extends ServiceImpl<RisingRouteMapper, RisingRouteDTO> implements RisingRouteService {

    @Autowired
    RisingRouteMapper risingRouteMapper;

    @Autowired
    RisingRoleMapper risingRoleMapper;

    @Autowired
    RisingUserMapper risingUserMapper;

    @Override
    public R queryUserRoutes(Map<String, String> userToken) throws Exception {

        // 根据userToken获取用户信息中的角色ID
        Integer userId = new UserTokenOperate().queryUserIdByToken(userToken.get("userToken"));
        RisingUserDTO userDTO = risingUserMapper.selectById(userId);
        Integer roleId = userDTO.getRoleId();


        RisingRoleDTO roleDTO = risingRoleMapper.selectById(roleId);

        QueryWrapper<RisingRouteDTO> wrapper = new QueryWrapper<>();
        // 未被删除的route
        wrapper.eq("route_state",1);

        // 当前用户的role是否可访问route
        wrapper.apply(true,"id in ("+roleDTO.getRouteIds()+")");

        List<RisingRouteDTO> risingRouteDTOS = risingRouteMapper.selectList(wrapper);
        List<String> userRouteList = new ArrayList<>();
        List<UserRoute> userRoutes = new ArrayList<>();
        for (RisingRouteDTO route: risingRouteDTOS) {
            userRouteList.add(route.getPath());
        }
        wrapper.eq("is_menu",1);
        List<RisingRouteDTO> risingRouteDTOS2 = risingRouteMapper.selectList(wrapper);
        for (RisingRouteDTO route: risingRouteDTOS2) {
            UserRoute userRoute = new UserRoute();
            BeanUtils.copyProperties(route,userRoute);
            userRoutes.add(userRoute);
        }
        return R.ok().data("userRouteList",userRouteList).data("userMenus",userRoutes);
    }

    @Override
    public R queryRoutes(QueryRoutesRequest request) {
        Integer current = request.getCurrent();
        Integer pageSize = request.getPageSize();
        String title = request.getTitle();
        String path = request.getPath();
        Integer isMenu = request.getIsMenu();

        Page<RisingRouteDTO> page = new Page<>(current,pageSize);
        QueryWrapper<RisingRouteDTO> wrapper = new QueryWrapper<>();
        if(title != null){
            wrapper.like("title",title);
        }
        if(path != null){
            wrapper.like("path",path);
        }
        if(isMenu != null){
            wrapper.eq("is_menu",isMenu);
        }
        Page<RisingRouteDTO> routes = risingRouteMapper.selectPage(page,wrapper);

        return R.ok().data("total",routes.getTotal()).data("routes",routes.getRecords());
    }
}
