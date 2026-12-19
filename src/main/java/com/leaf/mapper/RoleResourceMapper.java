package com.leaf.mapper;

import com.leaf.pojo.RoleResource;

import java.util.List;

public interface RoleResourceMapper {

    int insert(RoleResource record);

    int insertBatch(List<RoleResource> list);

    int deleteByRoleId(String roleId);
}