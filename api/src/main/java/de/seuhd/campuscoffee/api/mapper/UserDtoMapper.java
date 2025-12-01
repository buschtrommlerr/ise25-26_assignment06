package de.seuhd.campuscoffee.api.mapper;

import org.mapstruct.Mapper;
import de.seuhd.campuscoffee.api.dtos.UserDto;
import de.seuhd.campuscoffee.domain.model.User;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;


@Mapper(componentModel = "spring")
@ConditionalOnMissingBean // prevent IntelliJ warning about duplicate beans
public interface UserDtoMapper {
    //TODO: Implement user DTO mapper
    UserDto fromDomain(User user);
    User toDomain(UserDto userDto);
}