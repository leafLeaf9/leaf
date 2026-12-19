package com.leaf.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.leaf.entity.ResourceRouteDO;

import java.util.List;

public interface ResourceRouteMapper extends BaseMapper<ResourceRouteDO> {
    List<ResourceRouteDO> listEffectiveRoutes();
}
