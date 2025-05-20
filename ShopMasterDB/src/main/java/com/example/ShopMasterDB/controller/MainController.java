package com.example.ShopMasterDB.controller;
import com.example.ShopMasterDB.model.Product;
import com.example.ShopMasterDB.repository.ProductRepository;
import com.example.ShopMasterDB.repository.SalesRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Collection;

@Controller
public class MainController {
    private final SalesRepository salesRepository;
    private final ProductRepository productRepository;

    public MainController(SalesRepository salesRepository, ProductRepository productRepository) {
        this.salesRepository = salesRepository;
        this.productRepository = productRepository;
    }
    @GetMapping("/main")
    public String home(Authentication authentication, Model model) {
        LocalDate today = LocalDate.now();
        LocalDateTime startOfDay = today.atStartOfDay();
        LocalDateTime endOfDay = today.atTime(LocalTime.MAX);

        // Выручка за день (dengi)
        int dailyRevenue = salesRepository.findByDateBetween(startOfDay, endOfDay)
                .stream()
                .mapToInt(sale -> sale.getPrice() * sale.getCount())
                .sum();

        // Количество продаж за день
        long salesToday = salesRepository.findByDateBetween(startOfDay, endOfDay).size();

        // Текущая дата
        String formattedDate = today.format(DateTimeFormatter.ofPattern("dd.MM.yyyy"));

        // Общее количество товаров на складе
        int totalItems = productRepository.findAll()
                .stream()
                .mapToInt(Product::getCount)
                .sum();

        // Поступления за день (временная заглушка, так как нет таблицы)
        int productsReceived = 0; // Добавить логику для поступлений, если есть таблица

        model.addAttribute("dengi", dailyRevenue);
        model.addAttribute("sales", salesToday);
        model.addAttribute("date", formattedDate);
        model.addAttribute("items", totalItems);
        model.addAttribute("postypilo", productsReceived);
        if (authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ADMIN"))) {
            return "admin/main";
        }
        return "/main";
    }
}
