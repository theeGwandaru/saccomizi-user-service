package com.saccomizi.user.service;

import com.saccomizi.user.AbstractIntegrationTest;
import com.saccomizi.user.dto.UserDto;
import com.saccomizi.user.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import static org.assertj.core.api.Assertions.assertThat;

public class UserServiceTest extends AbstractIntegrationTest {

    @Autowired
    UserRepository userRepository;

    @Autowired
    UserService userService;

    @Test
    void simpleJPATest() {
        UserDto userDto = new UserDto();
        userDto.setFirstName("Moses");
        userDto.setSurname("Munene");
        UserDto result = userService.create(userDto);


        assertThat(result.getId()).isGreaterThan(0);
    }
}
