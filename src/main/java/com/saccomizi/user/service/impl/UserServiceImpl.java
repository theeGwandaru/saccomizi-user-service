package com.saccomizi.user.service.impl;

import com.saccomizi.user.dto.UserDto;
import com.saccomizi.user.entities.User;
import com.saccomizi.user.repository.UserRepository;
import com.saccomizi.user.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    public UserServiceImpl (UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    @Override
    public UserDto create(UserDto userDto) {
        User user = new User();
        user.setFirstName(userDto.getFirstName());
        user.setSurname(userDto.getSurname());

        user = userRepository.save(user);

        userDto = new UserDto();
        userDto.setId(user.getId());
        userDto.setSurname(user.getSurname());
        userDto.setFirstName(user.getFirstName());

        return userDto;
    }
}
