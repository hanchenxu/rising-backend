package com.rising.backend.mappers;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.github.yulichang.base.MPJBaseMapper;
import com.rising.backend.clients.dto.RisingUserDAO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface RisingUserMapper extends MPJBaseMapper<RisingUserDAO> {
}


