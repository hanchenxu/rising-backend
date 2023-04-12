package com.rising.backend.services.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.rising.backend.clients.dto.RisingRoleDTO;
import com.rising.backend.clients.dto.RisingRouteDTO;
import com.rising.backend.clients.response.R;
import com.rising.backend.clients.response.RoleRoute;
import com.rising.backend.mappers.RisingRoleMapper;
import com.rising.backend.mappers.RisingRouteMapper;
import com.rising.backend.services.RisingRoleService;
import org.apache.tomcat.util.buf.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class RisingRoleServiceImpl extends ServiceImpl<RisingRoleMapper, RisingRoleDTO> implements RisingRoleService {

    @Autowired
    RisingRoleMapper risingRoleMapper;

    @Autowired
    RisingRouteMapper risingRouteMapper;

    @Override
    public R queryRoleRoutes(Integer roleId) {

        QueryWrapper<RisingRouteDTO> wrapper = new QueryWrapper<>();
        wrapper.eq("route_state",1);
        List<RisingRouteDTO> allRoutes = risingRouteMapper.selectList(wrapper);  // 查询全量route以作为选择对象
        List<RoleRoute> roleRoutes = new ArrayList<>();
        for (RisingRouteDTO route: allRoutes) {
            RoleRoute roleRoute = new RoleRoute();
            BeanUtils.copyProperties(route,roleRoute);
            if(roleRoute.getParentId().equals(0L)){
                roleRoutes.add(findChildrenRoute(roleRoute,allRoutes));
            }
        }

        RisingRoleDTO roleDTO = risingRoleMapper.selectById(roleId);

        wrapper.apply(true,"id in ("+roleDTO.getRouteIds()+")"); // 查询我自己已经有全选的route
        List<RisingRouteDTO> myRoutes = risingRouteMapper.selectList(wrapper);
        List<Long> myRouteIds = new ArrayList<>();
        for (RisingRouteDTO route:myRoutes) {
            myRouteIds.add(route.getId());
        }

        return R.ok().data("roleRoutes",roleRoutes).data("myRouteIds",myRouteIds);
    }

    @Override
    public R setRoleRoutes(String roleId, List<Long> routes) {
        String routesStr = routes.toString();
        RisingRoleDTO roleDTO = risingRoleMapper.selectById(roleId);
        roleDTO.setRouteIds(routesStr.substring(1,routesStr.length()-1));
        risingRoleMapper.updateById(roleDTO);
        return R.ok();
    }

    private static RoleRoute findChildrenRoute(RoleRoute parentRoute,List<RisingRouteDTO> routes){
        for (RisingRouteDTO route:routes) {
            RoleRoute roleRoute = new RoleRoute();
            BeanUtils.copyProperties(route,roleRoute);
            if(route.getParentId().equals(parentRoute.getId())){
                if(parentRoute.getChildren() == null){
                    parentRoute.setChildren(new ArrayList<>());
                }
                System.out.println(parentRoute);
                parentRoute.getChildren().add(findChildrenRoute(roleRoute,routes));
            }
        }
        return parentRoute;
    }
}
