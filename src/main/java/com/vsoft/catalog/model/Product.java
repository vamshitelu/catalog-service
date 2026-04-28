package com.vsoft.catalog.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Product {

    private String id;
    private String productCode;
    private String productName;
    private String productDesc;
    private List<String> imageList;
    private double price;
    private double discount;
}
