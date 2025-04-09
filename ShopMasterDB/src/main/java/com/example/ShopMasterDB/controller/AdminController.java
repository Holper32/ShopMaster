package com.example.ShopMasterDB.controller;


import com.example.ShopMasterDB.model.UserDto;
import com.example.ShopMasterDB.service.UserService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.LinkedList;

@Controller
public class AdminController {
    private final UserService userService;

    public AdminController(UserService userService) {
        this.userService = userService;
    }
    @GetMapping("/admin")
    public String admin(Authentication authentication, Model model){
        if (authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ADMIN"))) {
            model.addAttribute("newUser", new UserDto());
            return "admin/administrator";
        }
        return "/main";
    }
    @PostMapping("/admin/add-user")
    public String addUser(Authentication authentication,
                          @ModelAttribute("newUser") @Valid UserDto dto,
                          BindingResult bindingResult,
                          RedirectAttributes redirectAttributes) {

        if (!authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ADMIN"))) {
            return "redirect:/main";
        }

        if (userService.usernameExists(dto.getUsername())) {
            bindingResult.rejectValue("username", "error.user", "Этот логин уже занят");
        }
        if (bindingResult.hasErrors()) {
            redirectAttributes.addFlashAttribute("org.springframework.validation.BindingResult.newUser", bindingResult);
            redirectAttributes.addFlashAttribute("newUser", dto);
            return "admin/administrator";
        }

        userService.createUser(dto);
        redirectAttributes.addFlashAttribute("successMessage", "Пользователь успешно создан");
        return "redirect:/admin";
    }
}