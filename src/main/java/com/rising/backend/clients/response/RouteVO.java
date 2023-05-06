package com.rising.backend.clients.response;

import com.rising.backend.clients.dto.RisingRouteDAO;
import lombok.Data;

import java.util.List;

@Data
public class RouteVO extends RisingRouteDAO {
    private List<RisingRouteDAO> children;
}
