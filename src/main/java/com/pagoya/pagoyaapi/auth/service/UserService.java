package com.pagoya.pagoyaapi.auth.service;

import com.pagoya.pagoyaapi.auth.dto.RegisterUserRequest;
import com.pagoya.pagoyaapi.auth.dto.UserResponse;
import com.pagoya.pagoyaapi.auth.mapper.UserMapper;
import com.pagoya.pagoyaapi.auth.model.Role;
import com.pagoya.pagoyaapi.auth.model.User;
import com.pagoya.pagoyaapi.auth.repository.RoleRepository;
import com.pagoya.pagoyaapi.auth.repository.UserRepository;
import com.pagoya.pagoyaapi.shared.exception.EmailAlreadyExistsException;
import com.pagoya.pagoyaapi.shared.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService implements IUserService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final UserMapper userMapper;

    @Override
    @Transactional
    public UserResponse register(RegisterUserRequest userRequest) {
        if (userRepository.existsByEmail(userRequest.email())) {
            //throw new RuntimeException("El email ya está registrado");
            throw new EmailAlreadyExistsException(userRequest.email());
        }

        Role role = roleRepository.findByName("CUSTOMER")
                .orElseThrow(() -> new ResourceNotFoundException("Rol CUSTOMER no encontrado"));

        User user = userMapper.toEntity(userRequest);
        user.setVerified(true);
        user.setRole(role);

        return userMapper.toResponse(userRepository.save(user));
    }
}
