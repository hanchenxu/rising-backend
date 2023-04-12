package com.rising.backend.services;

import com.baomidou.mybatisplus.extension.service.IService;
import com.rising.backend.clients.dto.RisingRouteDTO;
import com.rising.backend.clients.request.QueryRoutesRequest;
import com.rising.backend.clients.response.R;

import java.util.Map;

public interface RisingRouteService extends IService<RisingRouteDTO> {
    R queryUserRoutes(Map<String, String> userToken) throws Exception;

    R queryRoutes(QueryRoutesRequest request);
}
