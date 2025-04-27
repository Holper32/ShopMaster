package com.example.ShopMasterDB.controller;

import com.example.ShopMasterDB.model.Product;
import com.example.ShopMasterDB.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/products")
    public String showAllProducts(
            @RequestParam(defaultValue = "id") String sortBy, // Поле по умолчанию: "id"
            @RequestParam(defaultValue = "asc") String direction, // Направление по умолчанию: "asc"
            Model model
    ) {
        if (model.containsAttribute("currentSort") &&
                model.getAttribute("currentSort").equals(sortBy)) {
            direction = direction.equals("asc") ? "desc" : "asc";
        }
        model.addAttribute("products", productService.findAll(sortBy, direction));
        model.addAttribute("currentSort", sortBy); // Сохраняем текущее поле сортировки
        model.addAttribute("currentDirection", direction); // Сохраняем текущее направление
        return "list";
    }
}

