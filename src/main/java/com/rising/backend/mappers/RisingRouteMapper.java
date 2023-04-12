package com.rising.backend.mappers;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.rising.backend.clients.dto.RisingRouteDTO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface RisingRouteMapper extends BaseMapper<RisingRouteDTO> {
}
