package com.devsenior.jorge.httpcode.services;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.devsenior.jorge.httpcode.dto.UserDto;
import com.devsenior.jorge.httpcode.dto.UserRequest;
import com.devsenior.jorge.httpcode.exception.AlreadyExistException;
import com.devsenior.jorge.httpcode.exception.MissingValuesException;
import com.devsenior.jorge.httpcode.exception.UserNotFoundException;

@Service
public class MemoryUserServices implements UserServices {

    private List<UserDto> list = new ArrayList<>();

    @Override
    public List<UserDto> getAll() {
        return list;
    }

    @Override
    public UserDto getByUsername(String username) {
        return list.stream()
                .filter(u -> u.getUserName().equals(username))
                .findFirst()
                .orElseThrow(() -> new UserNotFoundException());
    }

    @Override
    public UserDto getByEmail(String email) {
        return list.stream()
                .filter(u -> u.getEmail().equals(email))
                .findFirst()
                .orElseThrow(() -> new UserNotFoundException(
                        "No fue encontrado ningun usuario con el email dado"));
    }

    @Override
    public UserDto create(UserRequest user) {

        if (user.getUserName() == null || user.getUserName().isBlank()) {
            throw new MissingValuesException("El nombre de usuario no fue dado");
        }

        try {
            getByUsername(user.getUserName());
            throw new AlreadyExistException("Ya existe el usuario con el nombre de usuario dado");
        } catch (UserNotFoundException e) {

        }

        if (user.getEmail() == null || user.getEmail().isBlank()) {
            throw new MissingValuesException("El correo electronico no fue dado");
        }

        try {
            getByEmail(user.getEmail());
            throw new AlreadyExistException("Ya existe un usuario con el email dado");
        } catch (UserNotFoundException e) {
        }
        
        var newUser = new UserDto();
        newUser.setName(user.getName());
        newUser.setUserName(user.getUserName());
        newUser.setEmail(user.getEmail());
        newUser.setPassword(user.getPassword());
        newUser.setActive(true);
        newUser.setHireDate(LocalDate.now());
        System.out.println(newUser.toString());
        list.add(newUser);
        return newUser;
    }

    @Override
    public void delete(String username) {
        var existing = getByUsername(username);
        list.remove(existing);
    }

}
