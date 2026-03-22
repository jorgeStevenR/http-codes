package com.devsenior.jorge.httpcode.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.devsenior.jorge.httpcode.dto.UserDto;
import com.devsenior.jorge.httpcode.dto.UserRequest;
import com.devsenior.jorge.httpcode.services.UserServices;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserServices userServices;

    public UserController(UserServices userServices) {
        this.userServices = userServices;
    }

    @GetMapping
    public List<UserDto> getAll(){
        return userServices.getAll();
    }

    @GetMapping("/{username}")
    public UserDto getByUsername(@PathVariable String username){
        return userServices.getByUsername(username);
    }

    @GetMapping("/email")
    public UserDto getByEmail(@RequestParam String email){
        return userServices.getByEmail(email);
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public UserDto register(@Valid @RequestBody UserRequest user){
        return userServices.create(user);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{username}")
    public void delteUser(@PathVariable String username){
        userServices.delete(username);
    }


}
