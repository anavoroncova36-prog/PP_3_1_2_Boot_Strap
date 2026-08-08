package ru.kata.spring.boot_security.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.kata.spring.boot_security.demo.model.Role;
import ru.kata.spring.boot_security.demo.model.User;
import ru.kata.spring.boot_security.demo.service.RoleService;
import ru.kata.spring.boot_security.demo.service.UserService;

import java.util.HashSet;
import java.util.List;
import java.util.Set;


@Controller
@RequestMapping("/admin")
public class AdminController {
    private final UserService userService;
    private final RoleService roleService;

    @Autowired
    public AdminController(UserService userService, RoleService roleService) {
        this.userService = userService;
        this.roleService = roleService;
    }


    @GetMapping
    public String showUsers (Model model) {
        model.addAttribute("users", userService.getAllUsers());
        return "admin";
    }


    @GetMapping("/new")
    public String showCreationForm(Model model) {
        model.addAttribute("user", new User());
        model.addAttribute("roles", roleService.getAllRoles());
        return "admin-new";
    }


    @PostMapping("/new")
    public String createNewUser(@ModelAttribute User user, @RequestParam List<Long> roleIds) {
        Set<Role> roles = new HashSet<>();
        for (Long roleId: roleIds) {
            roles.add(roleService.findRoleById(roleId));
        }
        user.setRoles(roles);
        userService.createUser(user);
        return "redirect:/admin";
    }


    @GetMapping("/edit")
    public String showEditForm(@RequestParam Long id, Model model) {
        User user = userService.findUserById(id);
        model.addAttribute("user", user);
        model.addAttribute("roles", roleService.getAllRoles());
        return "admin-edit";
    }


    @PostMapping("/edit")
    public String saveUpdatedUser(@ModelAttribute User user, @RequestParam List<Long> roleIds) {
        Set<Role> roles = new HashSet<>();
        for (Long roleId: roleIds) {
            roles.add(roleService.findRoleById(roleId));
        }
        user.setRoles(roles);
        userService.updateUser(user);
        return "redirect:/admin";
    }


    @PostMapping("/delete")
    public String deleteUser(@RequestParam Long id) {
        userService.deleteUserById(id);
        return "redirect:/admin";
    }


}
