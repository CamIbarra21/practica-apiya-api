package com.pagoya.pagoyaapi.auth.service;

import com.pagoya.pagoyaapi.auth.dto.RegisterUserRequest;
import com.pagoya.pagoyaapi.auth.dto.UserResponse;
import com.pagoya.pagoyaapi.auth.model.User;

public interface IUserService {
    UserResponse register(RegisterUserRequest user);
}
