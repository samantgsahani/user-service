package in.samant.microservice.user_service.servive;

import java.util.List;

import in.samant.microservice.user_service.dto.UserDto;

public interface UserService {
    UserDto createUser(UserDto dto);
    UserDto getUserById(Long id);
    List<UserDto> getAllUsers();
    void deleteUser(Long id);
}

