package org.codewithsandesh.store.mapper;


import org.codewithsandesh.store.dto.UserDto;
import org.codewithsandesh.store.entities.User;
import org.mapstruct.Mapper;



@Mapper(componentModel="spring")
public interface UserMapper {
    UserDto toDto(User user);



}
