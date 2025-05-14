package com.example.ShopMasterDB.controller;

import com.example.ShopMasterDB.model.SaleDTO;
import com.example.ShopMasterDB.model.Sales;
import com.example.ShopMasterDB.service.SalesService;
import com.example.ShopMasterDB.repository.SalesRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/sales")
public class SalesController {
    private final SalesRepository salesRepository;
    private final SalesService salesService;

    public SalesController(SalesRepository salesRepository, SalesService salesService) {
        this.salesRepository = salesRepository;
        this.salesService = salesService;
    }

    @GetMapping
    public String allSales(Model model) {
        model.addAttribute("sales", salesRepository.findAll());
        model.addAttribute("saleDTO", new SaleDTO());
        return "sales";
    }

    @GetMapping("sales/search")
    public String searchSales(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Long id,
            @RequestParam(required = false) LocalDateTime date,
            Model model) {

        List<Sales> sales;
        if (name != null) {
            sales = salesRepository.findByNameContainingIgnoreCase(name);
        } else if (id != null) {
            sales = salesRepository.findById(id)
                    .map(List::of)
                    .orElse(Collections.emptyList());
        } else if (date != null) {
            sales = salesRepository.findByDate(date);
        } else {
            sales = salesRepository.findAll();
        }

        model.addAttribute("sales", sales);
        return "sales";
    }

    @PostMapping("sales/add")
    public String addSale(
            @Valid @ModelAttribute SaleDTO saleDTO,
            BindingResult result,
            Model model) {

        if (result.hasErrors()) {
            model.addAttribute("sales", salesRepository.findAll());
            return "sales";
        }

        Optional<Sales> sale = salesService.addSaleFromProductGuide(saleDTO);
        if (sale.isEmpty()) {
            model.addAttribute("error", "Product not found in guide!");
            model.addAttribute("sales", salesRepository.findAll());
            return "sales";
        }

        return "redirect:/sales?success";
    }
}