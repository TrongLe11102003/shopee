package com.example.shopee.mapper;

import com.example.shopee.dto.request.UserCreationRequest;
import com.example.shopee.dto.request.UserUpdateRequest;
import com.example.shopee.dto.response.UserResponse;
import com.example.shopee.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User toUser(UserCreationRequest request);

    UserResponse toUserResponse(User user);
    @Mapping(target = "roles", ignore = true)
    void updateUser(@MappingTarget User user, UserUpdateRequest request);

}