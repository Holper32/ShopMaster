package com.example.ShopMasterDB.controller;

import com.example.ShopMasterDB.model.Product;
import com.example.ShopMasterDB.service.ProductService;
import org.springframework.boot.Banner;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Optional;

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
    //поиск по названию
    @GetMapping("/products/searchByName")
    public String searchByName(
            @RequestParam String name,
            Model model
    ) {
        List<Product> products = productService.findByName(name);
        model.addAttribute("products", products);
        return "list";
    }
    //поиск без регистра
    @GetMapping("/products/searchByNameContaining")
    public String searchByNameContaining(
            @RequestParam String name,
            Model model
    ) {
        List<Product> products = productService.findByNameContaining(name);
        model.addAttribute("products",products);
        return "list";
    }
    @GetMapping("/products/searchById")
    public String searchById(
            @RequestParam Long id,
            Model model
    ) {
        Optional<Product> product = productService.findById(id);
        if(product.isPresent()){
            model.addAttribute("products", List.of(product.get()));
        }else {
            model.addAttribute("products", List.of());
        }
        return "list";
    }
    //Возврат на поиск товара
    @GetMapping("/products/reset")
    public String resetSearch(Model model) {
    return "redirect:/products?sortBy=id&direction=asc";
    }
}

