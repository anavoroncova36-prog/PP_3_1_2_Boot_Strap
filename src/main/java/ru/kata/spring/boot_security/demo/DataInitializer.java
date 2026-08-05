package ru.kata.spring.boot_security.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import ru.kata.spring.boot_security.demo.model.Role;
import ru.kata.spring.boot_security.demo.model.User;
import ru.kata.spring.boot_security.demo.service.RoleService;
import ru.kata.spring.boot_security.demo.service.UserService;

import java.util.HashSet;
import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {
    private final RoleService roleService;
    private final UserService userService;

    @Autowired
    public DataInitializer(RoleService roleService, UserService userService) {
        this.roleService = roleService;
        this.userService = userService;
    }
    @Override
    @Transactional
    public void run(String... args) throws Exception {
        if (roleService.findRoleByName("ROLE_USER") == null) {
            Role role = new Role();
            role.setName("ROLE_USER");
            roleService.saveRole(role);
        }
        if (roleService.findRoleByName("ROLE_ADMIN") == null) {
            Role role = new Role();
            role.setName("ROLE_ADMIN");
            roleService.saveRole(role);
        }
        if (userService.findByUsername("admin") == null) {
            User user = new User();
            user.setUsername("admin");

            Set<Role> roles = new HashSet<>();
            roles.add(roleService.findRoleByName("ROLE_ADMIN"));
            roles.add(roleService.findRoleByName("ROLE_USER"));
            user.setRoles(roles);

            user.setPassword("admin");

            userService.createUser(user);
            System.out.println("Создан админ: admin/admin");
        }

        if (userService.findByUsername("user") == null) {
            User user = new User();
            user.setUsername("user");

            Set<Role> roles = new HashSet<>();
            roles.add(roleService.findRoleByName("ROLE_USER"));
            user.setRoles(roles);

            user.setPassword("user");

            userService.createUser(user);
            System.out.println("Создан юзер: user/user");
        }
    }
}
