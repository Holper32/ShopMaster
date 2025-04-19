package com.example.ShopMasterDB.controller;


import com.example.ShopMasterDB.model.NewProductDto;
import com.example.ShopMasterDB.model.UserDto;
import com.example.ShopMasterDB.service.NewProductService;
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


@Controller
public class AdminController {
    private final UserService userService;
    private final NewProductService newProductService;

    public AdminController(UserService userService, NewProductService newProductService) {
        this.userService = userService;
        this.newProductService=newProductService;
    }
    @GetMapping("/admin")
    public String admin(Authentication authentication, Model model){
        if (authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ADMIN"))) {
            model.addAttribute("newUser", new UserDto());
            model.addAttribute("newProduct", new NewProductDto());
            return "admin/administrator";
        }
        return "/main";
    }
    @PostMapping("/admin/add-user")
    public String addUser(Authentication authentication,
                          @ModelAttribute("newUser") @Valid UserDto dto,
                          BindingResult bindingResult,
                          RedirectAttributes redirectAttributes, Model model) {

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
            model.addAttribute("newProduct", new NewProductDto());
            return "admin/administrator";
        }
        userService.createUser(dto);
        redirectAttributes.addFlashAttribute("successMessage", "Пользователь успешно создан");
        return "redirect:/admin";
    }
    //МЫ ОСТАНОВИЛИСЬ НА ТОМ ЧТО ОН НЕ ПРИНИМАЕТ ПОЧЕМУ ТО ВВОД И СТАВИТ ВЕЗДЕ НУЛИ И НУЖНО ОБРАБОТАТЬ
    // ВСЕ ВОЗМОЖНЫЕ ОШИБКИ ВВОД
    @PostMapping("/admin/add-product")
    public String addProduct(
            Authentication authentication,
            @Valid @ModelAttribute("newProduct") NewProductDto dto,
            BindingResult bindingResult,
            RedirectAttributes redirectAttributes,
            Model model) {

        // Проверка прав администратора
        if (!authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ADMIN"))) {
            return "redirect:/main";
        }

        // Проверка существования ID
        if (newProductService.exitsById(dto.getId())) {
            bindingResult.rejectValue("id", "error.id", "Этот ID уже занят");
        }
        // Если есть ошибки - возвращаемся на форму
        if (bindingResult.hasErrors()) {
            model.addAttribute("org.springframework.validation.BindingResult.newProduct", bindingResult);
            model.addAttribute("newProduct", dto);
            model.addAttribute("newUser", new UserDto());
            return "admin/administrator"; // Возвращаем имя шаблона без редиректа
        }

        // Создаем продукт
        newProductService.createProduct(dto);
        redirectAttributes.addFlashAttribute("successMessage", "Товар успешно добавлен!");
        return "redirect:/admin";
    }
}