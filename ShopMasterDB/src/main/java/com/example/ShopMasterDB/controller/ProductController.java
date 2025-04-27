package com.example.ShopMasterDB.controller;

import com.example.ShopMasterDB.model.Product;
import com.example.ShopMasterDB.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // Главная страница со списком товаров
    @GetMapping
    public String showAllProducts(Model model) {
        model.addAttribute("products", productService.findAll());
        return "products/list";
    }

    // Форма добавления товара
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("product", new Product());
        return "products/add";
    }

    // Обработка добавления товара
    @PostMapping("/add")
    public String addProduct(@ModelAttribute Product product) {
        productService.create(product);
        return "redirect:/products";
    }

    // Форма редактирования товара
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Product product = productService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid product Id:" + id));
        model.addAttribute("product", product);
        return "products/edit";
    }

    // Обработка редактирования товара
    @PostMapping("/update/{id}")
    public String updateProduct(@PathVariable Long id, @ModelAttribute Product product) {
        productService.update(id, product);
        return "redirect:/products";
    }

    // Удаление товара
    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable Long id) {
        productService.delete(id);
        return "redirect:/products";
    }

    // Популярные товары
    @GetMapping("/popular")
    public String showPopularProducts(Model model) {
        model.addAttribute("products", productService.findTopPopularProducts());
        return "products/popular";
    }
}