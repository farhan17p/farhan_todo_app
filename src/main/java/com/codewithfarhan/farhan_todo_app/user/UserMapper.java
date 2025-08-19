package com.codewithfarhan.farhan_todo_app.user;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = DateTimeMapperHelper.class)
public interface UserMapper {
    @Mapping(source = "fullName", target = "fullName")
    @Mapping(source = "createdAt", target = "createdAt")
    @Mapping(source = "lastLogin", target = "lastLogin")
    UserDto toDto(User user);

    User toUser(UserRegistrationRequest request);
}
