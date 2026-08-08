package ru.kata.spring.boot_security.demo.dao;

import ru.kata.spring.boot_security.demo.model.Role;

import java.util.List;

public interface RoleDao {
    void saveRole (Role role);
    Role findRoleByName(String name);
    List<Role> getAllRoles();
    Role findRoleById(Long id);
}
