package org.example.library.service;

import org.example.library.dto.UserDTO;

import java.util.List;

public interface UserService {
    UserDTO create(UserDTO dto);
    UserDTO get(Long id);
    List<UserDTO> list();
    UserDTO update(Long id, UserDTO dto);
    void delete(Long id);
}