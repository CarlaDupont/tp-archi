package org.example.library.controller;

import org.example.library.dto.UserDTO;
import org.example.library.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping
    public UserDTO create(@RequestBody UserDTO dto) { return service.create(dto); }

    @GetMapping("/{id}")
    public UserDTO get(@PathVariable Long id) { return service.get(id); }

    @GetMapping
    public List<UserDTO> list() { return service.list(); }

    @PutMapping("/{id}")
    public UserDTO update(@PathVariable Long id, @RequestBody UserDTO dto) { return service.update(id, dto); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { service.delete(id); }
}