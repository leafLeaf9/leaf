package com.leaf.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.leaf.entity.ResourceRouteDO;

import java.util.List;

public interface ResourceRouteService extends IService<ResourceRouteDO> {
    List<ResourceRouteDO> listEffectiveRoutes();
}
