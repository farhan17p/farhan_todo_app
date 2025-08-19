package com.codewithfarhan.farhan_todo_app.user;

import com.codewithfarhan.farhan_todo_app.common.DateTimeMapperHelper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = DateTimeMapperHelper.class)
public interface UserMapper {
    @Mapping(source = "fullName", target = "fullName")
    @Mapping(source = "createdAt", target = "createdAt")
    @Mapping(source = "lastLogin", target = "lastLogin")
    UserDto toDto(User user);

    User toEntity(UserRegistrationRequest request);
}
