package com.example.ShopMasterDB.model;

import jakarta.validation.Valid;

import java.util.ArrayList;
import java.util.List;

public class SalesListDTO {
    @Valid
    private List<SaleDTO> saleDTOList = new ArrayList<>();

    public @Valid List<SaleDTO> getSaleDTOList() {
        return saleDTOList;
    }

    public void setSaleDTOList(@Valid List<SaleDTO> saleDTOList) {
        this.saleDTOList = saleDTOList;
    }
}
