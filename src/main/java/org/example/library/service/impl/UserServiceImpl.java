package org.example.library.service.impl;

import org.example.library.dto.UserDTO;
import org.example.library.exception.ResourceNotFoundException;
import org.example.library.model.User;
import org.example.library.repository.UserRepository;
import org.example.library.service.UserService;
import org.example.library.util.DTOMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository repo;

    public UserServiceImpl(UserRepository repo) {
        this.repo = repo;
    }

    @Override
    public UserDTO create(UserDTO dto) {
        if (dto.name == null || dto.name.isBlank()) throw new IllegalArgumentException("name is required");
        if (dto.email == null || dto.email.isBlank()) throw new IllegalArgumentException("email is required");
        User u = new User(null, dto.name, dto.email);
        return DTOMapper.toDTO(repo.save(u));
    }

    @Override
    public UserDTO get(Long id) {
        User u = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("user not found"));
        return DTOMapper.toDTO(u);
    }

    @Override
    public List<UserDTO> list() {
        return repo.findAll().stream().map(DTOMapper::toDTO).toList();
    }

    @Override
    public UserDTO update(Long id, UserDTO dto) {
        User u = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("user not found"));
        if (dto.name != null && !dto.name.isBlank()) u.setName(dto.name);
        if (dto.email != null && !dto.email.isBlank()) u.setEmail(dto.email);
        return DTOMapper.toDTO(repo.save(u));
    }

    @Override
    public void delete(Long id) {
        if (!repo.existsById(id)) throw new ResourceNotFoundException("user not found");
        repo.deleteById(id);
    }
}