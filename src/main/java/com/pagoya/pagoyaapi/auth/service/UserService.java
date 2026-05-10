package com.pagoya.pagoyaapi.auth.service;

import com.pagoya.pagoyaapi.auth.model.Role;
import com.pagoya.pagoyaapi.auth.model.User;
import com.pagoya.pagoyaapi.auth.repository.RoleRepository;
import com.pagoya.pagoyaapi.auth.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService implements IUserService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    @Override
    public User register(User user) {
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("El email ya está registrado");
        }

        Role role = roleRepository.findByName("CUSTOMER")
                .orElseThrow(() -> new RuntimeException("Rol CUSTOMER no encontrado"));
        user.setVerified(false);
        user.setRole(role);
        return userRepository.save(user);
    }
}
