package org.project.userservice.service;

import org.project.userservice.dto.UserDTO;
import org.project.userservice.entity.User;
import org.project.userservice.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {


    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    public void createUser(UserDTO userDTO) {
        User user = User.builder()
                .id(userDTO.getId())
                .name(userDTO.getName())
                .address(userDTO.getAddress())
                .passwerd(userDTO.getPasswerd())
                .build();
        userRepository.save(user);
    }

}
