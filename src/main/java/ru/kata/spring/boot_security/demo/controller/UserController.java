package ru.kata.spring.boot_security.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.kata.spring.boot_security.demo.model.User;
import ru.kata.spring.boot_security.demo.service.UserService;

@Controller
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    //список
    @GetMapping("/users")
    public String showUsers (Model model) {
        model.addAttribute("users", userService.getAllUsers());
        return "users";
    }

    //форма создания
    @GetMapping("/users/new")
    public String showCreationForm(Model model) {
        model.addAttribute("user", new User());
        return "users-new";
    }

    //сохранить нового
    @PostMapping("/users/new")
    public String createNewUser(@ModelAttribute User user) {
        userService.createUser(user);
        return "redirect:/users";
    }

    //форма редактирования @RequestParam
    @GetMapping("/users/edit")
    public String showEditForm(@RequestParam Long id, Model model) {
        User user = userService.findUserById(id);
        model.addAttribute("user", user);
        return "users-edit";
    }

    //сохранить изменения
    @PostMapping("/users/edit")
    public String saveUpdatedUser(@ModelAttribute User user) {
        userService.updateUser(user);
        return "redirect:/users";
    }

    //удалить @RequestParam
    @PostMapping("/users/delete")
    public String deleteUser(@RequestParam Long id) {
        userService.deleteUserById(id);
        return "redirect:/users";
    }
}
