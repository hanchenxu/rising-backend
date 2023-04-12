package com.rising.backend.controllers;

import com.rising.backend.clients.request.QueryRoutesRequest;
import com.rising.backend.clients.response.R;
import com.rising.backend.services.RisingRouteService;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Api(tags = "路由管理")
@RestController()
@RequestMapping(value = "/backend/route")
@CrossOrigin
public class RisingRouteController {

    @Autowired
    RisingRouteService risingRouteService;

    @PostMapping("/queryUserRoutes")
    public R queryUserRoutes(@RequestBody Map<String ,String> userToken) throws Exception {
        return risingRouteService.queryUserRoutes(userToken);
    }

    @PostMapping("/queryRoutes")
    public R queryRoutes(@RequestBody QueryRoutesRequest request){
        return risingRouteService.queryRoutes(request);
    }
}
