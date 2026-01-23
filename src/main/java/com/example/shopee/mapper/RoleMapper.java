package com.example.shopee.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.example.shopee.dto.request.RoleRequest;
import com.example.shopee.dto.response.RoleResponse;
import com.example.shopee.entity.Role;

@Mapper(componentModel = "spring")
public interface RoleMapper {
    @Mapping(target = "permissions", ignore = true)
    Role toRole(RoleRequest request);

    RoleResponse toRoleResponse(Role role);
}