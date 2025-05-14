package com.example.ShopMasterDB.controller;

import com.example.ShopMasterDB.model.Sales;
import com.example.ShopMasterDB.repository.SalesRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Collections;
import java.util.List;

@Controller
public class SalesController {
    private final SalesRepository salesRepository;

    public SalesController(SalesRepository salesRepository) {
        this.salesRepository = salesRepository;
    }



    @GetMapping("/sales")
    public String allSales(Model model) {
        List<Sales> sales = salesRepository.findAll();
        model.addAttribute("sales", sales);
        return "sales";
    }

    @GetMapping("/sales/searchByNameContaining")
    public String searchByNameContaining(
            @RequestParam String name,
            Model model
    ) {
        List<Sales> sales = salesRepository.findByNameContainingIgnoreCase(name);
        model.addAttribute("sales", sales != null ? sales : Collections.emptyList());
        return "sales";
    }

    @GetMapping("/sales/searchById")
    public String searchById(
            @RequestParam Long id,
            Model model
    ) {
        model.addAttribute("sales",
                salesRepository.findById(id)
                        .map(List::of)
                        .orElse(Collections.emptyList()));
        return "sales";
    }
    //новый метод по поиску товара по дате продажи
    @GetMapping("/sales/searchByDataSales")
    public String searchByDataSales(
            @RequestParam LocalDateTime dateTime,
            Model model
            ) {
        LocalDateTime truncatedDateTime = dateTime.truncatedTo(ChronoUnit.SECONDS);
        List<Sales> sales = salesRepository.findByDate(truncatedDateTime);
        model.addAttribute("sales", sales != null ? sales : Collections.emptyList());
        return "sales";
    }

}