package in.samant.microservice.user_service.serviceImpl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.samant.microservice.user_service.dto.UserDto;
import in.samant.microservice.user_service.model.User;
import in.samant.microservice.user_service.repository.UserRepository;
import in.samant.microservice.user_service.servive.UserService;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDto createUser(UserDto dto) {
        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        userRepository.save(user);
        return dto;
    }

    @Override
    public UserDto getUserById(Long id) {
        User user = userRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("User not found"));
        return new UserDto(user.getName(), user.getEmail());
    }

	@Override
	public List<UserDto> getAllUsers() {
		return userRepository.findAll().stream().map(u -> new UserDto(u.getName(), u.getEmail()))
				.collect(Collectors.toList());
	}

    @Override
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}

