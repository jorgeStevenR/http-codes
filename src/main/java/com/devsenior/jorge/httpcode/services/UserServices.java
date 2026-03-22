package com.devsenior.jorge.httpcode.services;

import java.util.List;

import com.devsenior.jorge.httpcode.dto.UserDto;
import com.devsenior.jorge.httpcode.dto.UserRequest;

public interface UserServices {
    List<UserDto> getAll();
    UserDto getByUsername(String username);
    UserDto getByEmail(String email);
    UserDto create(UserRequest user);
    void delete(String username);

    
}
