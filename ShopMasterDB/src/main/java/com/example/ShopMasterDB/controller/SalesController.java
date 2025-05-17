package com.example.ShopMasterDB.controller;

import com.example.ShopMasterDB.model.ProductDto;
import com.example.ShopMasterDB.model.SaleDTO;
import com.example.ShopMasterDB.model.Sales;
import com.example.ShopMasterDB.model.SalesListDTO;
import com.example.ShopMasterDB.repository.ProductGuideRepository;
import com.example.ShopMasterDB.service.SalesService;
import com.example.ShopMasterDB.repository.SalesRepository;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/sales")
public class SalesController {
    private final SalesRepository salesRepository;
    private final SalesService salesService;
    private final ProductGuideRepository productGuideRepository;

    public SalesController(SalesRepository salesRepository, SalesService salesService, ProductGuideRepository productGuideRepository) {
        this.salesRepository = salesRepository;
        this.salesService = salesService;
        this.productGuideRepository = productGuideRepository;
    }

    @GetMapping
    public String allSales(Model model) {
        model.addAttribute("sales", salesRepository.findAll());

        // Инициализируем SalesListDTO с одним пустым элементом
        SalesListDTO saleListDTO = new SalesListDTO();
        saleListDTO.setSaleDTOList(Collections.singletonList(new SaleDTO()));

        model.addAttribute("saleListDTO", saleListDTO); // Исправлено имя атрибута
        model.addAttribute("allGuideProducts", productGuideRepository.findAll());
        return "sales";
    }

    @GetMapping("sales/search")
    public String searchSales(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Long id,
            @RequestParam(required = false) Long productId,
            @RequestParam(required = false)
            @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate date, // Принимаем только дату
            Model model) {

        List<Sales> sales;
        if (name != null) {
            sales = salesRepository.findByNameContainingIgnoreCase(name);
        } else if (productId != null) {
            sales = salesRepository.findByProductId(productId);
        } else if (date != null) {
            // Преобразуем LocalDate в диапазон LocalDateTime (весь день)
            LocalDateTime startOfDay = date.atStartOfDay(); // 00:00:00
            LocalDateTime endOfDay = date.atTime(LocalTime.MAX); // 23:59:59.999999999
            sales = salesRepository.findByDateBetween(startOfDay, endOfDay);
        } else {
            sales = salesRepository.findAll();
        }

        model.addAttribute("sales", sales);
        model.addAttribute("saleListDTO",new  SalesListDTO()); // Исправлено имя атрибута
        model.addAttribute("allGuideProducts", productGuideRepository.findAll());
        return "sales";
    }


    @PostMapping("sales/add")
    public String addSale(
            @Valid @ModelAttribute("saleListDTO") SalesListDTO saleListDTO,
            BindingResult result,
            Model model) {

        // Проверка существования товаров
        for (int i = 0; i < saleListDTO.getSaleDTOList().size(); i++) {
            SaleDTO dto = saleListDTO.getSaleDTOList().get(i);
            if (!productGuideRepository.existsByName(dto.getProduct())) {
                result.rejectValue("saleDTOList[" + i + "].product",
                        "error.product",
                        "Товар '" + dto.getProduct() + "' не найден в справочнике");
            }
        }

        if (result.hasErrors()) {
            model.addAttribute("sales", salesRepository.findAll());
            model.addAttribute("allGuideProducts", productGuideRepository.findAll());
            return "sales";
        }

        // Сохранение продаж
        for (SaleDTO dto : saleListDTO.getSaleDTOList()) {
            salesService.addSaleFromProductGuide(dto);
        }

        return "redirect:/sales?success";
    }
}