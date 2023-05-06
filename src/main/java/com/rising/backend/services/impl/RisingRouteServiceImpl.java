package com.rising.backend.services.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.rising.backend.clients.dto.RisingRoleDAO;
import com.rising.backend.clients.dto.RisingRouteDAO;
import com.rising.backend.clients.dto.RisingUserDAO;
import com.rising.backend.clients.request.QueryRoutesRequest;
import com.rising.backend.clients.response.R;
import com.rising.backend.clients.response.RouteVO;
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
public class RisingRouteServiceImpl extends ServiceImpl<RisingRouteMapper, RisingRouteDAO> implements RisingRouteService {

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
        RisingUserDAO userDTO = risingUserMapper.selectById(userId);
        Integer roleId = userDTO.getRoleId();


        RisingRoleDAO roleDTO = risingRoleMapper.selectById(roleId);

        QueryWrapper<RisingRouteDAO> wrapper = new QueryWrapper<>();
        // 未被删除的route
        wrapper.eq("route_state",1);

        // 当前用户的role是否可访问route
        wrapper.apply(true,"id in ("+roleDTO.getRouteIds()+")");

        List<RisingRouteDAO> risingRouteDAOS = risingRouteMapper.selectList(wrapper);
        List<String> userRouteList = new ArrayList<>();
        List<UserRoute> userRoutes = new ArrayList<>();
        for (RisingRouteDAO route: risingRouteDAOS) {
            userRouteList.add(route.getPath());
        }
        wrapper.eq("is_menu",1);
        List<RisingRouteDAO> risingRouteDTOS2 = risingRouteMapper.selectList(wrapper);
        for (RisingRouteDAO route: risingRouteDTOS2) {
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
        Integer routeState = request.getRouteState();

        Page<RisingRouteDAO> page = new Page<>(current,pageSize);
        QueryWrapper<RisingRouteDAO> wrapper = new QueryWrapper<>();
        if(title != null){
            wrapper.like("title",title);
        }
        if(path != null){
            wrapper.like("path",path);
        }
        if(isMenu != null){
            wrapper.eq("is_menu",isMenu);
        }
        if(routeState != null){
            wrapper.eq("route_state",routeState);
        }
        Page<RisingRouteDAO> pageRoutes = risingRouteMapper.selectPage(page,wrapper);
        List<RisingRouteDAO> routeDTOS = pageRoutes.getRecords();

        List<RouteVO> routes = new ArrayList<>();

        for (RisingRouteDAO route:routeDTOS ) {
            RouteVO parentRoute = new RouteVO();
            BeanUtils.copyProperties(route,parentRoute);
            if(parentRoute.getParentId().equals(0L)){
                routes.add(findChildrenRoute(parentRoute,routeDTOS));
            }
        }

        return R.ok().data("total",pageRoutes.getTotal()).data("routes",routes);
    }

    @Override
    public R queryRouteParentList() {
        QueryWrapper<RisingRouteDAO> wrapper = new QueryWrapper<>();
        wrapper.eq("route_state",1);
        wrapper.eq("parent_id",0);
        List<RisingRouteDAO> routeDAOS = risingRouteMapper.selectList(wrapper);
        return R.ok().data("routeList",routeDAOS);
    }

    @Override
    public R deleteRouteById(Long routeId) {
        QueryWrapper<RisingRouteDAO> wrapper = new QueryWrapper<>();
        wrapper.eq("parent_id",routeId);
        List<RisingRouteDAO> routeDAOS = risingRouteMapper.selectList(wrapper);
        if(routeDAOS.size() > 0){
            return R.error().message("当前路由下存在子路由，不可删除！");
        }else {
            risingRouteMapper.deleteById(routeId);
        }
        return R.ok();
    }

    public RouteVO findChildrenRoute(RouteVO parentRoute, List<RisingRouteDAO> routes){
        for (RisingRouteDAO route:routes ) {
            RouteVO childrenRoute = new RouteVO();
            BeanUtils.copyProperties(route,childrenRoute);
            if(childrenRoute.getParentId().equals(parentRoute.getId())){
                if(parentRoute.getChildren() == null){
                    parentRoute.setChildren(new ArrayList<>());
                }
                parentRoute.getChildren().add(findChildrenRoute(childrenRoute,routes));
            }
        }
        return parentRoute;
    }
}
