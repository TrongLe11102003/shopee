package com.example.shopee.mapper;

import com.example.shopee.dto.request.UserCreationRequest;
import com.example.shopee.dto.response.UserResponse;
import com.example.shopee.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User toUser(UserCreationRequest request);

    UserResponse toUserResponse(User user);

}